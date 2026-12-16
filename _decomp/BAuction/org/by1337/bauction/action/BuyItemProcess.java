// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.action;

import org.by1337.bauction.db.kernel.FileDataBase;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.placeholder.BiPlaceholder;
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
import org.by1337.bauction.db.event.BuyItemEvent;
import org.bukkit.command.CommandSender;
import org.by1337.bauction.lang.Lang;
import org.bukkit.OfflinePlayer;
import org.by1337.bauction.Main;
import java.util.function.Supplier;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bmenu.menu.Menu;
import org.by1337.blib.chat.placeholder.Placeholder;

public class BuyItemProcess extends Placeholder
{
    private final Menu menu;
    private final User buyer;
    @Nullable
    private final SellItem buyingItem;
    
    public BuyItemProcess(final Menu menu, final User buyer, @Nullable final SellItem buyingItem) {
        this.menu = menu;
        this.buyer = buyer;
        this.buyingItem = buyingItem;
        if (buyingItem != null) {
            final String s = "{buyer_name}";
            Objects.requireNonNull(buyer);
            this.registerPlaceholder(s, (Supplier)buyer::getNickName);
            this.registerPlaceholders((Placeholder)buyingItem);
        }
    }
    
    public BuyItemProcess(final Menu menu) {
        this.menu = menu;
        this.buyer = Main.getStorage().getUserOrCreate(menu.getPlayer());
        if (menu.getLastClickedItem() != null && menu.getLastClickedItem().getData() instanceof SellItem) {
            this.buyingItem = (SellItem)menu.getLastClickedItem().getData();
        }
        else {
            Main.getMessage().error("isn't sell item! Last clicked item='%s'", new Object[] { menu.getLastClickedItem() });
            this.buyingItem = null;
        }
        final String s = "{buyer_name}";
        final User buyer = this.buyer;
        Objects.requireNonNull(buyer);
        this.registerPlaceholder(s, (Supplier)buyer::getNickName);
        if (this.buyingItem != null) {
            this.registerPlaceholders((Placeholder)this.buyingItem);
        }
    }
    
    public void run() {
        if (this.buyingItem != null) {
            final Player player = this.menu.getPlayer();
            if (Main.getEcon().getBalance((OfflinePlayer)player) < this.buyingItem.getPrice()) {
                Main.getMessage().sendMsg((CommandSender)player, Lang.getMessage("insufficient_balance"));
                return;
            }
            final BuyItemEvent event = new BuyItemEvent(this.buyer, this.buyingItem);
            Main.getStorage().validateAndRemoveItem(event);
            final OfflinePlayer seller = Bukkit.getOfflinePlayer(this.buyingItem.getSellerUuid());
            if (event.isValid()) {
                Main.getEcon().withdrawPlayer((OfflinePlayer)player, this.buyingItem.getPrice());
                Label_0192: {
                    if (!this.buyingItem.getServer().equals(Main.getServerId())) {
                        final FileDataBase storage = Main.getStorage();
                        if (storage instanceof final MysqlDb mysqlDb) {
                            mysqlDb.getMoneyGiver().give(this.buyingItem.getPrice(), this.buyingItem.getSellerUuid(), this.buyingItem.getServer());
                            break Label_0192;
                        }
                    }
                    Main.getEcon().depositPlayer(seller, this.buyingItem.getPrice());
                }
                if (seller.isOnline()) {
                    final Event event2 = new Event(seller.getPlayer(), EventType.BUY_ITEM_TO_SELLER, (Placeholderable)new MultiPlaceholder(new Placeholderable[] { (Placeholderable)this.buyingItem, (Placeholderable)this.buyer, (Placeholderable)this }));
                    Main.getEventManager().onEvent(event2);
                }
                else {
                    final FileDataBase storage2 = Main.getStorage();
                    if (storage2 instanceof final MysqlDb mysqlDb) {
                        mysqlDb.getPacketConnection().saveSend(new PacketCallEvent(this.buyingItem.getSellerUuid(), EventType.BUY_ITEM_TO_SELLER, SerializableTextPlaceholder.of((Placeholderable)this.buyingItem, (Placeholderable)this.buyer, (Placeholderable)this)));
                    }
                }
                PlayerUtil.giveItems(player, this.buyingItem.getItemStack());
                final Event event3 = new Event(player, EventType.BUY_ITEM, (Placeholderable)new BiPlaceholder((Placeholderable)this.buyingItem, (Placeholderable)this.buyer));
                Main.getEventManager().onEvent(event3);
            }
            else {
                Main.getMessage().sendMsg((CommandSender)player, String.valueOf(event.getReason()));
            }
        }
        else {
            Main.getMessage().sendMsg((CommandSender)this.menu.getViewer(), this.replace(Lang.getMessage("something_went_wrong")));
        }
        this.menu.refresh();
    }
    
    public String toString() {
        return "BuyItemProcess{menu=" + String.valueOf(this.menu) + ", buyer=" + String.valueOf(this.buyer) + ", buyingItem=" + String.valueOf(this.buyingItem);
    }
}
