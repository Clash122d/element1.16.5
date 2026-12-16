// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import java.util.Iterator;
import org.by1337.bauction.db.kernel.User;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.event.Event;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.chat.placeholder.BiPlaceholder;
import org.by1337.bauction.event.EventType;
import org.by1337.bauction.db.event.SellItemEvent;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.blib.command.CommandException;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.bauction.command.argument.ArgumentFullOrCount;
import org.by1337.blib.command.argument.Argument;
import org.by1337.bauction.command.argument.ArgumentIntegerAllowedMath;
import org.by1337.bauction.Main;
import java.util.List;
import org.by1337.bauction.lang.Lang;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class SellCmd extends Command<CommandSender>
{
    public SellCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.sell"));
        this.requires(sender -> sender instanceof Player);
        this.argument((Argument)new ArgumentIntegerAllowedMath("price", List.of(Lang.getMessage("price_tag")), Main.getCfg().getConfig().getAsInteger("offer-min-price", Integer.valueOf(1)), Main.getCfg().getConfig().getAsInteger("offer-max-price", Integer.valueOf(Integer.MAX_VALUE))));
        this.argument((Argument)new ArgumentFullOrCount("arg"));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final int price = (int)args.getOrThrow((Object)"price", Lang.getMessage("price_not_specified"));
        final String saleByThePieceS = String.valueOf(args.getOrDefault((Object)"arg", (Object)"full:false"));
        boolean saleByThePiece = !saleByThePieceS.equals("full");
        int amount = -1;
        if (!saleByThePieceS.startsWith("f")) {
            try {
                amount = Integer.parseInt(saleByThePieceS);
            }
            catch (final NumberFormatException e) {
                Main.getMessage().sendMsg(sender, Lang.getMessage("count-req"));
                return;
            }
        }
        final ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("cannot_trade_air"));
        }
        int cashback = 0;
        if (amount != -1 && itemStack.getAmount() > amount) {
            cashback = itemStack.getAmount() - amount;
            itemStack.setAmount(amount);
        }
        if (saleByThePiece) {
            saleByThePiece = Main.getCfg().isAllowBuyCount();
        }
        final User user = Main.getStorage().getUserOrCreate(player);
        final SellItem sellItem = new SellItem(player, itemStack, price, Main.getCfg().getDefaultSellTime() + user.getExternalSellTime(), saleByThePiece);
        for (final String tag : sellItem.getTags()) {
            if (Main.getBlackList().contains(tag)) {
                Main.getMessage().sendMsg((CommandSender)player, sellItem.replace(Lang.getMessage("item-in-black-list")));
                return;
            }
        }
        final SellItemEvent event = new SellItemEvent(user, sellItem);
        Main.getStorage().validateAndAddItem(event);
        if (event.isValid()) {
            player.getInventory().getItemInMainHand().setAmount(cashback);
            final Event event2 = new Event(player, EventType.SELL_ITEM, (Placeholderable)new BiPlaceholder((Placeholderable)sellItem, (Placeholderable)user));
            Main.getEventManager().onEvent(event2);
        }
        else {
            Main.getMessage().sendMsg((CommandSender)player, String.valueOf(event.getReason()));
        }
    }
}
