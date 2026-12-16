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
import org.by1337.bauction.db.kernel.SellItem;
import java.util.List;
import org.by1337.bauction.db.kernel.User;
import org.by1337.blib.command.Command;
import org.by1337.bmenu.menu.Menu;

public class ItemsForSaleMenu extends Menu
{
    private static final Command<ItemsForSaleMenu> ITEMS_FOR_SALE_MENU_COMMAND;
    protected int currentPage;
    protected int maxPage;
    protected User user;
    private final Cash cash;
    private static boolean seenIllegalCash;
    private final List<SellItem> sellItems;
    
    public ItemsForSaleMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        this.currentPage = 0;
        this.maxPage = 0;
        this.sellItems = new ArrayList<SellItem>();
        if (setting.getCache() == null) {
            setting.setCache(this.cash = new Cash());
        }
        else {
            final Object cache = setting.getCache();
            if (cache instanceof final Cash cash0) {
                this.cash = cash0;
            }
            else {
                if (!ItemsForSaleMenu.seenIllegalCash) {
                    Main.getMessage().error("Illegal cache type '%s'! Excepted %s", new Object[] { setting.getCache().getClass(), Cash.class });
                    ItemsForSaleMenu.seenIllegalCash = true;
                }
                this.cash = new Cash();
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
        final Iterator<Integer> slotsIterator = this.cash.getSlots().listIterator();
        this.customItems.clear();
        for (int x = this.currentPage * this.cash.getSlots().size(); x < this.sellItems.size(); ++x) {
            final SellItem item = this.sellItems.get(x);
            if (!slotsIterator.hasNext()) {
                break;
            }
            final int slot = slotsIterator.next();
            final MenuItemBuilder menuItemBuilder = this.cash.getItem();
            final MenuItem menuItem = menuItemBuilder.build(this, item.getItemStack(), (Placeholderable)item);
            menuItem.getItemStack().setAmount(item.getAmount());
            menuItem.setData(item);
            menuItem.setSlots(new int[] { slot });
            this.customItems.add(menuItem);
        }
    }
    
    protected void setSellItems() {
        this.sellItems.clear();
        final FileDataBase storage = Main.getStorage();
        final List<SellItem> sellItems = this.sellItems;
        Objects.requireNonNull(sellItems);
        storage.forEachSellItemsByUser(sellItems::add, this.user.getUuid());
        this.maxPage = (int)Math.ceil(this.sellItems.size() / (double)this.cash.getSlots().size());
        if (this.currentPage > this.maxPage) {
            this.currentPage = this.maxPage - 1;
            if (this.currentPage < 0) {
                this.currentPage = 0;
            }
        }
        if (this.currentPage * this.cash.getSlots().size() >= this.sellItems.size()) {
            this.maxPage = 0;
        }
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        if (ItemsForSaleMenu.ITEMS_FOR_SALE_MENU_COMMAND.getSubcommands().containsKey(cmd[0])) {
            ItemsForSaleMenu.ITEMS_FOR_SALE_MENU_COMMAND.process((Object)this, cmd);
            return true;
        }
        return false;
    }
    
    static {
        (ITEMS_FOR_SALE_MENU_COMMAND = new Command("root")).addSubCommand(new Command("[NEXT_PAGE]").executor((menu, args) -> {
            if (menu.currentPage < menu.maxPage - 1) {
                ++menu.currentPage;
                menu.refresh();
            }
        }));
        ItemsForSaleMenu.ITEMS_FOR_SALE_MENU_COMMAND.addSubCommand(new Command("[PREVIOUS_PAGE]").executor((menu, args) -> {
            if (menu.currentPage > 0) {
                --menu.currentPage;
                menu.refresh();
            }
        }));
    }
    
    private class Cash
    {
        private List<Integer> slots;
        private MenuItemBuilder item;
        
        public List<Integer> getSlots() {
            if (this.slots == null) {
                this.slots = MenuFactory.getSlots(ItemsForSaleMenu.this.setting.getContext().getList("items-slots", (Class)String.class));
            }
            return this.slots;
        }
        
        public MenuItemBuilder getItem() {
            if (this.item == null) {
                this.item = (MenuItemBuilder)ItemsForSaleMenu.this.setting.getContext().getAs("item", (Class)MenuItemBuilder.class);
            }
            return this.item;
        }
    }
}
