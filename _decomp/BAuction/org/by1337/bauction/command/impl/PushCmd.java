// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.by1337.bauction.db.kernel.User;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.db.event.SellItemEvent;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.util.common.NumberUtil;
import org.by1337.bauction.Main;
import java.util.Random;
import org.by1337.bauction.util.time.TimeCounter;
import org.by1337.blib.command.CommandException;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.ArgumentString;
import org.by1337.blib.command.argument.ArgumentInteger;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentIntegerAllowedMath;
import java.util.List;
import org.by1337.bauction.lang.Lang;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class PushCmd extends Command<CommandSender>
{
    public PushCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.admin.debug.push"));
        this.argument((Argument)new ArgumentIntegerAllowedMath("price", (List)List.of(Lang.getMessage("price_tag"))));
        this.argument((Argument)new ArgumentInteger("amount", (List)List.of(Lang.getMessage("quantity_tag"))));
        this.argument((Argument)new ArgumentString("time", (List)List.of(Lang.getMessage("sale_time_tag"))));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final int amount = (int)args.getOrDefault((Object)"amount", (Object)1);
        final int price = (int)args.getOrThrow((Object)"price", Lang.getMessage("price_not_specified"));
        if (!(sender instanceof Player)) {
            throw new CommandException(Lang.getMessage("must_be_player"));
        }
        final Player player = (Player)sender;
        final ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("cannot_trade_air"));
        }
        final TimeCounter timeCounter = new TimeCounter();
        final Random random = new Random();
        final User user = Main.getStorage().getUserOrCreate(player);
        final long time = NumberUtil.getTime((String)args.getOrDefault((Object)"time", (Object)"2d"));
        for (int i = 0; i < amount; ++i) {
            final SellItem sellItem = new SellItem(player, itemStack, price + random.nextInt(price / 2), time);
            final SellItemEvent event = new SellItemEvent(user, sellItem);
            Main.getStorage().validateAndAddItem(event);
            if (!event.isValid()) {
                Main.getMessage().sendMsg((CommandSender)player, String.valueOf(event.getReason()));
                break;
            }
        }
        Main.getMessage().sendMsg((CommandSender)player, Lang.getMessage("successful_listing"), new Object[] { amount, timeCounter.getTime() });
    }
}
