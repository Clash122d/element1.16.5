// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextColor;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextDecoration;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.Nullable;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;

public enum Messages
{
    PLUGIN_TITLE(Component.empty().append(Component.text("Deluxe", NamedTextColor.GOLD, TextDecoration.BOLD)).append(Component.text("Menus", NamedTextColor.YELLOW))), 
    PLUGIN_VERSION(Messages.PLUGIN_TITLE.message.append(Component.space()).append(Component.text("version", NamedTextColor.WHITE)).append(Component.space()).append(Component.text("<version>", NamedTextColor.YELLOW)).append(Component.newline()).append(Component.text("Created by", NamedTextColor.GRAY)).append(Component.space()).append(Component.text("<authors>", NamedTextColor.WHITE))), 
    HELP(Messages.PLUGIN_TITLE.message.append(Component.space()).append(Component.text("help", NamedTextColor.WHITE)).append(Component.newline()).append(Component.text(">", NamedTextColor.AQUA)).append(Component.space().append(Component.space())).append(Component.text("/dm open <menu-name> [player]", NamedTextColor.WHITE)).append(Component.newline()).append(Component.text(">", NamedTextColor.AQUA)).append(Component.space().append(Component.space())).append(Component.text("/dm list", NamedTextColor.WHITE))), 
    HELP_ADMIN(Messages.HELP.message.append(Component.newline()).append(Component.text(">", NamedTextColor.AQUA)).append(Component.space().append(Component.space())).append(Component.text("/dm execute <player> <action>", NamedTextColor.WHITE)).append(Component.newline()).append(Component.text(">", NamedTextColor.AQUA)).append(Component.space().append(Component.space())).append(Component.text("/dm reload [menu]", NamedTextColor.WHITE))), 
    NO_PERMISSION((Component)Component.text("You don't have permission to do that!", NamedTextColor.RED)), 
    NO_PERMISSION_PLAYER_ARGUMENT((Component)Component.text("You don't have permission to use the argument -p:<player>!", NamedTextColor.RED)), 
    WRONG_USAGE_BASE(Component.empty().append(Component.text("Incorrect Usage!", NamedTextColor.RED)).append(Component.space()).append(Component.text("Use")).append(Component.space())), 
    WRONG_USAGE(Messages.WRONG_USAGE_BASE.message.append(Component.text("/dm help", NamedTextColor.GRAY))), 
    WRONG_USAGE_EXECUTE_COMMAND(Messages.WRONG_USAGE_BASE.message.append(Component.text("/dm execute <player> <action>", NamedTextColor.GRAY))), 
    WRONG_USAGE_DUMP_COMMAND(Messages.WRONG_USAGE_BASE.message.append(Component.text("/dm dump <menu-name/config>", NamedTextColor.GRAY))), 
    WRONG_USAGE_OPEN_COMMAND(Messages.WRONG_USAGE_BASE.message.append(Component.text("/dm open <menu-name> [player]", NamedTextColor.GRAY))), 
    PLAYER_IS_NOT_ONLINE(Component.empty().append(Component.text("Player:", NamedTextColor.RED)).append(Component.space()).append(Component.text("<player>", NamedTextColor.WHITE)).append(Component.space()).append(Component.text("is not online!", NamedTextColor.RED))), 
    PLAYER_IS_EXEMPT(Component.text("<player>", NamedTextColor.WHITE).append(Component.space()).append(Component.text("is exempt from placeholder target arguments.", NamedTextColor.GRAY))), 
    MUST_SPECIFY_PLAYER((Component)Component.text("You must specify a player to open a menu for!", NamedTextColor.RED)), 
    WRONG_ACTION_TYPE((Component)Component.text("Action type specified does not exist!", NamedTextColor.RED)), 
    CHANCE_FAIL((Component)Component.text("The chance for this action determined the action should not execute!", NamedTextColor.RED)), 
    ACTION_TO_BE_EXECUTED(Component.text("Action set to be executed in", NamedTextColor.GREEN).append(Component.space()).append(Component.text("<amount>")).append(Component.space()).append(Component.text("ticks."))), 
    ACTION_EXECUTED_FOR(Component.text("Action executed for player:", NamedTextColor.GREEN).append(Component.space()).append(Component.text("<player>"))), 
    RELOAD_FAIL((Component)Component.text("Errors detected in config.yml. Failed to reload.", NamedTextColor.RED)), 
    RELOAD_SUCCESS(Messages.PLUGIN_TITLE.message.append(Component.space()).append(Component.text("successfully reloaded!", NamedTextColor.GREEN))), 
    INVALID_MENU(Component.text("Could not find menu:", NamedTextColor.RED).append(Component.space()).append(Component.text("<menu>", NamedTextColor.GOLD)).append(Component.text(".", NamedTextColor.RED))), 
    MENU_RELOADED(Component.text("<menu>", NamedTextColor.GOLD).append(Component.space()).append(Component.text("menu successfully reloaded!", NamedTextColor.GREEN))), 
    MENU_NOT_RELOADED(Component.text("<menu>", NamedTextColor.GOLD).append(Component.space()).append(Component.text("menu could not be reloaded!", NamedTextColor.RED))), 
    MENU_LOADED((Component)Component.text("<amount> menu loaded...", NamedTextColor.YELLOW)), 
    MENUS_LOADED((Component)Component.text("<amount> menus loaded...", NamedTextColor.YELLOW)), 
    DUMP_FAILED((Component)Component.text("Failed to create and post dump!", NamedTextColor.RED)), 
    DUMP_SUCCESS((Component)Component.text("Dump created successfully! Find it at: ", NamedTextColor.GREEN)), 
    UPDATE_AVAILABLE(Component.text("An update for", NamedTextColor.GREEN).append(Component.space()).append(Messages.PLUGIN_TITLE.message()).append(Component.space()).append(Component.text("is available. Version", NamedTextColor.GREEN)).append(Component.space()).append(Component.text("<latest-version>", NamedTextColor.WHITE)).append(Component.text(", You are running", NamedTextColor.GREEN)).append(Component.space()).append(Component.text("<current-version>", NamedTextColor.WHITE)).append(Component.newline()).append(Component.text("Download the latest version at:", NamedTextColor.GREEN)).append(Component.space()).append(Component.text("https://www.spigotmc.org/resources/deluxemenus.11734/", NamedTextColor.WHITE)));
    
    private final Component message;
    private static final Map<String, Messages> BY_NAME;
    
    private Messages(final Component message) {
        this.message = message;
    }
    
    @NotNull
    public Component message() {
        return this.message;
    }
    
    @Nullable
    public static Messages getMessage(@NotNull final String name) {
        return Messages.BY_NAME.getOrDefault(name.toLowerCase(Locale.getDefault()), null);
    }
    
    static {
        BY_NAME = new HashMap<String, Messages>();
        for (final Messages message : values()) {
            Messages.BY_NAME.put(message.name().toLowerCase(Locale.getDefault()), message);
        }
    }
}
