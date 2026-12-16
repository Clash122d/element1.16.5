// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class StopCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_STOP))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        if (instance.getTaskScheduler().isRunning()) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_STOP_RESTART", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_STOP_RESTART");
            for (final Player oP : Bukkit.getOnlinePlayers()) {
                instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, (CommandSender)oP, "COMMAND_STOP_RESTART_GLOBAL", "");
                instance.getNHandler().getSoundFeedbackHandler().playSound(instance, (CommandSender)oP, "COMMAND_STOP_RESTART_GLOBAL");
            }
            instance.getTaskScheduler().stopRestart();
        }
        else {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_STOP_RESTART_FAIL", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_STOP_RESTART_FAIL");
        }
    }
}
