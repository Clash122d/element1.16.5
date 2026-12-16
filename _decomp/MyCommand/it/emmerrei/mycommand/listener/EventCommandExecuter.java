// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import java.util.Iterator;
import it.emmerrei.mycommand.execute.types.RawText;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.PlayerOptionsFeatures;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class EventCommandExecuter
{
    static Logger log;
    public static List<String> RunByBlock;
    public static List<String> RunByItemFrame;
    public static List<String> RunByHologram;
    public static List<String> iSThePlayerIsRunningTheCommandFromTheEVENT;
    public static List<String> iSThePlayerIsRunningTheCommandFromTheNPC;
    
    static {
        EventCommandExecuter.log = Logger.getLogger("Minecraft");
        EventCommandExecuter.RunByBlock = new ArrayList<String>();
        EventCommandExecuter.RunByItemFrame = new ArrayList<String>();
        EventCommandExecuter.RunByHologram = new ArrayList<String>();
        EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT = new ArrayList<String>();
        EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC = new ArrayList<String>();
    }
    
    public static void Execute(final Player player, final List<String> commands, final ExecuteByType Type, final RunningFromEvent rfe) {
        if (player == null) {
            EventCommandExecuter.log.info("[MyCmd] EventCommandExecuter, the player instance can't be null");
            return;
        }
        boolean havedelay = false;
        Long delaytimer = 20L;
        boolean script_skip = false;
        boolean if_returned_true = false;
        int cicles = 0;
        for (String s : commands) {
            havedelay = false;
            s = ReplaceVariables.Replace(player, s, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            if (s.startsWith("$Script$")) {
                if (s.startsWith("$Script$%if%") || s.startsWith("$Script$%elseif%")) {
                    if (ScriptSystem.CheckScript(s, player, "", 0)) {
                        script_skip = false;
                        if_returned_true = true;
                        continue;
                    }
                    script_skip = true;
                    if_returned_true = false;
                    continue;
                }
                else {
                    if (s.startsWith("$Script$%else%")) {
                        script_skip = if_returned_true;
                        continue;
                    }
                    if (s.startsWith("$Script$%continue%")) {
                        script_skip = false;
                        continue;
                    }
                }
            }
            if (script_skip) {
                continue;
            }
            if (s.contains("$delay$")) {
                havedelay = true;
                s = s.replace("$delay$", "");
                if (s.startsWith("<") && s.contains(">")) {
                    try {
                        String delay = s.split("<")[1];
                        delay = delay.split(">")[0];
                        delay = delay.replace(">", "");
                        delaytimer = Long.valueOf(delay);
                        s = s.replace("<" + delay + ">", "");
                    }
                    catch (final Exception e) {
                        EventCommandExecuter.log.info("[MyCmd] An error occurred trying to get the long value after $delay$ in the event " + rfe.name() + " Err. (" + e + ")" + " Line: " + s);
                    }
                }
            }
            if (havedelay) {
                final Player fplayer = player;
                final List<String> fcommands = new ArrayList<String>();
                final ExecuteByType fType = Type;
                final RunningFromEvent frfe = rfe;
                int count = 0;
                for (final String cmd : commands) {
                    if (count > cicles) {
                        fcommands.add(cmd);
                    }
                    ++count;
                }
                final List<String> RemovedCommand_List = new ArrayList<String>();
                if (!s.equalsIgnoreCase("")) {
                    RemovedCommand_List.add(s);
                }
                Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        try {
                            if (!RemovedCommand_List.isEmpty()) {
                                EventCommandExecuter.Execute(fplayer, RemovedCommand_List, fType, frfe);
                            }
                        }
                        catch (final Exception ex) {}
                        try {
                            if (!fcommands.isEmpty()) {
                                EventCommandExecuter.Execute(fplayer, fcommands, fType, frfe);
                            }
                        }
                        catch (final Exception ex2) {}
                    }
                }, (long)delaytimer);
                return;
            }
            if (s.startsWith("%PlayerOptions%")) {
                final String Value = s.replace("%PlayerOptions%", "");
                PlayerOptionsFeatures.Edit(player, Value);
            }
            else if (s.startsWith("$text$")) {
                s = s.replace("$text$", "");
                player.sendMessage(s);
            }
            else if (s.startsWith("$broadcasttext$")) {
                s = s.replace("$broadcasttext$", "");
                Bukkit.getServer().broadcastMessage(s);
            }
            else if (s.startsWith("$rawtext$")) {
                final String raw_text = s.replace("$rawtext$", "");
                RawText.sendRaw(player, raw_text, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, true, true);
            }
            else if (s.startsWith("$rawbroadcasttext$")) {
                final String b_raw_text = s.replace("$rawbroadcasttext$", "");
                for (final Player b_player : Bukkit.getOnlinePlayers()) {
                    RawText.sendRaw(b_player, b_raw_text, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, true, true);
                }
            }
            else if (s.startsWith("$log$")) {
                final String log_message = s.replace("$log$", "");
                EventCommandExecuter.log.info(log_message);
            }
            else if (Type.equals(ExecuteByType.PLAYER)) {
                addCommandExecution(player, rfe);
                if (s.startsWith("$RUN_CONSOLE$")) {
                    s = s.replace("$RUN_CONSOLE$", "");
                    if (s.startsWith("/")) {
                        s = s.replaceFirst("/", "");
                    }
                    Main.instance.RunCommandsAsConsoleSender(s);
                }
                else if (s.startsWith("$PERFORM_COMMAND$")) {
                    s = s.replace("$PERFORM_COMMAND$", "");
                    if (s.startsWith("/")) {
                        s = s.replaceFirst("/", "");
                    }
                    player.performCommand(s);
                }
                else {
                    player.chat(s);
                }
                removeCommandExecution(player, rfe);
            }
            else if (Type.equals(ExecuteByType.CONSOLE)) {
                if (s.startsWith("/")) {
                    s = s.replaceFirst("/", "");
                }
                Main.instance.RunCommandsAsConsoleSender(s);
            }
            ++cicles;
        }
    }
    
    public static void addCommandExecution(final Player player, final RunningFromEvent rfe) {
        if (rfe.equals(RunningFromEvent.BLOCKSET)) {
            if (!EventCommandExecuter.RunByBlock.contains(player.getName())) {
                EventCommandExecuter.RunByBlock.add(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.ITEMFRAMES)) {
            if (!EventCommandExecuter.RunByItemFrame.contains(player.getName())) {
                EventCommandExecuter.RunByItemFrame.add(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.EXTRA_EVENTS)) {
            if (!EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT.contains(player.getName())) {
                EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT.add(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.NPC)) {
            if (!EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC.contains(player.getName())) {
                EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC.add(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.HOLOGRAMS) && !EventCommandExecuter.RunByHologram.contains(player.getName())) {
            EventCommandExecuter.RunByHologram.add(player.getName());
        }
    }
    
    public static void removeCommandExecution(final Player player, final RunningFromEvent rfe) {
        if (rfe.equals(RunningFromEvent.BLOCKSET)) {
            if (EventCommandExecuter.RunByBlock.contains(player.getName())) {
                EventCommandExecuter.RunByBlock.remove(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.ITEMFRAMES)) {
            if (EventCommandExecuter.RunByItemFrame.contains(player.getName())) {
                EventCommandExecuter.RunByItemFrame.remove(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.EXTRA_EVENTS)) {
            if (EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT.contains(player.getName())) {
                EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT.remove(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.NPC)) {
            if (EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC.contains(player.getName())) {
                EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC.remove(player.getName());
            }
        }
        else if (rfe.equals(RunningFromEvent.HOLOGRAMS) && EventCommandExecuter.RunByHologram.contains(player.getName())) {
            EventCommandExecuter.RunByHologram.remove(player.getName());
        }
    }
    
    public enum RunningFromEvent
    {
        OTHER("OTHER", 0), 
        BLOCKSET("BLOCKSET", 1), 
        ITEMFRAMES("ITEMFRAMES", 2), 
        NPC("NPC", 3), 
        EXTRA_EVENTS("EXTRA_EVENTS", 4), 
        HOLOGRAMS("HOLOGRAMS", 5);
        
        private RunningFromEvent(final String name, final int ordinal) {
        }
    }
}
