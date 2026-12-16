// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import java.util.concurrent.TimeUnit;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class ReloadCommand
{
    public void execute(final UltimateAutoRestart instance, final CommandSender cms) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_RELOAD))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        long nt = System.nanoTime();
        if (instance.getTaskScheduler().isRunning()) {
            instance.getTaskScheduler().stopRestart();
        }
        instance.generateFiles();
        instance.cache();
        instance.checkRestarts();
        nt = System.nanoTime() - nt;
        final int a = (int)TimeUnit.NANOSECONDS.toMillis(nt);
        instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_RELOAD", Integer.toString(a));
        instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_RELOAD");
    }
}
