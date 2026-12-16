// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.Main;
import org.by1337.bauction.util.time.TimeCounter;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.lang.Lang;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.ArgumentStrings;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentInteger;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class RunCmd extends Command<CommandSender>
{
    public RunCmd(final String command) {
        super(command);
        this.requires(s -> s instanceof Player);
        this.requires((Requires)new RequiresPermission("bauc.admin.debug.run"));
        this.argument((Argument)new ArgumentInteger("count"));
        this.argument((Argument)new ArgumentStrings("command"));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("item_in_hand_required"));
        }
        final int count = (int)args.getOrThrow((Object)"count");
        final String cmd = (String)args.getOrThrow((Object)"command");
        final TimeCounter timeCounter = new TimeCounter();
        for (int i = 0; i < count; ++i) {
            player.performCommand(cmd);
            player.getInventory().setItemInMainHand(itemStack);
        }
        Main.getMessage().sendMsg(sender, "&fThe '%s' command was executed %s times for %s ms.", new Object[] { cmd, count, timeCounter.getTime() });
    }
}
