// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.action;

import org.by1337.bauction.db.kernel.FileDataBase;
import org.bukkit.entity.Player;
import org.by1337.bauction.util.player.PlayerUtil;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.network.Packet;
import org.by1337.bauction.network.impl.PacketCallEvent;
import org.by1337.bauction.placeholder.SerializableTextPlaceholder;
import org.by1337.bauction.event.Event;
import org.by1337.blib.chat.placeholder.MultiPlaceholder;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bauction.event.EventType;
import org.by1337.bauction.db.kernel.MysqlDb;
import org.bukkit.Bukkit;
import org.by1337.bauction.db.event.BuyItemCountEvent;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.by1337.bauction.lang.Lang;
import java.util.function.Supplier;
import java.util.Objects;
import org.by1337.bauction.util.common.NumberUtil;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bmenu.menu.Menu;
import org.by1337.blib.chat.placeholder.Placeholder;

public class BuyItemCountProcess extends Placeholder
{
    private final Menu menu;
    private final User buyer;
    @Nullable
    private final SellItem buyingItem;
    private final int count;
    
    public BuyItemCountProcess(final Menu menu, @Nullable final SellItem buyingItem, final int count) {
        this.menu = menu;
        this.buyer = Main.getStorage().getUserOrCreate(menu.getPlayer());
        this.buyingItem = buyingItem;
        this.count = count;
        if (buyingItem != null) {
            this.registerPlaceholders((Placeholder)buyingItem);
            this.registerPlaceholder("{price}", () -> NumberUtil.format(buyingItem.getPriceForOne() * count));
        }
        this.registerPlaceholder("{amount}", () -> count);
        final String s = "{buyer_name}";
        final User buyer = this.buyer;
        Objects.requireNonNull(buyer);
        this.registerPlaceholder(s, (Supplier)buyer::getNickName);
    }
    
    public void run() {
        if (this.buyingItem == null) {
            Main.getMessage().sendMsg((CommandSender)this.menu.getViewer(), this.replace(Lang.getMessage("something_went_wrong")));
            return;
        }
        final Player player = this.menu.getViewer();
        final double price = this.buyingItem.getPriceForOne() * this.count;
        if (Main.getEcon().getBalance((OfflinePlayer)player) < price) {
            Main.getMessage().sendMsg((CommandSender)player, Lang.getMessage("insufficient_balance"));
            this.menu.reopen();
            return;
        }
        final BuyItemCountEvent event = new BuyItemCountEvent(this.buyer, this.buyingItem, this.count);
        Main.getStorage().validateAndRemoveItem(event);
        final OfflinePlayer seller = Bukkit.getOfflinePlayer(this.buyingItem.getSellerUuid());
        if (event.isValid()) {
            Main.getEcon().withdrawPlayer((OfflinePlayer)player, price);
            Label_0221: {
                if (!this.buyingItem.getServer().equals(Main.getServerId())) {
                    final FileDataBase storage = Main.getStorage();
                    if (storage instanceof final MysqlDb mysqlDb) {
                        mysqlDb.getMoneyGiver().give(price, this.buyingItem.getSellerUuid(), this.buyingItem.getServer());
                        break Label_0221;
                    }
                }
                Main.getEcon().depositPlayer(seller, price);
            }
            if (seller.isOnline()) {
                final Event event2 = new Event(seller.getPlayer(), EventType.BUY_ITEM_COUNT_SELLER, (Placeholderable)new MultiPlaceholder(new Placeholderable[] { (Placeholderable)this, (Placeholderable)this.buyer, (Placeholderable)this.buyingItem }));
                Main.getEventManager().onEvent(event2);
            }
            else {
                final FileDataBase storage2 = Main.getStorage();
                if (storage2 instanceof final MysqlDb mysqlDb) {
                    final SerializableTextPlaceholder v = SerializableTextPlaceholder.of((Placeholderable)this.buyingItem, (Placeholderable)this.buyer, (Placeholderable)this);
                    v.registerPlaceholder("{amount}", () -> this.count);
                    v.registerPlaceholder("{price}", () -> NumberUtil.format(this.buyingItem.getPriceForOne() * this.count));
                    mysqlDb.getPacketConnection().saveSend(new PacketCallEvent(this.buyingItem.getSellerUuid(), EventType.BUY_ITEM_COUNT_SELLER, v));
                }
            }
            final ItemStack itemStack = this.buyingItem.getItemStack();
            itemStack.setAmount(this.count);
            PlayerUtil.giveItems(player, itemStack);
            final Event event2 = new Event(player, EventType.BUY_ITEM_COUNT, (Placeholderable)new MultiPlaceholder(new Placeholderable[] { (Placeholderable)this, (Placeholderable)this.buyer, (Placeholderable)this.buyingItem }));
            Main.getEventManager().onEvent(event2);
        }
        else {
            Main.getMessage().sendMsg((CommandSender)player, String.valueOf(event.getReason()));
        }
    }
}
