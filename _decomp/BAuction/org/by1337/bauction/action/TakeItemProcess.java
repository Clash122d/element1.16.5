// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.action;

import org.bukkit.entity.Player;
import org.by1337.bauction.lang.Lang;
import org.bukkit.command.CommandSender;
import org.by1337.bauction.event.Event;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.chat.placeholder.BiPlaceholder;
import org.by1337.bauction.event.EventType;
import org.by1337.bauction.util.player.PlayerUtil;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.db.event.TakeItemEvent;
import org.by1337.bauction.Main;
import java.util.function.Supplier;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.Menu;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.blib.chat.placeholder.Placeholder;

public class TakeItemProcess extends Placeholder
{
    private final SellItem takingItem;
    private final User taker;
    private final Menu menu;
    
    public TakeItemProcess(final Menu menu, final User taker, @Nullable final SellItem takingItem) {
        this.menu = menu;
        this.taker = taker;
        this.takingItem = takingItem;
        if (takingItem != null) {
            final String s = "{buyer_name}";
            Objects.requireNonNull(taker);
            this.registerPlaceholder(s, (Supplier)taker::getNickName);
            this.registerPlaceholders((Placeholder)takingItem);
        }
    }
    
    public TakeItemProcess(final Menu menu) {
        this.menu = menu;
        this.taker = Main.getStorage().getUserOrCreate(menu.getPlayer());
        if (menu.getLastClickedItem() != null && menu.getLastClickedItem().getData() instanceof SellItem) {
            this.takingItem = (SellItem)menu.getLastClickedItem().getData();
        }
        else {
            Main.getMessage().error("isn't sell item! Last clicked item='%s'", new Object[] { menu.getLastClickedItem() });
            this.takingItem = null;
        }
        final String s = "{taker_name}";
        final User taker = this.taker;
        Objects.requireNonNull(taker);
        this.registerPlaceholder(s, (Supplier)taker::getNickName);
        if (this.takingItem != null) {
            this.registerPlaceholders((Placeholder)this.takingItem);
        }
    }
    
    public void run() {
        if (this.takingItem != null) {
            final Player player = this.menu.getViewer();
            final TakeItemEvent event = new TakeItemEvent(this.taker, this.takingItem);
            Main.getStorage().validateAndRemoveItem(event);
            if (event.isValid()) {
                PlayerUtil.giveItems(player, this.takingItem.getItemStack());
                final Event event2 = new Event(player, EventType.TAKE_ITEM, (Placeholderable)new BiPlaceholder((Placeholderable)this.taker, (Placeholderable)this.takingItem));
                Main.getEventManager().onEvent(event2);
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
}
