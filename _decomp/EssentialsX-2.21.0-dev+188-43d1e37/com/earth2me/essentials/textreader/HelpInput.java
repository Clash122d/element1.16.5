// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import org.bukkit.plugin.PluginDescriptionFile;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import com.google.common.collect.Multimap;
import java.util.logging.Level;
import java.util.Collection;
import java.util.Locale;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.Command;
import net.ess3.provider.KnownCommandsProvider;
import com.google.common.collect.HashMultimap;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.HashMap;
import java.util.ArrayList;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;
import java.util.Map;
import java.util.List;

public class HelpInput implements IText
{
    private final transient List<String> lines;
    private final transient List<String> chapters;
    private final transient Map<String, Integer> bookmarks;
    
    public HelpInput(final User user, final String match, final IEssentials ess) {
        this.lines = new ArrayList<String>();
        this.chapters = new ArrayList<String>();
        this.bookmarks = new HashMap<String, Integer>();
        boolean reported = false;
        final List<String> newLines = new ArrayList<String>();
        String pluginName = "";
        String pluginNameLow = "";
        if (!match.equalsIgnoreCase("")) {
            this.lines.add(AdventureUtil.miniToLegacy(user.playerTl("helpMatching", match)));
        }
        final Multimap<Plugin, Command> pluginCommands = (Multimap<Plugin, Command>)HashMultimap.create();
        for (final Command command : ess.provider(KnownCommandsProvider.class).getKnownCommands().values()) {
            if (!(command instanceof PluginIdentifiableCommand)) {
                continue;
            }
            final PluginIdentifiableCommand pluginIdentifiableCommand = (PluginIdentifiableCommand)command;
            pluginCommands.put((Object)pluginIdentifiableCommand.getPlugin(), (Object)command);
        }
        for (final Plugin p : ess.getServer().getPluginManager().getPlugins()) {
            try {
                final List<String> pluginLines = new ArrayList<String>();
                final PluginDescriptionFile desc = p.getDescription();
                final Map<String, Map<String, Object>> cmds = desc.getCommands();
                pluginName = p.getDescription().getName();
                pluginNameLow = pluginName.toLowerCase(Locale.ENGLISH);
                if (pluginNameLow.equals(match)) {
                    this.lines.clear();
                    newLines.clear();
                    this.lines.add(AdventureUtil.miniToLegacy(user.playerTl("helpFrom", p.getDescription().getName())));
                }
                final boolean isOnWhitelist = user.isAuthorized("essentials.help." + pluginNameLow);
                for (final Command command2 : pluginCommands.get((Object)p)) {
                    try {
                        final String commandName = command2.getName();
                        final String commandDescription = command2.getDescription();
                        if (!match.equalsIgnoreCase("") && !pluginNameLow.contains(match) && !commandName.toLowerCase(Locale.ENGLISH).contains(match) && !commandDescription.toLowerCase(Locale.ENGLISH).contains(match)) {
                            continue;
                        }
                        if (pluginNameLow.contains("essentials")) {
                            final String node = "essentials." + commandName;
                            if (ess.getSettings().isCommandDisabled(commandName) || !user.isAuthorized(node)) {
                                continue;
                            }
                            pluginLines.add(AdventureUtil.miniToLegacy(user.playerTl("helpLine", commandName, commandDescription)));
                        }
                        else {
                            if (!ess.getSettings().showNonEssCommandsInHelp()) {
                                continue;
                            }
                            final String permissionRaw = command2.getPermission();
                            String[] permissions;
                            if (permissionRaw == null) {
                                permissions = new String[0];
                            }
                            else {
                                permissions = permissionRaw.split(";");
                            }
                            if (isOnWhitelist || user.isAuthorized("essentials.help." + pluginNameLow + "." + commandName)) {
                                pluginLines.add(AdventureUtil.miniToLegacy(user.playerTl("helpLine", commandName, commandDescription)));
                            }
                            else if (permissions.length != 0) {
                                boolean enabled = false;
                                for (final String permission : permissions) {
                                    if (user.isAuthorized(permission)) {
                                        enabled = true;
                                        break;
                                    }
                                }
                                if (!enabled) {
                                    continue;
                                }
                                pluginLines.add(AdventureUtil.miniToLegacy(user.playerTl("helpLine", commandName, commandDescription)));
                            }
                            else {
                                if (ess.getSettings().hidePermissionlessHelp()) {
                                    continue;
                                }
                                pluginLines.add(AdventureUtil.miniToLegacy(user.playerTl("helpLine", commandName, commandDescription)));
                            }
                        }
                    }
                    catch (final NullPointerException ex2) {}
                }
                if (!pluginLines.isEmpty()) {
                    newLines.addAll(pluginLines);
                    if (pluginNameLow.equals(match)) {
                        break;
                    }
                    if (match.equalsIgnoreCase("")) {
                        this.lines.add(AdventureUtil.miniToLegacy(user.playerTl("helpPlugin", pluginName, pluginNameLow)));
                    }
                }
            }
            catch (final NullPointerException ex3) {}
            catch (final Exception ex) {
                if (!reported) {
                    ess.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(user.playerTl("commandHelpFailedForPlugin", pluginNameLow)), ex);
                }
                reported = true;
            }
        }
        this.lines.addAll(newLines);
    }
    
    @Override
    public List<String> getLines() {
        return this.lines;
    }
    
    @Override
    public List<String> getChapters() {
        return this.chapters;
    }
    
    @Override
    public Map<String, Integer> getBookmarks() {
        return this.bookmarks;
    }
}
