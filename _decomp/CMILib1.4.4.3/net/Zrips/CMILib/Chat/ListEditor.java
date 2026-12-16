// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import java.util.Iterator;
import net.Zrips.CMILib.Container.CMICommands;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.commands.CommandsHandler;
import org.bukkit.command.CommandSender;
import java.util.List;
import java.util.Random;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.HashMap;

public class ListEditor
{
    private static HashMap<UUID, String> chatMap;
    private static HashMap<UUID, ShadowCommand> shadowCommand;
    public static final String questionMarkReplacer = "<>-<>";
    
    public static String addShadowCmd(final Player player, final String cmd, final Boolean infinite, final ShadowCommandType type) {
        String id = String.valueOf(new Random().nextInt(Integer.MAX_VALUE)) + (infinite ? "i" : "");
        final ShadowCommand shadow = ListEditor.shadowCommand.getOrDefault(player.getUniqueId(), new ShadowCommand());
        id = shadow.add(id, cmd, type);
        ListEditor.shadowCommand.put(player.getUniqueId(), shadow);
        return id;
    }
    
    public static ShadowCommandInfo getShadowCommand(final Player player, final String id) {
        final ShadowCommand shadow = ListEditor.shadowCommand.get(player.getUniqueId());
        if (shadow == null) {
            return null;
        }
        return shadow.get(id);
    }
    
    public static boolean isChatEditing(final Player player) {
        return ListEditor.chatMap.containsKey(player.getUniqueId());
    }
    
    public static void addChatEditor(final Player player, String cmd) {
        if (player == null) {
            return;
        }
        if (!cmd.endsWith(" ")) {
            cmd += " ";
        }
        ListEditor.chatMap.put(player.getUniqueId(), cmd);
    }
    
    public static void removeChatEditor(final Player player) {
        ListEditor.chatMap.remove(player.getUniqueId());
    }
    
    public static String getChatEditorCmd(final Player player) {
        return ListEditor.chatMap.get(player.getUniqueId());
    }
    
    public static List<String> move(final List<String> list, final int place, final listMoveDirection direction) {
        final int from = place;
        final int to = from + direction.getDir();
        String tocmd = "";
        String fromcmd = "";
        if (list.size() >= to + 1 && to >= 0) {
            tocmd = list.get(to);
        }
        if (list.size() >= from + 1 && from >= 0) {
            fromcmd = list.get(from);
        }
        if (!tocmd.isEmpty() && !fromcmd.isEmpty()) {
            list.set(to, fromcmd);
            list.set(from, tocmd);
        }
        return list;
    }
    
    public static boolean processListEditing(final String[] args, final CommandSender sender, final String cmd, final String name, final List<String> list, final boolean add, final String subCommand, final boolean fillEmpty, final listEditorType type) {
        final String cmdprefix = CommandsHandler.getLabel() + " " + cmd + " " + subCommand + " " + name;
        if (args.length == 2) {
            int i = 0;
            RawMessage rm = new RawMessage();
            rm.show(sender);
            for (final String one : list) {
                rm = new RawMessage();
                rm.addText(LC.modify_listUpSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_listUpSymbolHover.getLocale(new Object[0])).addCommand(cmdprefix + " moveup " + i);
                rm.addText(LC.modify_listDownSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_listDownSymbolHover.getLocale(new Object[0])).addCommand(cmdprefix + " movedown " + i);
                if ((one.isEmpty() || one.equalsIgnoreCase(" ")) && fillEmpty) {
                    rm.addText(LC.modify_commandList.getLocale("[command]", LC.modify_emptyLine.getLocale(new Object[0]))).addHover(LC.modify_editSymbolHover.getLocale("[text]", "")).addCommand(cmdprefix + " edit " + i);
                }
                else {
                    rm.addText(LC.modify_commandList.getLocale("[command]", one)).addHover(LC.modify_editSymbolHover.getLocale("[text]", "")).addCommand(cmdprefix + " edit " + i);
                }
                rm.addText(LC.modify_deleteSymbol.getLocale(new Object[0])).addHover(LC.modify_deleteSymbolHover.getLocale("[text]", one)).addCommand(cmdprefix + " remove " + i);
                rm.show(sender);
                ++i;
            }
            rm = new RawMessage();
            if (add) {
                rm.addText(LC.modify_addSymbol.getLocale(new Object[0])).addHover(LC.modify_addSymbolHover.getLocale(new Object[0])).addCommand(cmdprefix + " add");
            }
            rm.show(sender);
            return true;
        }
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (args.length >= 2) {
            if (name == null || cmd == null) {
                return false;
            }
            if (args.length == 3) {
                final String s = args[2];
                switch (s) {
                    case "add": {
                        addChatEditor(player, cmdprefix + " add");
                        final RawMessage rm2 = new RawMessage();
                        switch (type) {
                            case commands: {
                                rm2.addText(LC.modify_commandAddInfo).addHover(LC.modify_commandAddInformationHover);
                                break;
                            }
                            case text: {
                                rm2.addText(LC.modify_lineAddInfo);
                                break;
                            }
                        }
                        rm2.show(player);
                        return true;
                    }
                }
            }
            final String s2 = args[2];
            switch (s2) {
                case "remove": {
                    int line = -1;
                    try {
                        line = Integer.parseInt(args[3]);
                    }
                    catch (final Exception e) {
                        return false;
                    }
                    if (list.size() > line) {
                        list.remove(line);
                    }
                    CMICommands.performCommand((CommandSender)player, cmdprefix);
                    return true;
                }
                case "moveup": {
                    int line = -1;
                    try {
                        line = Integer.parseInt(args[3]);
                    }
                    catch (final Exception e) {
                        return false;
                    }
                    move(list, line, listMoveDirection.Up);
                    CMICommands.performCommand((CommandSender)player, cmdprefix);
                    return true;
                }
                case "movedown": {
                    int line = -1;
                    try {
                        line = Integer.parseInt(args[3]);
                    }
                    catch (final Exception e) {
                        return false;
                    }
                    move(list, line, listMoveDirection.Down);
                    CMICommands.performCommand((CommandSender)player, cmdprefix);
                    return true;
                }
                case "add": {
                    if (add) {
                        if ((args.length == 4 && args[3].equalsIgnoreCase("cancel")) || (args.length == 5 && args[4].equalsIgnoreCase("cancel"))) {
                            removeChatEditor(player);
                            CMICommands.performCommand((CommandSender)player, cmdprefix);
                            return true;
                        }
                        String cmds = "";
                        for (int j = 3; j < args.length; ++j) {
                            if (!cmds.isEmpty()) {
                                cmds += " ";
                            }
                            cmds += args[j];
                        }
                        list.add(cmds);
                        CMICommands.performCommand((CommandSender)player, cmdprefix);
                    }
                    return true;
                }
                case "edit": {
                    int line = -1;
                    try {
                        line = Integer.parseInt(args[3]);
                    }
                    catch (final Exception e) {
                        return false;
                    }
                    if (args.length == 4) {
                        addChatEditor(player, cmdprefix + " edit " + line + " ");
                        final RawMessage rm3 = new RawMessage();
                        rm3.addText(LC.modify_commandEditInfo).addHover(LC.modify_commandEditInfoHover).addSuggestion(list.get(line));
                        rm3.show(player);
                        return true;
                    }
                    if ((args.length == 5 && args[4].equalsIgnoreCase("cancel")) || (args.length == 4 && args[3].equalsIgnoreCase("cancel"))) {
                        removeChatEditor(player);
                        CMICommands.performCommand((CommandSender)player, cmdprefix);
                        return true;
                    }
                    if ((args.length == 5 && args[4].equalsIgnoreCase("remove")) || (args.length == 4 && args[3].equalsIgnoreCase("remove"))) {
                        removeChatEditor(player);
                        list.remove(line);
                        CMICommands.performCommand((CommandSender)player, cmdprefix);
                        return true;
                    }
                    String cmdText = "";
                    for (int j = 4; j < args.length; ++j) {
                        if (!cmdText.isEmpty()) {
                            cmdText += " ";
                        }
                        cmdText += args[j];
                    }
                    list.set(line, cmdText);
                    CMICommands.performCommand((CommandSender)player, cmdprefix);
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        ListEditor.chatMap = new HashMap<UUID, String>();
        ListEditor.shadowCommand = new HashMap<UUID, ShadowCommand>();
    }
    
    public enum listMoveDirection
    {
        Up(-1), 
        Down(1);
        
        private int dir;
        
        private listMoveDirection(final int dir) {
            this.dir = dir;
        }
        
        public int getDir() {
            return this.dir;
        }
        
        public void setDir(final int dir) {
            this.dir = dir;
        }
    }
    
    public enum listEditorType
    {
        text, 
        commands;
    }
}
