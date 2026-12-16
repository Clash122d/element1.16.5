// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.commands.defaultsubs;

import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;

public class DontBugMeSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "dontbugme";
    }
    
    @Override
    public String description() {
        return "Toggle checking for updates.";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        final ViaVersionConfig config = Via.getConfig();
        final boolean newValue = !config.isCheckForUpdates();
        config.setCheckForUpdates(newValue);
        config.save();
        this.sendMessage(sender, "&6We will %snotify you about updates.", newValue ? "&a" : "&cnot ");
        return true;
    }
}
