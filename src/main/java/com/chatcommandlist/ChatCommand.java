package com.chatcommandlist;

import java.util.Locale;

/**
 * A single entry shown in the sidebar.
 */
public final class ChatCommand
{
	/** What the player types, e.g. "!kc" or "red:". */
	private final String command;
	/** One-line explanation of what it does. */
	private final String description;
	/** An optional usage example (may be null). */
	private final String example;

	public ChatCommand(String command, String description, String example)
	{
		this.command = command;
		this.description = description;
		this.example = example;
	}

	public String getCommand()
	{
		return command;
	}

	public String getDescription()
	{
		return description;
	}

	public String getExample()
	{
		return example;
	}

	boolean matches(String query)
	{
		if (query == null || query.isEmpty())
		{
			return true;
		}
		String q = query.toLowerCase(Locale.ROOT);
		return command.toLowerCase(Locale.ROOT).contains(q)
			|| description.toLowerCase(Locale.ROOT).contains(q)
			|| (example != null && example.toLowerCase(Locale.ROOT).contains(q));
	}
}
