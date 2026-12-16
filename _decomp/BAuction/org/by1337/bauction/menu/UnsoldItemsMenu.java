// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import org.by1337.bmenu.menu.MenuFactory;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.db.kernel.FileDataBase;
import java.util.function.Consumer;
import java.util.Objects;
import org.by1337.bmenu.menu.MenuItem;
import org.by1337.bmenu.menu.MenuItemBuilder;
import java.util.Iterator;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.chat.placeholder.Placeholder;
import org.by1337.bauction.Main;
import java.util.ArrayList;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bauction.db.kernel.UnsoldItem;
import java.util.List;
import org.by1337.bauction.db.kernel.User;
import org.by1337.blib.command.Command;
import org.by1337.bmenu.menu.Menu;

public class UnsoldItemsMenu extends Menu
{
    private static final Command<UnsoldItemsMenu> UNSOLD_ITEMS_MENU_COMMAND;
    protected int currentPage;
    protected int maxPage;
    protected User user;
    private final Cache cache;
    private static boolean seenIllegalCash;
    private final List<UnsoldItem> unsoldItems;
    
    public UnsoldItemsMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        this.currentPage = 0;
        this.maxPage = 0;
        this.unsoldItems = new ArrayList<UnsoldItem>();
        if (setting.getCache() == null) {
            setting.setCache(this.cache = new Cache());
        }
        else {
            final Object cache2 = setting.getCache();
            if (cache2 instanceof final Cache cache0) {
                this.cache = cache0;
            }
            else {
                if (!UnsoldItemsMenu.seenIllegalCash) {
                    Main.getMessage().error("Illegal cache type '%s'! Excepted %s", new Object[] { setting.getCache().getClass(), Cache.class });
                    UnsoldItemsMenu.seenIllegalCash = true;
                }
                this.cache = new Cache();
            }
        }
        this.init();
    }
    
    private void init() {
        this.user = Main.getStorage().getUserOrCreate(this.viewer);
        this.registerPlaceholder("{max_page}", () -> (this.maxPage == 0) ? 1 : this.maxPage);
        this.registerPlaceholder("{current_page}", () -> this.currentPage + 1);
        this.registerPlaceholders((Placeholder)this.user);
    }
    
    @Override
    protected void generate() {
        this.setSellItems();
        final Iterator<Integer> slotsIterator = this.cache.getSlots().listIterator();
        this.customItems.clear();
        for (int x = this.currentPage * this.cache.getSlots().size(); x < this.unsoldItems.size(); ++x) {
            final UnsoldItem item = this.unsoldItems.get(x);
            if (!slotsIterator.hasNext()) {
                break;
            }
            final int slot = slotsIterator.next();
            final MenuItemBuilder menuItemBuilder = this.cache.getItem();
            final MenuItem menuItem = menuItemBuilder.build(this, item.getItemStack(), (Placeholderable)item);
            menuItem.getItemStack().setAmount(item.getItemStack().getAmount());
            menuItem.setData(item);
            menuItem.setSlots(new int[] { slot });
            this.customItems.add(menuItem);
        }
    }
    
    protected void setSellItems() {
        this.unsoldItems.clear();
        final FileDataBase storage = Main.getStorage();
        final List<UnsoldItem> unsoldItems = this.unsoldItems;
        Objects.requireNonNull(unsoldItems);
        storage.forEachUnsoldItemsByUser(unsoldItems::add, this.user.getUuid());
        this.maxPage = (int)Math.ceil(this.unsoldItems.size() / (double)this.cache.getSlots().size());
        if (this.currentPage > this.maxPage) {
            this.currentPage = this.maxPage - 1;
            if (this.currentPage < 0) {
                this.currentPage = 0;
            }
        }
        if (this.currentPage * this.cache.getSlots().size() >= this.unsoldItems.size()) {
            this.maxPage = 0;
        }
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        if (UnsoldItemsMenu.UNSOLD_ITEMS_MENU_COMMAND.getSubcommands().containsKey(cmd[0])) {
            UnsoldItemsMenu.UNSOLD_ITEMS_MENU_COMMAND.process((Object)this, cmd);
            return true;
        }
        return false;
    }
    
    static {
        (UNSOLD_ITEMS_MENU_COMMAND = new Command("root")).addSubCommand(new Command("[NEXT_PAGE]").executor((menu, args) -> {
            if (menu.currentPage < menu.maxPage - 1) {
                ++menu.currentPage;
                menu.refresh();
            }
        }));
        UnsoldItemsMenu.UNSOLD_ITEMS_MENU_COMMAND.addSubCommand(new Command("[PREVIOUS_PAGE]").executor((menu, args) -> {
            if (menu.currentPage > 0) {
                --menu.currentPage;
                menu.refresh();
            }
        }));
    }
    
    private class Cache
    {
        private List<Integer> slots;
        private MenuItemBuilder item;
        
        public List<Integer> getSlots() {
            if (this.slots == null) {
                this.slots = MenuFactory.getSlots(UnsoldItemsMenu.this.setting.getContext().getList("items-slots", (Class)String.class));
            }
            return this.slots;
        }
        
        public MenuItemBuilder getItem() {
            if (this.item == null) {
                this.item = (MenuItemBuilder)UnsoldItemsMenu.this.setting.getContext().getAs("item", (Class)MenuItemBuilder.class);
            }
            return this.item;
        }
    }
}
