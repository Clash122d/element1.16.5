// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import java.util.Comparator;
import org.by1337.bauction.util.auction.TagUtil;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.bauction.util.auction.Category;
import org.by1337.bauction.db.kernel.SellItem;
import java.util.ArrayList;
import org.by1337.bauction.Main;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.Menu;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import java.util.UUID;

public class PlayerItemsView extends HomeMenu
{
    private UUID uuid;
    private boolean hasUser;
    private String name;
    
    public PlayerItemsView(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
    }
    
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
        this.init();
    }
    
    public void setName(final String name) {
        this.name = name;
        this.registerPlaceholder("{user_name}", () -> String.valueOf(this.name));
    }
    
    private void init() {
        this.hasUser = Main.getStorage().hasUser(this.uuid);
    }
    
    @Override
    protected void setSellItems() {
        this.sellItems = new ArrayList<SellItem>();
        if (!this.hasUser) {
            return;
        }
        this.lastCategory = (Category)this.categories.getCurrent();
        this.lastSorting = (Sorting)this.sortings.getCurrent();
        this.lastPage = this.currentPage;
        Main.getStorage().forEachSellItemsByUser(item -> {
            if (TagUtil.matchesCategory(this.lastCategory, item)) {
                this.sellItems.add(item);
            }
            return;
        }, this.uuid);
        this.sellItems.sort(this.lastSorting.getComparator());
        this.maxPage = (int)Math.ceil(this.sellItems.size() / (double)this.cache.getSlots().size());
        if (this.currentPage > this.maxPage) {
            this.currentPage = this.maxPage - 1;
            if (this.currentPage < 0) {
                this.currentPage = 0;
            }
        }
        if (this.currentPage * this.cache.getSlots().size() >= this.sellItems.size()) {
            this.maxPage = 0;
        }
    }
}
