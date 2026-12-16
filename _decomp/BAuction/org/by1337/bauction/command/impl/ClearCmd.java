// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.by1337.bauction.db.kernel.MysqlDb;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.Main;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class ClearCmd extends Command<CommandSender>
{
    public ClearCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.admin.debug.clear"));
        this.requires(s -> !(Main.getStorage() instanceof MysqlDb));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        Main.getStorage().clear();
        Main.getMessage().sendMsg(sender, Lang.getMessage("auc-cleared"));
    }
}
