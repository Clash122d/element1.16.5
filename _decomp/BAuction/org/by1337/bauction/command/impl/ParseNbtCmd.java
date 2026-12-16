// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.Main;
import org.by1337.blib.BLib;
import java.util.Base64;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.lang.Lang;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class ParseNbtCmd extends Command<CommandSender>
{
    public ParseNbtCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.parse.nbt"));
        this.requires(sender -> sender instanceof Player);
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("item_in_hand_required"));
        }
        final String nbt = new String(Base64.getDecoder().decode(BLib.getApi().getItemStackSerialize().serialize(itemStack)));
        Main.getMessage().sendMsg(sender, nbt);
        Main.getMessage().logger(nbt);
    }
}
