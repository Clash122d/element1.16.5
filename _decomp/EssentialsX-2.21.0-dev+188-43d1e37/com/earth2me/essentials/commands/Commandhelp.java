// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import java.util.Iterator;
import com.earth2me.essentials.textreader.IText;
import com.earth2me.essentials.textreader.TextPager;
import com.earth2me.essentials.textreader.KeywordReplacer;
import java.util.Locale;
import com.earth2me.essentials.textreader.HelpInput;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.MissingResourceException;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.Command;
import java.util.Map;
import net.ess3.provider.KnownCommandsProvider;
import com.earth2me.essentials.textreader.TextInput;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandhelp extends EssentialsCommand
{
    public Commandhelp() {
        super("help");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        String pageStr = (args.length > 0) ? args[0] : null;
        String chapterPageStr = (args.length > 1) ? args[1] : null;
        String command = commandLabel;
        final IText input = new TextInput(user.getSource(), "help", false, this.ess);
        IText output;
        if (input.getLines().isEmpty()) {
            if (pageStr != null && pageStr.startsWith("/")) {
                final String cmd = pageStr.substring(1);
                for (final Map.Entry<String, Command> knownCmd : this.ess.provider(KnownCommandsProvider.class).getKnownCommands().entrySet()) {
                    if (knownCmd.getKey().equalsIgnoreCase(cmd)) {
                        final Command bukkit = knownCmd.getValue();
                        final boolean isEssCommand = bukkit instanceof PluginIdentifiableCommand && ((PluginIdentifiableCommand)bukkit).getPlugin().equals((Object)this.ess);
                        final IEssentialsCommand essCommand = isEssCommand ? this.ess.getCommandMap().get(bukkit.getName()) : null;
                        user.sendTl("commandHelpLine1", cmd);
                        String description = bukkit.getDescription();
                        if (essCommand != null) {
                            try {
                                description = user.playerTl(bukkit.getName() + "CommandDescription", new Object[0]);
                            }
                            catch (final MissingResourceException ex) {}
                        }
                        user.sendTl("commandHelpLine2", description);
                        user.sendTl("commandHelpLine4", bukkit.getAliases().toString());
                        user.sendTl("commandHelpLine3", new Object[0]);
                        if (essCommand != null && !essCommand.getUsageStrings().isEmpty()) {
                            for (final Map.Entry<String, String> usage : essCommand.getUsageStrings().entrySet()) {
                                user.sendTl("commandHelpLineUsage", AdventureUtil.parsed(usage.getKey().replace("<command>", cmd)), AdventureUtil.parsed(usage.getValue()));
                            }
                        }
                        else {
                            user.sendMessage(bukkit.getUsage());
                        }
                        return;
                    }
                }
            }
            if (NumberUtil.isInt(pageStr) || pageStr == null) {
                output = new HelpInput(user, "", this.ess);
            }
            else {
                if (pageStr.length() > 26) {
                    pageStr = pageStr.substring(0, 25);
                }
                output = new HelpInput(user, pageStr.toLowerCase(Locale.ENGLISH), this.ess);
                command = command.concat(" ").concat(pageStr);
                pageStr = chapterPageStr;
            }
            chapterPageStr = null;
        }
        else {
            user.setDisplayNick();
            output = new KeywordReplacer(input, user.getSource(), this.ess);
        }
        final TextPager pager = new TextPager(output);
        pager.showPage(pageStr, chapterPageStr, command, user.getSource());
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        sender.sendTl("helpConsole", new Object[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> suggestions = new ArrayList<String>(this.getCommands(server));
            suggestions.addAll(this.getPlugins(server));
            return suggestions;
        }
        return Collections.emptyList();
    }
}
