// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.commands.subcommands.kmadmin;

import net.diecode.killermoney.functions.LimitHandler;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.enums.KMPermission;
import net.diecode.killermoney.enums.KMCommandType;
import java.util.ArrayList;
import net.diecode.killermoney.objects.KMSubCommand;

public class LimitCommand extends KMSubCommand
{
    public LimitCommand(final String command) {
        super(new ArrayList<KMCommandType>() {
            {
                this.add(KMCommandType.KM_ADMIN);
            }
        }, command);
        this.permission = KMPermission.ADMIN;
        this.minArgs = 1;
        this.usage = LanguageManager.cGet(LanguageString.COMMANDS_KMADMIN_COMMAND_LIMIT_USAGE, new Object[0]);
        this.senderType = SenderType.ANYONE;
    }
    
    @Override
    public void run(final CommandSender cs, final String[] args) {
        final String subCommand = args[0];
        if (subCommand.equalsIgnoreCase("reset") || subCommand.equalsIgnoreCase("clear")) {
            LimitHandler.reset();
            LanguageManager.send(cs, LanguageString.COMMANDS_KMADMIN_LIMIT_RESET, new Object[0]);
        }
    }
}
