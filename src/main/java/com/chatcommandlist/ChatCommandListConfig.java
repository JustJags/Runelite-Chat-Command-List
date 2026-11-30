package com.chatcommandlist;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(ChatCommandListConfig.GROUP)
public interface ChatCommandListConfig extends Config
{
	String GROUP = "chatcommandlist";

	@ConfigItem(
		keyName = "showRuneLiteCommands",
		name = "Show RuneLite commands",
		description = "List the ! lookups and :: commands added by RuneLite plugins",
		position = 1
	)
	default boolean showRuneLiteCommands()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showOfficialOnly",
		name = "Show official-client-only",
		description = "Also list :: commands that only work in the official Jagex client",
		position = 2
	)
	default boolean showOfficialOnly()
	{
		return false;
	}

	@ConfigItem(
		keyName = "startCollapsed",
		name = "Start collapsed",
		description = "Collapse every category when the panel opens",
		position = 3
	)
	default boolean startCollapsed()
	{
		return true;
	}
}
