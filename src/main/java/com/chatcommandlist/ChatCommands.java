package com.chatcommandlist;

import java.util.List;

/**
 * The reference data. Sources: the OSRS Wiki chat interface page, the RuneLite
 * Chat Commands wiki page and the RuneLite client source (ChatCommandsPlugin,
 * SlayerPlugin, RaidsPlugin, WorldHopperPlugin, TimeTrackingPlugin).
 */
final class ChatCommands
{
	private ChatCommands()
	{
	}

	private static ChatCommand c(String command, String description, String example)
	{
		return new ChatCommand(command, description, example);
	}

	private static ChatCommand c(String command, String description)
	{
		return new ChatCommand(command, description, null);
	}

	static final List<ChatCommand> CHAT_CHANNELS = List.of(
		c("/p", "Send one message to public chat.", "/p Hello"),
		c("/  or  /f", "Send one message to your friends chat channel.", "/Anyone selling sharks?"),
		c("//  or  /c", "Send one message to your clan chat.", "//Hello clan"),
		c("///  or  /gc", "Send one message to the guest clan chat you're in.", "///Thanks for having me"),
		c("////  or  /g", "Send one message to your group (Group Ironman only).", "////Bank run?"),
		c("/@p", "Sticky: set the chat box to public chat (turns off any other sticky mode)."),
		c("/@f", "Sticky: everything you type goes to friends chat."),
		c("/@c", "Sticky: everything you type goes to clan chat."),
		c("/@gc", "Sticky: everything you type goes to guest clan chat."),
		c("/@g", "Sticky: everything you type goes to group chat (Group Ironman only).")
	);

	static final List<ChatCommand> CHAT_COLOURS = List.of(
		c("yellow:", "Default public chat colour.", "yellow:Hello"),
		c("red:", "Red text.", "red:Hello"),
		c("green:", "Green text.", "green:Hello"),
		c("cyan:", "Cyan text.", "cyan:Hello"),
		c("purple:", "Purple text.", "purple:Hello"),
		c("white:", "White text.", "white:Hello"),
		c("flash1:", "Flashes red and yellow.", "flash1:Hello"),
		c("flash2:", "Flashes cyan and blue.", "flash2:Hello"),
		c("flash3:", "Flashes light and dark green.", "flash3:Hello"),
		c("glow1:", "Fades red, orange, yellow, green and cyan.", "glow1:Hello"),
		c("glow2:", "Fades red, magenta, blue and dark red.", "glow2:Hello"),
		c("glow3:", "Fades white, green and cyan.", "glow3:Hello"),
		c("rainbow:", "Rainbow-coloured text.", "rainbow:Hello"),
		c("pattern<codes>:", "Custom stripes from 1-8 colour codes (see the OSRS Wiki for the code key).", "patternq3q3q3q3:Hello")
	);

	static final List<ChatCommand> CHAT_ANIMATIONS = List.of(
		c("wave:", "Text bobs up and down.", "wave:Hello"),
		c("wave2:", "Text waves diagonally.", "wave2:Hello"),
		c("shake:", "Text shakes in place.", "shake:Hello"),
		c("slide:", "Text slides in from above and out below.", "slide:Hello"),
		c("scroll:", "Text scrolls from right to left.", "scroll:Hello")
	);

	static final List<ChatCommand> GAME_COMMANDS = List.of(
		c("::wiki <search>", "Opens the OSRS Wiki in your browser with that search.", "::wiki abyssal whip"),
		c("::renderself", "Toggles whether you can see your own character."),
		c("::toggleroof", "Hides roofs for this session (::toggleroofs also works)."),
		c("::displayfps", "Shows FPS and memory use."),
		c("::<emote name>", "Performs an unlocked emote by name.", "::wave"),
		c("::settilerendermode 0|1", "0 = camera-based tile rendering, 1 = target-based.", "::settilerendermode 1"),
		c("::bank", "Does nothing useful - your character just says something silly.")
	);

	static final List<ChatCommand> RUNELITE_LOOKUPS = List.of(
		c("!price <item>", "Grand Exchange price of an item.", "!price twisted bow"),
		c("!lvl <skill>", "A skill's level and XP. Short names work (atk, str, rc...).", "!lvl slayer"),
		c("!total", "Total level (same as !lvl total)."),
		c("!cmb", "Combat level."),
		c("!qp", "Quest points."),
		c("!kc <boss/activity>", "Kill count. Open the boss log or Adventure Log once so RuneLite records it.", "!kc zulrah"),
		c("!pb <boss/activity>", "Personal best time.", "!pb toa expert 3"),
		c("!clues [tier]", "Clue scrolls completed, total or by tier.", "!clues hard"),
		c("!ca", "Combat Achievements progress."),
		c("!clog", "Collection log progress."),
		c("!pets", "Your pets (open the collection log pet page first)."),
		c("!task", "Current Slayer task (Slayer plugin)."),
		c("!layout", "Chambers of Xeric room layout (Raids plugin)."),
		c("!gc", "Barbarian Assault high gamble count."),
		c("!lms", "Last Man Standing rank."),
		c("!bh", "Bounty Hunter (hunter) rank."),
		c("!bhrogue", "Bounty Hunter (rogue) rank."),
		c("!sw", "Soul Wars zeal."),
		c("!lp", "League points (during Leagues)."),
		c("!duels", "Duel Arena wins and losses.")
	);

	static final List<ChatCommand> RUNELITE_COMMANDS = List.of(
		c("::hop <world>", "Hops to the given world (World Hopper plugin).", "::hop 302"),
		c("::resetfarmtick", "Resets the farming tick offset (Time Tracking plugin).")
	);

	static final List<ChatCommand> OFFICIAL_ONLY = List.of(
		c("::toggleantidrag", "Inventory anti-drag (hold Shift to move items)."),
		c("::uiquality 0|1|2", "UI scaling: 0 nearest neighbour, 1 linear, 2 bicubic."),
		c("::setwindowsize <w> <h>", "Sets the game window size.", "::setwindowsize 1280 720"),
		c("::chattimestamp <mode>", "Chat timestamps: NONE, SERVER or LOCAL.", "::chattimestamp LOCAL"),
		c("::repairlt", "Repairs a corrupted Loot Tracker database.")
	);
}
