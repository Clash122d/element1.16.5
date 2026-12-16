// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class VersionCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_VERSION))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        instance.getNHandler().getUpdateHandler().sendUpdateMessage(instance, cms, false);
    }
}
