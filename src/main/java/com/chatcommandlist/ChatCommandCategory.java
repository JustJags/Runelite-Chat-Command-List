package com.chatcommandlist;

import java.util.List;

public enum ChatCommandCategory
{
	CHAT_CHANNELS(
		"Chat channels",
		"Start a message with a prefix to send it to that channel. The /@ forms are sticky and stay on until you log out.",
		ChatCommands.CHAT_CHANNELS),
	CHAT_COLOURS(
		"Text colours & glows",
		"Type the effect, a colon, then your message. Only shows in public chat.",
		ChatCommands.CHAT_COLOURS),
	CHAT_ANIMATIONS(
		"Text animations",
		"Combine one colour with one animation, colour first: red:wave:Hello",
		ChatCommands.CHAT_ANIMATIONS),
	GAME_COMMANDS(
		"Game :: commands",
		"Built into the game client; work in RuneLite too.",
		ChatCommands.GAME_COMMANDS),
	RUNELITE_LOOKUPS(
		"RuneLite ! lookups",
		"Answered by RuneLite plugins (mostly Chat Commands). Other RuneLite users see the result too.",
		ChatCommands.RUNELITE_LOOKUPS),
	RUNELITE_COMMANDS(
		"RuneLite :: commands",
		"Handled by built-in RuneLite plugins.",
		ChatCommands.RUNELITE_COMMANDS),
	OFFICIAL_ONLY(
		"Official client only",
		"These do nothing in RuneLite; listed for reference.",
		ChatCommands.OFFICIAL_ONLY);

	private final String displayName;
	private final String note;
	private final List<ChatCommand> commands;

	ChatCommandCategory(String displayName, String note, List<ChatCommand> commands)
	{
		this.displayName = displayName;
		this.note = note;
		this.commands = commands;
	}

	public String getDisplayName()
	{
		return displayName;
	}

	public String getNote()
	{
		return note;
	}

	public List<ChatCommand> getCommands()
	{
		return commands;
	}
}
