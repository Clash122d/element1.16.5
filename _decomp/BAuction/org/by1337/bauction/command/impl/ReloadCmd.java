// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.Main;
import org.by1337.bauction.util.time.TimeCounter;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class ReloadCmd extends Command<CommandSender>
{
    public ReloadCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.reload"));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) {
        final TimeCounter timeCounter = new TimeCounter();
        final Main plugin = (Main)Main.getInstance();
        plugin.fullReload();
        Main.getMessage().sendMsg(sender, Lang.getMessage("plugin_reload"), new Object[] { timeCounter.getTime() });
    }
}
