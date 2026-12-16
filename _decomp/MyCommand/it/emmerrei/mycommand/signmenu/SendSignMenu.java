// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.signmenu;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.util.List;
import java.util.ArrayList;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.entity.Player;

public class SendSignMenu
{
    public static void send(final Player target, final MyCommand command, final String PlayerTypedCommand, final int lunghezza) {
        if (!Main.USE_PROTOCOL_LIB) {
            target.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cProtocolLib is required to use this command type.");
            return;
        }
        final List<String> layout = new ArrayList<String>();
        List<String> commands = new ArrayList<String>();
        if (command.getExtraFieldsStringList().containsKey("sign_layout")) {
            for (final String s : command.getExtraFieldsStringList().get("sign_layout")) {
                layout.add(ReplaceVariables.Replace(target, s, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true));
            }
        }
        else {
            layout.add("&a&lMyCommand");
            layout.add("&4&lSign");
            layout.add("&4");
            layout.add("&3");
        }
        if (command.getExtraFieldsStringList().containsKey("sign_commands")) {
            commands = command.getExtraFieldsStringList().get("sign_commands");
        }
        else {
            commands.add("$text$There is not command set-up to run.");
        }
        final List<String> fcommands = commands;
        Main.instance.signMenuFactory.newMenu(layout).reopenIfFail(true).response((player, lines) -> {
            list.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final String torun = iterator2.next();
                final String torun2 = torun.replace("$line1", lines[0]);
                final String torun3 = torun2.replace("$line2", lines[1]);
                final String torun4 = torun3.replace("$line3", lines[2]);
                final String torun5 = torun4.replace("$line4", lines[3]);
                if (torun5.startsWith("$text$")) {
                    final String torun6 = torun5.replace("$text$", "");
                    final String torun7 = ReplaceVariables.Replace(player, torun6, s2, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, n, true);
                    player.sendMessage(torun7);
                }
                else {
                    final String ftorun = ReplaceVariables.Replace(player, torun5, s2, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, n, true);
                    Main.instance.getServer().getScheduler().runTask((Plugin)Main.instance, (Runnable)new Runnable() {
                        private final /* synthetic */ Player val$player;
                        private final /* synthetic */ String val$ftorun;
                        
                        @Override
                        public void run() {
                            try {
                                if (!CheckExecutionMode.isRunningAnCommand.contains(this.val$player.getName())) {
                                    CheckExecutionMode.isRunningAnCommand.add(this.val$player.getName());
                                }
                                this.val$player.chat(this.val$ftorun);
                                if (CheckExecutionMode.isRunningAnCommand.contains(this.val$player.getName())) {
                                    CheckExecutionMode.isRunningAnCommand.remove(this.val$player.getName());
                                }
                            }
                            catch (final Exception ex) {}
                        }
                    });
                }
            }
            return true;
        }).open(target);
    }
}
