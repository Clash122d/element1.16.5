// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import java.util.Iterator;
import org.bukkit.entity.Player;
import dev.norska.uar.api.UARAPI;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.norska.uar.api.UARDelayEvent;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class DelayCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms, final String[] args) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_DELAY))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        if (args.length == 1) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DELAY_RESTART_INVALID", "None");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DELAY_RESTART_INVALID");
            return;
        }
        if (args.length == 2) {
            if (instance.getNUtils().getSecondsFromString(args[1]) > 0) {
                int delayedInterval = instance.getNUtils().getSecondsFromString(args[1]);
                if (++delayedInterval > 0) {
                    final UARDelayEvent event1 = new UARDelayEvent(delayedInterval);
                    Bukkit.getPluginManager().callEvent((Event)event1);
                    if (event1.isCancelled()) {
                        return;
                    }
                    delayedInterval = event1.getDelayedBySeconds();
                    delayedInterval += UARAPI.getInterval(instance);
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DELAY_RESTART", instance.getNUtils().convertSecondsToFormattedString(instance, delayedInterval - 1));
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DELAY_RESTART");
                    for (final Player oP : Bukkit.getOnlinePlayers()) {
                        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, (CommandSender)oP, "COMMAND_DELAY_RESTART_GLOBAL", instance.getNUtils().convertSecondsToFormattedString(instance, delayedInterval - 1));
                        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, (CommandSender)oP, "COMMAND_DELAY_RESTART_GLOBAL");
                    }
                    if (instance.getTaskScheduler().isRunning()) {
                        UARAPI.setInterval(instance, delayedInterval);
                    }
                    else {
                        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DELAY_RESTART_NOT_POSSIBLE", "");
                        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DELAY_RESTART_NOT_POSSIBLE");
                    }
                }
                else {
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DELAY_RESTART_INVALID", args[1]);
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DELAY_RESTART_INVALID");
                }
            }
            else {
                instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DELAY_RESTART_INVALID", args[1]);
                instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DELAY_RESTART_INVALID");
            }
            return;
        }
        instance.getNHandler().getMessageFeedbackHandler().sendMenu(instance, cms);
    }
}
