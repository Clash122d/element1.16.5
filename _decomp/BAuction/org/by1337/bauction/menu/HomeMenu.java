// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import org.by1337.bmenu.menu.MenuFactory;
import org.by1337.blib.command.argument.ArgumentBoolean;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentString;
import org.bukkit.inventory.meta.ItemMeta;
import org.by1337.blib.util.NameKey;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.CommandException;
import java.util.Comparator;
import org.by1337.bmenu.menu.MenuItem;
import org.by1337.bmenu.menu.MenuItemBuilder;
import java.util.Iterator;
import java.util.Map;
import org.by1337.bmenu.menu.click.IClick;
import org.by1337.bmenu.menu.click.ClickType;
import java.util.HashMap;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import java.util.List;
import java.util.Objects;
import java.util.Collections;
import org.by1337.bauction.util.common.ItemUtil;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.chat.placeholder.Placeholder;
import java.util.function.Supplier;
import java.util.Collection;
import org.by1337.bauction.Main;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bauction.db.kernel.SellItem;
import java.util.ArrayList;
import org.by1337.bauction.util.auction.Category;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.blib.util.CyclicList;
import org.by1337.blib.command.Command;
import org.by1337.bmenu.menu.Menu;

public class HomeMenu extends Menu
{
    private static final Command<HomeMenu> HOME_MENU_COMMAND;
    protected int currentPage;
    protected int maxPage;
    protected CyclicList<Sorting> sortings;
    protected CyclicList<Category> categories;
    protected Category custom;
    protected int lastCustomCategorySize;
    protected ArrayList<SellItem> sellItems;
    protected Category lastCategory;
    protected Sorting lastSorting;
    protected int lastPage;
    protected User user;
    protected final Cache cache;
    private static boolean seenIllegalCash;
    
    public HomeMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        this.currentPage = 0;
        this.maxPage = 0;
        this.sortings = (CyclicList<Sorting>)new CyclicList();
        this.categories = (CyclicList<Category>)new CyclicList();
        this.sellItems = null;
        this.lastCategory = null;
        this.lastSorting = null;
        this.lastPage = -1;
        if (setting.getCache() == null) {
            setting.setCache(this.cache = new Cache());
        }
        else {
            final Object cache2 = setting.getCache();
            if (cache2 instanceof final Cache cache0) {
                this.cache = cache0;
            }
            else {
                if (!HomeMenu.seenIllegalCash) {
                    Main.getMessage().error("Illegal cache type '%s'! Excepted %s", new Object[] { setting.getCache().getClass(), Cache.class });
                    HomeMenu.seenIllegalCash = true;
                }
                this.cache = new Cache();
            }
        }
        this.init();
    }
    
    private void init() {
        this.sortings.addAll((Collection)Main.getCfg().getSortingMap().values());
        this.categories.addAll((Collection)Main.getCfg().getCategoryMap().values());
        this.user = Main.getStorage().getUserOrCreate(this.viewer);
        this.registerPlaceholder("{max_page}", () -> (this.maxPage == 0) ? 1 : this.maxPage);
        this.registerPlaceholder("{current_page}", () -> this.currentPage + 1);
        this.registerPlaceholder("{categories}", (Supplier)this::getCategoriesNames);
        this.registerPlaceholder("{custom_category_size}", () -> this.lastCustomCategorySize);
        this.registerPlaceholder("{sorting}", (Supplier)this::getSorting);
        this.registerPlaceholders((Placeholder)this.user);
    }
    
    @Override
    protected void generate() {
        this.setSellItems();
        final Iterator<Integer> slotsIterator = this.cache.getSlots().listIterator();
        this.customItems.clear();
        for (int x = this.currentPage * this.cache.getSlots().size(); x < this.sellItems.size(); ++x) {
            final SellItem item = this.sellItems.get(x);
            if (!slotsIterator.hasNext()) {
                break;
            }
            final int slot = slotsIterator.next();
            MenuItemBuilder menuItemBuilder;
            if (item.getSellerUuid().equals(this.user.getUuid())) {
                menuItemBuilder = this.cache.getTakeItem();
            }
            else if (item.getAmount() == 1) {
                menuItemBuilder = this.cache.getSellingItemOne();
            }
            else if (item.isSaleByThePiece()) {
                menuItemBuilder = this.cache.getSellingItem();
            }
            else {
                menuItemBuilder = this.cache.getSellingItemOnlyFull();
            }
            final MenuItem menuItem = menuItemBuilder.build(this, item.getItemStack(), (Placeholderable)item);
            if (ItemUtil.isShulker(item.getMaterial())) {
                final MenuItemBuilder toAdd = this.cache.getIfShulker();
                menuItem.getItemStack().editMeta(m -> {
                    final ArrayList<Component> lore = new ArrayList<Component>(Objects.requireNonNullElse(m.lore(), Collections.emptyList()));
                    lore.addAll((Collection<? extends Component>)toAdd.getLore().stream().map(s -> Main.getMessage().componentBuilder(item.replace(s)).decoration(TextDecoration.ITALIC, false)).toList());
                    m.lore((List)lore);
                    return;
                });
                if (!toAdd.getClicks().isEmpty()) {
                    menuItem.setClicks(new HashMap<ClickType, IClick>(menuItem.getClicks()));
                    for (final ClickType clickType : toAdd.getClicks().keySet()) {
                        if (menuItem.getClicks().containsKey(clickType)) {
                            Main.getMessage().warning("Overlap click %s!", new Object[] { clickType.getConfigKeyClick() });
                        }
                        menuItem.getClicks().put(clickType, toAdd.getClicks().get(clickType));
                    }
                }
            }
            if (this.viewer.hasPermission("bauc.admin") && !item.getSellerUuid().equals(this.user.getUuid())) {
                final MenuItemBuilder toAdd = this.cache.getIfAdmin();
                menuItem.getItemStack().editMeta(m -> {
                    final ArrayList<Component> lore2 = new ArrayList<Component>(Objects.requireNonNullElse(m.lore(), Collections.emptyList()));
                    lore2.addAll((Collection<? extends Component>)toAdd.getLore().stream().map(s -> Main.getMessage().componentBuilder(item.replace(s)).decoration(TextDecoration.ITALIC, false)).toList());
                    m.lore((List)lore2);
                    return;
                });
                if (!toAdd.getClicks().isEmpty()) {
                    menuItem.setClicks(new HashMap<ClickType, IClick>(menuItem.getClicks()));
                    for (final ClickType clickType : toAdd.getClicks().keySet()) {
                        if (menuItem.getClicks().containsKey(clickType)) {
                            Main.getMessage().warning("Overlap click %s!", new Object[] { clickType.getConfigKeyClick() });
                        }
                        menuItem.getClicks().put(clickType, toAdd.getClicks().get(clickType));
                    }
                }
            }
            menuItem.getItemStack().setAmount(item.getAmount());
            menuItem.setData(item);
            menuItem.setSlots(new int[] { slot });
            this.customItems.add(menuItem);
        }
    }
    
    protected void setSellItems() {
        final boolean categoryChanged = this.lastCategory != this.categories.getCurrent();
        this.lastCategory = (Category)this.categories.getCurrent();
        this.lastPage = this.currentPage;
        final boolean sortChanged = !Objects.equals(this.lastSorting, this.sortings.getCurrent());
        this.lastSorting = (Sorting)this.sortings.getCurrent();
        if (this.lastCategory == this.custom) {
            this.sellItems = new ArrayList<SellItem>();
            Main.getStorage().forEachSellItems(item -> {
                if (!this.custom.isSoft()) {
                    if (item.hasAllTags(this.custom)) {
                        this.sellItems.add(item);
                    }
                }
                else if (this.custom.matches(item)) {
                    this.sellItems.add(item);
                }
                return;
            });
            this.sellItems.sort(this.lastSorting.getComparator());
            this.lastCustomCategorySize = this.sellItems.size();
        }
        else {
            this.sellItems = new ArrayList<SellItem>(Main.getStorage().getCountItemsByCategory(this.lastCategory.nameKey()));
            Main.getStorage().forEachSellItemsBy(item -> this.sellItems.add(item), this.lastCategory.nameKey(), this.lastSorting.nameKey());
        }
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
    
    private String getCategoriesNames() {
        final StringBuilder sb = new StringBuilder();
        final Category c = (Category)this.categories.getCurrent();
        for (final Category category : this.categories) {
            if (c.equals(category)) {
                sb.append(this.replace(category.selectedName())).append("\n");
            }
            else {
                sb.append(this.replace(category.unselectedName())).append("\n");
            }
        }
        return sb.toString();
    }
    
    private String getSorting() {
        final StringBuilder sb = new StringBuilder();
        final Sorting c = (Sorting)this.sortings.getCurrent();
        for (final Sorting sorting : this.sortings) {
            if (c.equals(sorting)) {
                sb.append(this.replace(sorting.selectedName())).append("\n");
            }
            else {
                sb.append(this.replace(sorting.unselectedName())).append("\n");
            }
        }
        return sb.toString();
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        if (HomeMenu.HOME_MENU_COMMAND.getSubcommands().containsKey(cmd[0])) {
            HomeMenu.HOME_MENU_COMMAND.process((Object)this, cmd);
            return true;
        }
        return false;
    }
    
    public CyclicList<Sorting> getSortings() {
        return this.sortings;
    }
    
    public CyclicList<Category> getCategories() {
        return this.categories;
    }
    
    public Category getCustom() {
        return this.custom;
    }
    
    public void setCustom(final Category custom) {
        this.custom = custom;
    }
    
    static {
        (HOME_MENU_COMMAND = new Command("root")).addSubCommand(new Command("[NEXT_PAGE]").executor((menu, args) -> {
            if (menu.currentPage < menu.maxPage - 1) {
                ++menu.currentPage;
                menu.refresh();
            }
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[PREVIOUS_PAGE]").executor((menu, args) -> {
            if (menu.currentPage > 0) {
                --menu.currentPage;
                menu.refresh();
            }
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[SET_CATEGORY]").argument((Argument)new ArgumentString("category")).executor((menu, args) -> {
            final String categoryS = (String)args.getOrThrow((Object)"category");
            final Category category = Main.getCfg().getCategoryMap().get(new NameKey(categoryS));
            final int index = menu.getCategories().indexOf((Object)category);
            if (index == -1) {
                Main.getMessage().warning("unknown category %s", new Object[] { categoryS });
            }
            else {
                menu.getCategories().current = index;
                menu.refresh();
            }
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[CATEGORIES_NEXT]").executor((menu, args) -> {
            menu.categories.getNext();
            menu.refresh();
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[CATEGORIES_PREVIOUS]").executor((menu, args) -> {
            menu.categories.getPrevious();
            menu.refresh();
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[SORTING_NEXT]").executor((menu, args) -> {
            menu.sortings.getNext();
            menu.refresh();
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[SORTING_PREVIOUS]").executor((menu, args) -> {
            menu.sortings.getPrevious();
            menu.refresh();
        }));
        HomeMenu.HOME_MENU_COMMAND.addSubCommand(new Command("[FIND_ANALOGS]").argument((Argument)new ArgumentBoolean("soft")).executor((menu, args) -> {
            if (menu.getLastClickedItem() != null) {
                final Object patt12454$temp = menu.getLastClickedItem().getData();
                if (patt12454$temp instanceof final SellItem sellItem) {
                    final boolean soft = (boolean)args.getOrDefault((Object)"soft", (Object)false);
                    final Category custom = (Category)Main.getCfg().getSorting().getAs("special.search", (Class)Category.class);
                    custom.setSoft(soft);
                    custom.setTags(sellItem.getTags());
                    if (menu.custom != null) {
                        menu.categories.remove((Object)menu.custom);
                    }
                    menu.custom = custom;
                    menu.categories.add((Object)custom);
                    Collections.sort((List<Comparable>)menu.categories);
                    menu.categories.current = menu.categories.indexOf((Object)custom);
                    menu.currentPage = 0;
                    menu.refresh();
                    return;
                }
            }
            throw new CommandException("Clicked item is not sell item!");
        }));
    }
    
    protected class Cache
    {
        private List<Integer> slots;
        private MenuItemBuilder sellingItemOne;
        private MenuItemBuilder takeItem;
        private MenuItemBuilder sellingItem;
        private MenuItemBuilder sellingItemOnlyFull;
        private MenuItemBuilder ifShulker;
        private MenuItemBuilder ifAdmin;
        
        public List<Integer> getSlots() {
            if (this.slots == null) {
                this.slots = MenuFactory.getSlots(HomeMenu.this.setting.getContext().getList("items-slots", (Class)String.class));
            }
            return this.slots;
        }
        
        public MenuItemBuilder getSellingItemOne() {
            if (this.sellingItemOne == null) {
                this.sellingItemOne = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("selling-item-one", (Class)MenuItemBuilder.class);
            }
            return this.sellingItemOne;
        }
        
        public MenuItemBuilder getTakeItem() {
            if (this.takeItem == null) {
                this.takeItem = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("take-item", (Class)MenuItemBuilder.class);
            }
            return this.takeItem;
        }
        
        public MenuItemBuilder getSellingItem() {
            if (this.sellingItem == null) {
                this.sellingItem = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("selling-item", (Class)MenuItemBuilder.class);
            }
            return this.sellingItem;
        }
        
        public MenuItemBuilder getSellingItemOnlyFull() {
            if (this.sellingItemOnlyFull == null) {
                this.sellingItemOnlyFull = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("selling-item-only-full", (Class)MenuItemBuilder.class);
            }
            return this.sellingItemOnlyFull;
        }
        
        public MenuItemBuilder getIfShulker() {
            if (this.ifShulker == null) {
                this.ifShulker = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("if-shulker", (Class)MenuItemBuilder.class);
            }
            return this.ifShulker;
        }
        
        public MenuItemBuilder getIfAdmin() {
            if (this.ifAdmin == null) {
                this.ifAdmin = (MenuItemBuilder)HomeMenu.this.setting.getContext().getAs("if-admin", (Class)MenuItemBuilder.class);
            }
            return this.ifAdmin;
        }
    }
}
