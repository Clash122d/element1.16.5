// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import java.util.TreeSet;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.wimbli.WorldBorder.cmd.CmdCommands;
import com.wimbli.WorldBorder.cmd.CmdDebug;
import com.wimbli.WorldBorder.cmd.CmdReload;
import com.wimbli.WorldBorder.cmd.CmdDenypearl;
import com.wimbli.WorldBorder.cmd.CmdPortal;
import com.wimbli.WorldBorder.cmd.CmdFillautosave;
import com.wimbli.WorldBorder.cmd.CmdRemount;
import com.wimbli.WorldBorder.cmd.CmdDynmapmsg;
import com.wimbli.WorldBorder.cmd.CmdDynmap;
import com.wimbli.WorldBorder.cmd.CmdDelay;
import com.wimbli.WorldBorder.cmd.CmdPreventSpawn;
import com.wimbli.WorldBorder.cmd.CmdPreventPlace;
import com.wimbli.WorldBorder.cmd.CmdWshape;
import com.wimbli.WorldBorder.cmd.CmdSetmsg;
import com.wimbli.WorldBorder.cmd.CmdGetmsg;
import com.wimbli.WorldBorder.cmd.CmdWhoosh;
import com.wimbli.WorldBorder.cmd.CmdWrap;
import com.wimbli.WorldBorder.cmd.CmdKnockback;
import com.wimbli.WorldBorder.cmd.CmdBypasslist;
import com.wimbli.WorldBorder.cmd.CmdBypass;
import com.wimbli.WorldBorder.cmd.CmdTrim;
import com.wimbli.WorldBorder.cmd.CmdFill;
import com.wimbli.WorldBorder.cmd.CmdClear;
import com.wimbli.WorldBorder.cmd.CmdShape;
import com.wimbli.WorldBorder.cmd.CmdList;
import com.wimbli.WorldBorder.cmd.CmdRadius;
import com.wimbli.WorldBorder.cmd.CmdSetcorners;
import com.wimbli.WorldBorder.cmd.CmdSet;
import com.wimbli.WorldBorder.cmd.CmdHelp;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import com.wimbli.WorldBorder.cmd.WBCmd;
import java.util.Map;
import org.bukkit.command.CommandExecutor;

public class WBCommand implements CommandExecutor
{
    public Map<String, WBCmd> subCommands;
    private final Set<String> subCommandsWithWorldNames;
    private boolean wasWorldQuotation;
    
    public WBCommand() {
        this.subCommands = new LinkedHashMap<String, WBCmd>();
        this.subCommandsWithWorldNames = new LinkedHashSet<String>();
        this.wasWorldQuotation = false;
        this.addCmd(new CmdHelp());
        this.addCmd(new CmdSet());
        this.addCmd(new CmdSetcorners());
        this.addCmd(new CmdRadius());
        this.addCmd(new CmdList());
        this.addCmd(new CmdShape());
        this.addCmd(new CmdClear());
        this.addCmd(new CmdFill());
        this.addCmd(new CmdTrim());
        this.addCmd(new CmdBypass());
        this.addCmd(new CmdBypasslist());
        this.addCmd(new CmdKnockback());
        this.addCmd(new CmdWrap());
        this.addCmd(new CmdWhoosh());
        this.addCmd(new CmdGetmsg());
        this.addCmd(new CmdSetmsg());
        this.addCmd(new CmdWshape());
        this.addCmd(new CmdPreventPlace());
        this.addCmd(new CmdPreventSpawn());
        this.addCmd(new CmdDelay());
        this.addCmd(new CmdDynmap());
        this.addCmd(new CmdDynmapmsg());
        this.addCmd(new CmdRemount());
        this.addCmd(new CmdFillautosave());
        this.addCmd(new CmdPortal());
        this.addCmd(new CmdDenypearl());
        this.addCmd(new CmdReload());
        this.addCmd(new CmdDebug());
        this.addCmd(new CmdCommands());
    }
    
    private void addCmd(final WBCmd cmd) {
        this.subCommands.put(cmd.name, cmd);
        if (cmd.hasWorldNameInput) {
            this.subCommandsWithWorldNames.add(cmd.name);
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] split) {
        final Player player = (sender instanceof Player) ? sender : null;
        final List<String> params = this.concatenateQuotedWorldName(split);
        String worldName = null;
        if (this.wasWorldQuotation || (params.size() > 1 && !this.subCommands.containsKey(params.get(0)) && this.subCommandsWithWorldNames.contains(params.get(1)))) {
            worldName = params.get(0);
        }
        if (params.isEmpty()) {
            params.add(0, "commands");
        }
        String cmdName = (worldName == null) ? params.get(0).toLowerCase() : params.get(1).toLowerCase();
        params.remove(0);
        if (worldName != null) {
            params.remove(0);
        }
        if (!this.subCommands.containsKey(cmdName)) {
            int page = (player != null) ? 1 : 0;
            try {
                page = Integer.parseInt(cmdName);
            }
            catch (final NumberFormatException ignored) {
                sender.sendMessage(WBCmd.C_ERR + "Command not recognized. Showing command list.");
            }
            cmdName = "commands";
            params.add(0, Integer.toString(page));
        }
        final WBCmd subCommand = this.subCommands.get(cmdName);
        if (!Config.HasPermission(player, subCommand.permission)) {
            return true;
        }
        if (player == null && subCommand.hasWorldNameInput && subCommand.consoleRequiresWorldName && worldName == null) {
            sender.sendMessage(WBCmd.C_ERR + "This command requires a world to be specified if run by the console.");
            subCommand.sendCmdHelp(sender);
            return true;
        }
        if (params.size() < subCommand.minParams || params.size() > subCommand.maxParams) {
            if (subCommand.maxParams == 0) {
                sender.sendMessage(WBCmd.C_ERR + "This command does not accept any parameters.");
            }
            else {
                sender.sendMessage(WBCmd.C_ERR + "You have not provided a valid number of parameters.");
            }
            subCommand.sendCmdHelp(sender);
            return true;
        }
        subCommand.execute(sender, player, params, worldName);
        return true;
    }
    
    private List<String> concatenateQuotedWorldName(final String[] split) {
        this.wasWorldQuotation = false;
        List<String> args = new ArrayList<String>(Arrays.asList(split));
        int startIndex = -1;
        for (int i = 0; i < args.size(); ++i) {
            if (args.get(i).startsWith("\"")) {
                startIndex = i;
                break;
            }
        }
        if (startIndex == -1) {
            return args;
        }
        if (args.get(startIndex).endsWith("\"")) {
            args.set(startIndex, args.get(startIndex).substring(1, args.get(startIndex).length() - 1));
            if (startIndex == 0) {
                this.wasWorldQuotation = true;
            }
        }
        else {
            final List<String> concat = new ArrayList<String>(args);
            final Iterator<String> concatI = concat.iterator();
            for (int j = 1; j < startIndex + 1; ++j) {
                concatI.next();
            }
            final StringBuilder quote = new StringBuilder(concatI.next());
            while (concatI.hasNext()) {
                final String next = concatI.next();
                concatI.remove();
                quote.append(" ");
                quote.append(next);
                if (next.endsWith("\"")) {
                    concat.set(startIndex, quote.substring());
                    args = concat;
                    if (startIndex == 0) {
                        this.wasWorldQuotation = true;
                        break;
                    }
                    break;
                }
            }
        }
        return args;
    }
    
    public Set<String> getCommandNames() {
        final Set<String> commands = new TreeSet<String>(this.subCommands.keySet());
        commands.remove("commands");
        return commands;
    }
}
