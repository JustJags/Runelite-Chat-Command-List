package com.chatcommandlist;

import com.google.inject.Provides;
import java.awt.image.BufferedImage;
import javax.inject.Inject;
import javax.swing.SwingUtilities;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

@PluginDescriptor(
	name = "Chat Command List",
	description = "A sidebar panel listing every chat box command",
	tags = {"chat", "commands", "list", "help", "reference", "prefix", "effects"}
)
public class ChatCommandListPlugin extends Plugin
{
	@Inject
	private ClientToolbar clientToolbar;

	@Inject
	private ChatCommandListConfig config;

	private ChatCommandListPanel panel;
	private NavigationButton navButton;

	@Override
	protected void startUp()
	{
		panel = new ChatCommandListPanel(config);

		BufferedImage icon = ImageUtil.loadImageResource(getClass(), "icon.png");
		navButton = NavigationButton.builder()
			.tooltip("Chat Commands")
			.icon(icon)
			.priority(8)
			.panel(panel)
			.build();

		clientToolbar.addNavigation(navButton);
	}

	@Override
	protected void shutDown()
	{
		clientToolbar.removeNavigation(navButton);
		navButton = null;
		panel = null;
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (ChatCommandListConfig.GROUP.equals(event.getGroup()) && panel != null)
		{
			ChatCommandListPanel p = panel;
			if ("startCollapsed".equals(event.getKey()))
			{
				SwingUtilities.invokeLater(p::resetCollapsed);
			}
			else
			{
				SwingUtilities.invokeLater(p::rebuild);
			}
		}
	}

	@Provides
	ChatCommandListConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(ChatCommandListConfig.class);
	}
}
