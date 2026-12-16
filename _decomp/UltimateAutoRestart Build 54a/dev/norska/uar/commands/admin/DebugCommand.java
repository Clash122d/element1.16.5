// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import dev.norska.uar.utils.WebhookSender;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class DebugCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms, final String[] args) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_DEBUG))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        if (args.length == 1) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DEBUG_INVALID", "None");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DEBUG_INVALID");
            return;
        }
        if (args.length != 2) {
            instance.getNHandler().getMessageFeedbackHandler().sendMenu(instance, cms);
            return;
        }
        final String featureToDebug = args[1];
        if (featureToDebug.equalsIgnoreCase("webhook") || featureToDebug.equalsIgnoreCase("webhooks")) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DEBUG_SUCCESS", "WEBHOOK");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DEBUG_SUCCESS");
            if (instance.getNHandler().getCacheHandler().getWebhookEnabled() && instance.getNHandler().getCacheHandler().getWebhook_SERVER_BACK_UP_enabled()) {
                WebhookSender.sendWebhook(instance, "SERVER_BACK_UP");
            }
            if (instance.getNHandler().getCacheHandler().getWebhookEnabled() && instance.getNHandler().getCacheHandler().getWebhook_SERVER_RESTART_enabled()) {
                WebhookSender.sendWebhook(instance, "SERVER_RESTARTING");
            }
            return;
        }
        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_DEBUG_INVALID", featureToDebug);
        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_DEBUG_INVALID");
    }
}
