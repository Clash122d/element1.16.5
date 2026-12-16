// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands.admin;

import dev.norska.license.License;
import org.bukkit.Bukkit;
import java.time.temporal.TemporalAccessor;
import java.time.LocalDate;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;
import java.time.format.DateTimeFormatter;

public class DebugInfoCommand
{
    private final DateTimeFormatter dtf;
    
    public DebugInfoCommand() {
        this.dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    public void execute(final UltimateAutoRestart instance, final CommandSender cms) {
        if (!cms.hasPermission((String)instance.getPermHandler().getPermMap().get(UARPerm.ADMIN_DEBUGINFO))) {
            instance.getNHandler().getMessageFeedbackHandler().sendMessage(instance, cms, "COMMAND_NOPERMISSION", "");
            instance.getNHandler().getSoundFeedbackHandler().playSound(instance, cms, "COMMAND_NOPERMISSION");
            return;
        }
        cms.sendMessage(IridiumColorAPI.process(""));
        cms.sendMessage(IridiumColorAPI.process(String.valueOf(instance.prefix) + " &7&oDebug output:"));
        cms.sendMessage(IridiumColorAPI.process(""));
        cms.sendMessage(IridiumColorAPI.process(" &fDate: &e" + this.dtf.format(LocalDate.now())));
        cms.sendMessage(IridiumColorAPI.process(" &fSoftware: &e" + Bukkit.getVersion()));
        cms.sendMessage(IridiumColorAPI.process(" &fBuild: &e" + instance.getDescription().getVersion()));
        cms.sendMessage(IridiumColorAPI.process(" &fLicense: &e" + License.userID));
        if (License.polymart.equalsIgnoreCase("%%__POLYMART__%%")) {
            cms.sendMessage(IridiumColorAPI.process(" &fPolymart: &cNo"));
        }
        else {
            cms.sendMessage(IridiumColorAPI.process(" &fPolymart: &aYes"));
        }
        cms.sendMessage(IridiumColorAPI.process(""));
    }
}
