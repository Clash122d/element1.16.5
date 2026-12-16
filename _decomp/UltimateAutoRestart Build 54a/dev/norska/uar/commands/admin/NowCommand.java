// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import java.util.Iterator;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import dev.norska.uar.api.UARAPI;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.norska.uar.api.UARForceEvent;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class NowCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms, final String[] args) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_NOW))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        if (args.length == 1) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_INVALID", "None");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_INVALID");
            return;
        }
        if (args.length == 2) {
            if (instance.getNUtils().getSecondsFromString(args[1]) > 0) {
                int forcedInterval = instance.getNUtils().getSecondsFromString(args[1]);
                if (++forcedInterval > 0) {
                    final UARForceEvent event1 = new UARForceEvent(forcedInterval);
                    Bukkit.getPluginManager().callEvent((Event)event1);
                    if (event1.isCancelled()) {
                        return;
                    }
                    forcedInterval = event1.getSeconds();
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART", instance.getNUtils().convertSecondsToFormattedString(instance, forcedInterval - 1));
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART");
                    for (final Player oP : Bukkit.getOnlinePlayers()) {
                        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, (CommandSender)oP, "COMMAND_FORCE_RESTART_GLOBAL", instance.getNUtils().convertSecondsToFormattedString(instance, forcedInterval - 1), cms.getName());
                        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, (CommandSender)oP, "COMMAND_FORCE_RESTART_GLOBAL");
                    }
                    if (instance.getTaskScheduler().isRunning()) {
                        UARAPI.setInterval(instance, forcedInterval);
                    }
                    else {
                        UARAPI.setInterval(instance, forcedInterval);
                        instance.getTaskScheduler().scheduleRestart();
                    }
                }
                else {
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_INVALID", args[1]);
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_INVALID");
                }
            }
            else {
                instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_INVALID", args[1]);
                instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_INVALID");
            }
            return;
        }
        if (args.length >= 3) {
            if (instance.getNUtils().getSecondsFromString(args[1]) > 0) {
                int forcedInterval = instance.getNUtils().getSecondsFromString(args[1]);
                ++forcedInterval;
                args[1] = (args[0] = "");
                StringBuilder reason = new StringBuilder();
                for (final String reasonPart : args) {
                    if (!reasonPart.isEmpty()) {
                        reason.append(" ").append(reasonPart);
                    }
                }
                reason = new StringBuilder(reason.toString().trim());
                reason = new StringBuilder(IridiumColorAPI.process(reason.toString()));
                if (forcedInterval > 0) {
                    final UARForceEvent event2 = new UARForceEvent(forcedInterval);
                    Bukkit.getPluginManager().callEvent((Event)event2);
                    if (event2.isCancelled()) {
                        return;
                    }
                    forcedInterval = event2.getSeconds();
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_WITH_REASON", instance.getNUtils().convertSecondsToFormattedString(instance, forcedInterval - 1), reason.toString());
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_WITH_REASON");
                    for (final Player oP2 : Bukkit.getOnlinePlayers()) {
                        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, (CommandSender)oP2, "COMMAND_FORCE_RESTART_GLOBAL_WITH_REASON", instance.getNUtils().convertSecondsToFormattedString(instance, forcedInterval - 1), cms.getName(), reason.toString());
                        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, (CommandSender)oP2, "COMMAND_FORCE_RESTART_GLOBAL_WITH_REASON");
                    }
                    if (instance.getTaskScheduler().isRunning()) {
                        UARAPI.setInterval(instance, forcedInterval);
                    }
                    else {
                        UARAPI.setInterval(instance, forcedInterval);
                        instance.getTaskScheduler().scheduleRestart();
                    }
                }
                else {
                    instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_INVALID", args[1]);
                    instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_INVALID");
                }
            }
            else {
                instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_FORCE_RESTART_INVALID", args[1]);
                instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_FORCE_RESTART_INVALID");
            }
            return;
        }
        instance.getNHandler().getMessageFeedbackHandler().sendMenu(instance, cms);
    }
}
