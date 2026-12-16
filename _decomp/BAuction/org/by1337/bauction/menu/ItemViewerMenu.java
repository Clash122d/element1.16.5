// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import org.by1337.bmenu.menu.MenuItemBuilder;
import org.by1337.blib.command.CommandException;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bmenu.menu.MenuItem;
import org.by1337.blib.chat.placeholder.Placeholder;
import org.by1337.bauction.api.auc.ItemHolder;
import org.by1337.bauction.Main;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.bukkit.inventory.ItemStack;
import org.by1337.bmenu.menu.Menu;

public class ItemViewerMenu extends Menu
{
    private final Cache cache;
    private ItemStack itemStack;
    private Object data;
    private static boolean seenIllegalCash;
    
    public ItemViewerMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        if (setting.getCache() == null) {
            setting.setCache(this.cache = new Cache());
        }
        else {
            final Object cache2 = setting.getCache();
            if (cache2 instanceof final Cache cache0) {
                this.cache = cache0;
            }
            else {
                if (!ItemViewerMenu.seenIllegalCash) {
                    Main.getMessage().error("Illegal cache type '%s'! Excepted %s", new Object[] { setting.getCache().getClass(), Cache.class });
                    ItemViewerMenu.seenIllegalCash = true;
                }
                this.cache = new Cache();
            }
        }
        if (previousMenu != null) {
            final MenuItem item = previousMenu.getLastClickedItem();
            if (item != null) {
                final Object data = item.getData();
                if (data instanceof final ItemHolder itemHolder) {
                    this.data = item.getData();
                    this.itemStack = itemHolder.getItemStack();
                    final Object data2 = this.data;
                    if (data2 instanceof final Placeholder placeholder) {
                        this.registerPlaceholders(placeholder);
                    }
                    return;
                }
            }
            Menu m;
            for (m = this; !(m instanceof ItemHolder) && m != null; m = m.getPreviousMenu()) {}
            if (m instanceof final ItemHolder itemHolder2) {
                this.itemStack = itemHolder2.getItemStack();
            }
            if (m != null && m != this) {
                this.registerPlaceholders((Placeholder)m);
            }
        }
    }
    
    @Override
    protected void generate() {
        if (this.itemStack != null) {
            this.customItems.clear();
            final MenuItem item = this.cache.getItem().build(this, this.itemStack, new Placeholderable[0]);
            item.getItemStack().setAmount(this.itemStack.getAmount());
            item.setData(this.data);
            this.customItems.add(item);
        }
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        return false;
    }
    
    private class Cache
    {
        private MenuItemBuilder item;
        
        public MenuItemBuilder getItem() {
            if (this.item == null) {
                this.item = (MenuItemBuilder)ItemViewerMenu.this.setting.getContext().getAs("item", (Class)MenuItemBuilder.class);
            }
            return this.item;
        }
    }
}
