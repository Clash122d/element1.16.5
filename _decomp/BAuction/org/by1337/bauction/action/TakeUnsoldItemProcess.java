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
import org.by1337.bauction.db.event.TakeUnsoldItemEvent;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.db.kernel.UnsoldItem;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bmenu.menu.Menu;
import org.by1337.blib.chat.placeholder.Placeholder;

public class TakeUnsoldItemProcess extends Placeholder
{
    private final Menu menu;
    private final User taker;
    @Nullable
    private final UnsoldItem takingItem;
    
    public TakeUnsoldItemProcess(final Menu menu, final User taker, @Nullable final UnsoldItem takingItem) {
        this.menu = menu;
        this.taker = taker;
        this.takingItem = takingItem;
        if (takingItem != null) {
            this.registerPlaceholders((Placeholder)takingItem);
        }
    }
    
    public TakeUnsoldItemProcess(final Menu menu) {
        this.menu = menu;
        this.taker = Main.getStorage().getUserOrCreate(menu.getPlayer());
        if (menu.getLastClickedItem() != null && menu.getLastClickedItem().getData() instanceof UnsoldItem) {
            this.takingItem = (UnsoldItem)menu.getLastClickedItem().getData();
        }
        else {
            Main.getMessage().error("isn't sell item! Last clicked item='%s'", new Object[] { menu.getLastClickedItem() });
            this.takingItem = null;
        }
        if (this.takingItem != null) {
            this.registerPlaceholders((Placeholder)this.takingItem);
        }
    }
    
    public void run() {
        if (this.takingItem != null) {
            final Player player = this.menu.getViewer();
            final TakeUnsoldItemEvent event = new TakeUnsoldItemEvent(this.taker, this.takingItem);
            Main.getStorage().validateAndRemoveItem(event);
            if (event.isValid()) {
                PlayerUtil.giveItems(player, this.takingItem.getItemStack());
                final Event event2 = new Event(player, EventType.TAKE_UNSOLD_ITEM, (Placeholderable)new BiPlaceholder((Placeholderable)this.taker, (Placeholderable)this.takingItem));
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
    
    public String toString() {
        return "TakeUnsoldItemProcess{menu=" + String.valueOf(this.menu) + ", taker=" + String.valueOf(this.taker) + ", takingItem=" + String.valueOf(this.takingItem);
    }
}
