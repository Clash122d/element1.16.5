// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.Main;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.lang.Lang;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentString;
import java.util.List;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class AddTagCmd extends Command<CommandSender>
{
    public AddTagCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.admin.addTag"));
        this.requires(sender -> sender instanceof Player);
        this.argument((Argument)new ArgumentString("key", (List)List.of("[tag key]")));
        this.argument((Argument)new ArgumentString("value", (List)List.of("[tag value]")));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final String key = (String)args.getOrThrow((Object)"key");
        final String value = (String)args.getOrThrow((Object)"value");
        final ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("item_in_hand_required"));
        }
        final ItemMeta im = itemStack.getItemMeta();
        im.getPersistentDataContainer().set(NamespacedKey.fromString(key), PersistentDataType.STRING, (Object)value);
        itemStack.setItemMeta(im);
        Main.getMessage().sendMsg(sender, "&adone");
    }
}
