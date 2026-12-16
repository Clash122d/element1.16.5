// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import dev.norska.niridiumcolorapi.IridiumColorAPI;
import java.util.Objects;
import dev.norska.uar.api.UARAPI;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class TimeCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms) {
        String placeholder;
        if (instance.getTaskScheduler().isRunning()) {
            placeholder = instance.getNUtils().convertSecondsToFormattedString(instance, UARAPI.getInterval(instance));
        }
        else {
            placeholder = IridiumColorAPI.process(Objects.requireNonNull(instance.getNHandler().getConfigurationHandler().getConfigFile().getString("settings.unscheduledIntervalValue")));
        }
        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_USER_VIEWINTERVAL", placeholder, instance.getNUtils().convertSecondsToFormattedString(instance, instance.getAfterRestartTask().getAfterRebootCounter()));
        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_USER_VIEWINTERVAL");
    }
}
