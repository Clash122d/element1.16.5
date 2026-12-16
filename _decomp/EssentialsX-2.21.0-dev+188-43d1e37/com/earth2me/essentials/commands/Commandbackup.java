// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.Backup;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandbackup extends EssentialsCommand
{
    public Commandbackup() {
        super("backup");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        final Backup backup = this.ess.getBackup();
        if (backup == null) {
            throw new TranslatableException("backupDisabled", new Object[0]);
        }
        final String command = this.ess.getSettings().getBackupCommand();
        if (command == null || "".equals(command) || "save-all".equalsIgnoreCase(command)) {
            throw new TranslatableException("backupDisabled", new Object[0]);
        }
        backup.run();
        sender.sendTl("backupStarted", new Object[0]);
    }
}
