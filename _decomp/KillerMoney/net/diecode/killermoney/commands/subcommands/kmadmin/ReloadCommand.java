// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.commands.subcommands.kmadmin;

import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.managers.ConfigManager;
import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.enums.KMPermission;
import net.diecode.killermoney.enums.KMCommandType;
import java.util.ArrayList;
import net.diecode.killermoney.objects.KMSubCommand;

public class ReloadCommand extends KMSubCommand
{
    public ReloadCommand(final String command) {
        super(new ArrayList<KMCommandType>() {
            {
                this.add(KMCommandType.KM_ADMIN);
            }
        }, command);
        this.permission = KMPermission.ADMIN;
        this.minArgs = 0;
        this.senderType = SenderType.ANYONE;
    }
    
    @Override
    public void run(final CommandSender cs, final String[] args) {
        ConfigManager.reloadConfigs();
        LanguageManager.send(cs, LanguageString.GENERAL_CONFIGS_ARE_RELOADED, new Object[0]);
    }
}
