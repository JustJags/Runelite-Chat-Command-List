package com.chatcommandlist;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.PluginPanel;
import net.runelite.client.ui.components.IconTextField;

class ChatCommandListPanel extends PluginPanel
{
	private static final int TEXT_WIDTH = 150;
	private static final float FONT_SIZE = 18f;
	private static final Font BOLD_FONT = FontManager.getRunescapeBoldFont().deriveFont(FONT_SIZE);
	private static final Font SMALL_FONT = FontManager.getRunescapeSmallFont().deriveFont(FONT_SIZE);
	private static final String DEFAULT_HINT = "Click a category to expand it.";
	private static final Color ROW_COLOR = ColorScheme.DARKER_GRAY_COLOR;
	private static final String ORANGE = toHex(ColorScheme.BRAND_ORANGE);
	private static final String GREY = toHex(ColorScheme.LIGHT_GRAY_COLOR);
	private static final String MUTED = toHex(ColorScheme.MEDIUM_GRAY_COLOR);

	private final ChatCommandListConfig config;
	private final IconTextField searchBar = new IconTextField();
	private final JLabel hintLabel = new JLabel(DEFAULT_HINT);
	private final JPanel listPanel = new JPanel();
	private final Set<ChatCommandCategory> collapsed = EnumSet.noneOf(ChatCommandCategory.class);

	ChatCommandListPanel(ChatCommandListConfig config)
	{
		super(false);
		this.config = config;

		setLayout(new BorderLayout(0, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setBackground(ColorScheme.DARK_GRAY_COLOR);

		// Header: title, hint and search bar
		JPanel header = new JPanel();
		header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
		header.setOpaque(false);

		JLabel title = new JLabel("Chat Commands");
		title.setFont(BOLD_FONT);
		title.setForeground(Color.WHITE);
		title.setAlignmentX(LEFT_ALIGNMENT);
		header.add(title);

		hintLabel.setFont(SMALL_FONT);
		hintLabel.setForeground(ColorScheme.LIGHT_GRAY_COLOR);
		hintLabel.setAlignmentX(LEFT_ALIGNMENT);
		header.add(hintLabel);
		header.add(Box.createVerticalStrut(6));

		searchBar.setIcon(IconTextField.Icon.SEARCH);
		searchBar.setPreferredSize(new java.awt.Dimension(PANEL_WIDTH - 20, 30));
		searchBar.setBackground(ColorScheme.DARKER_GRAY_COLOR);
		searchBar.setHoverBackgroundColor(ColorScheme.DARK_GRAY_HOVER_COLOR);
		searchBar.setAlignmentX(LEFT_ALIGNMENT);
		searchBar.getDocument().addDocumentListener(new DocumentListener()
		{
			@Override
			public void insertUpdate(DocumentEvent e)
			{
				rebuild();
			}

			@Override
			public void removeUpdate(DocumentEvent e)
			{
				rebuild();
			}

			@Override
			public void changedUpdate(DocumentEvent e)
			{
				rebuild();
			}
		});
		header.add(searchBar);
		add(header, BorderLayout.NORTH);

		// Scrollable command list. Wrapping it in NORTH keeps rows from stretching vertically.
		listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
		listPanel.setBackground(ColorScheme.DARK_GRAY_COLOR);

		JPanel listWrapper = new JPanel(new BorderLayout());
		listWrapper.setBackground(ColorScheme.DARK_GRAY_COLOR);
		listWrapper.add(listPanel, BorderLayout.NORTH);

		JScrollPane scrollPane = new JScrollPane(listWrapper);
		scrollPane.setBorder(null);
		scrollPane.setBackground(ColorScheme.DARK_GRAY_COLOR);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);
		add(scrollPane, BorderLayout.CENTER);

		resetCollapsed();
	}

	/** Collapses or expands every category according to the "Start collapsed" setting, then rebuilds. */
	void resetCollapsed()
	{
		collapsed.clear();
		if (config.startCollapsed())
		{
			collapsed.addAll(EnumSet.allOf(ChatCommandCategory.class));
		}
		rebuild();
	}

	/** Rebuilds the list from the current config and search text. Call on the Swing thread. */
	void rebuild()
	{
		listPanel.removeAll();

		String query = searchBar.getText().trim();
		boolean searching = !query.isEmpty();
		int shown = 0;

		for (ChatCommandCategory category : ChatCommandCategory.values())
		{
			if (!isEnabled(category))
			{
				continue;
			}

			List<ChatCommand> matches = category.getCommands().stream()
				.filter(cmd -> cmd.matches(query))
				.collect(Collectors.toList());
			if (matches.isEmpty())
			{
				continue;
			}

			// While searching, always show matches even in collapsed categories.
			boolean open = searching || !collapsed.contains(category);
			listPanel.add(buildCategoryHeader(category, matches.size(), open, searching));

			if (open)
			{
				listPanel.add(buildNote(category.getNote()));
				for (ChatCommand cmd : matches)
				{
					listPanel.add(buildRow(cmd));
					listPanel.add(Box.createVerticalStrut(2));
				}
			}
			listPanel.add(Box.createVerticalStrut(8));
			shown += matches.size();
		}

		if (shown == 0)
		{
			JLabel empty = new JLabel(html("<span style='color:" + GREY + "'>No commands match \""
				+ escape(query) + "\".</span>"));
			empty.setBorder(BorderFactory.createEmptyBorder(8, 4, 0, 0));
			listPanel.add(empty);
		}

		listPanel.revalidate();
		listPanel.repaint();
	}

	private boolean isEnabled(ChatCommandCategory category)
	{
		switch (category)
		{
			case RUNELITE_LOOKUPS:
			case RUNELITE_COMMANDS:
				return config.showRuneLiteCommands();
			case OFFICIAL_ONLY:
				return config.showOfficialOnly();
			default:
				return true;
		}
	}

	private JComponent buildCategoryHeader(ChatCommandCategory category, int count, boolean open, boolean searching)
	{
		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(ColorScheme.DARKER_GRAY_COLOR.darker());
		header.setBorder(BorderFactory.createEmptyBorder(5, 6, 5, 6));
		header.setAlignmentX(LEFT_ALIGNMENT);

		JLabel name = new JLabel((open ? "\u25BE " : "\u25B8 ") + category.getDisplayName());
		name.setFont(BOLD_FONT);
		name.setForeground(Color.WHITE);
		header.add(name, BorderLayout.WEST);

		JLabel countLabel = new JLabel(String.valueOf(count));
		countLabel.setFont(SMALL_FONT);
		countLabel.setForeground(ColorScheme.LIGHT_GRAY_COLOR);
		header.add(countLabel, BorderLayout.EAST);

		if (!searching)
		{
			header.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			header.setToolTipText(open ? "Collapse" : "Expand");
			header.addMouseListener(new MouseAdapter()
			{
				@Override
				public void mouseClicked(MouseEvent e)
				{
					if (!collapsed.remove(category))
					{
						collapsed.add(category);
					}
					rebuild();
				}
			});
		}
		return capHeight(header);
	}

	private JComponent buildNote(String note)
	{
		JLabel label = new JLabel(html("<span style='color:" + MUTED + "'>" + escape(note) + "</span>"));
		label.setFont(SMALL_FONT);
		label.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		label.setAlignmentX(LEFT_ALIGNMENT);
		return label;
	}

	private JComponent buildRow(ChatCommand cmd)
	{
		JPanel row = new JPanel(new BorderLayout());
		row.setBackground(ROW_COLOR);
		row.setBorder(BorderFactory.createEmptyBorder(5, 6, 5, 6));
		row.setAlignmentX(LEFT_ALIGNMENT);

		StringBuilder text = new StringBuilder()
			.append("<b style='color:").append(ORANGE).append("'>").append(escape(cmd.getCommand())).append("</b><br>")
			.append("<span style='color:").append(GREY).append("'>").append(escape(cmd.getDescription())).append("</span>");
		if (cmd.getExample() != null)
		{
			text.append("<br><span style='color:").append(MUTED).append("'>e.g. </span>")
				.append("<span style='color:white'>").append(escape(cmd.getExample())).append("</span>");
		}

		JLabel label = new JLabel(html(text.toString()));
		label.setFont(SMALL_FONT);
		row.add(label, BorderLayout.CENTER);

		return capHeight(row);
	}

	/** Stops BoxLayout from stretching a component taller than it needs to be. */
	private static JComponent capHeight(JComponent component)
	{
		component.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, component.getPreferredSize().height));
		return component;
	}

	private static String html(String body)
	{
		return "<html><body style='width:" + TEXT_WIDTH + "px'>" + body + "</body></html>";
	}

	private static String escape(String s)
	{
		return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
	}

	private static String toHex(Color color)
	{
		return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
	}
}
