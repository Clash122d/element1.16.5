// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import java.util.function.Supplier;
import com.google.common.collect.Maps;
import java.util.Map;
import net.citizensnpcs.api.gui.ClickHandler;
import org.bukkit.ChatColor;
import com.google.common.base.Splitter;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import net.citizensnpcs.api.gui.InputMenus;
import net.citizensnpcs.util.Util;
import java.util.function.Consumer;
import net.citizensnpcs.api.gui.MenuSlot;
import net.citizensnpcs.api.gui.MenuPattern;
import net.citizensnpcs.api.gui.InventoryMenuPattern;
import java.util.regex.Matcher;
import com.google.common.collect.Iterables;
import com.google.common.base.Joiner;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.api.util.Placeholders;
import org.bukkit.entity.Entity;
import org.bukkit.event.inventory.InventoryClickEvent;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Iterator;
import java.util.regex.Pattern;
import net.citizensnpcs.api.persistence.Persistable;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.citizensnpcs.api.gui.MenuContext;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import net.citizensnpcs.api.gui.InventoryMenu;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.trait.trait.Owner;
import net.citizensnpcs.api.npc.NPC;
import com.google.common.collect.Lists;
import java.util.List;
import net.citizensnpcs.trait.shop.ExperienceAction;
import net.citizensnpcs.trait.shop.CommandAction;
import net.citizensnpcs.trait.shop.MoneyAction;
import net.citizensnpcs.trait.shop.PermissionAction;
import net.citizensnpcs.trait.shop.NPCShopAction;
import net.citizensnpcs.trait.shop.ItemAction;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.util.Messaging;
import java.util.function.Function;
import net.citizensnpcs.StoredShops;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("shop")
public class ShopTrait extends Trait
{
    @Persist
    private String rightClickShop;
    private StoredShops shops;
    
    public ShopTrait() {
        super("shop");
    }
    
    public ShopTrait(final StoredShops shops) {
        this();
        this.shops = shops;
    }
    
    public NPCShop getDefaultShop() {
        return this.shops.npcShops.computeIfAbsent(this.npc.getUniqueId().toString(), NPCShop::new);
    }
    
    public NPCShop getShop(final String name) {
        return this.shops.globalShops.computeIfAbsent(name, NPCShop::new);
    }
    
    @Override
    public void onRemove() {
        Messaging.debug("Removing", this.npc, "default shop due to onRemove");
        this.shops.deleteShop(this.getDefaultShop());
    }
    
    public void onRightClick(final Player player) {
        if (this.rightClickShop == null || this.rightClickShop.isEmpty()) {
            return;
        }
        final NPCShop shop = this.shops.globalShops.getOrDefault(this.rightClickShop, this.getDefaultShop());
        shop.display(player);
    }
    
    static {
        NPCShopAction.register(ItemAction.class, "items", new ItemAction.ItemActionGUI());
        NPCShopAction.register(PermissionAction.class, "permissions", new PermissionAction.PermissionActionGUI());
        NPCShopAction.register(MoneyAction.class, "money", new MoneyAction.MoneyActionGUI());
        NPCShopAction.register(CommandAction.class, "command", new CommandAction.CommandActionGUI());
        NPCShopAction.register(ExperienceAction.class, "experience", new ExperienceAction.ExperienceActionGUI());
    }
    
    public static class NPCShop
    {
        @Persist("")
        private String name;
        @Persist(reify = true)
        private final List<NPCShopPage> pages;
        @Persist
        private String title;
        @Persist
        private ShopType type;
        @Persist
        private String viewPermission;
        
        private NPCShop() {
            this.pages = Lists.newArrayList();
            this.type = ShopType.COMMAND;
        }
        
        public NPCShop(final String name) {
            this.pages = Lists.newArrayList();
            this.type = ShopType.COMMAND;
            this.name = name;
        }
        
        public boolean canEdit(final NPC npc, final Player sender) {
            return sender.hasPermission("citizens.admin") || sender.hasPermission("citizens.npc.shop.edit") || sender.hasPermission("citizens.npc.shop.edit." + this.getName()) || npc.getOrAddTrait(Owner.class).isOwnedBy((CommandSender)sender);
        }
        
        public void display(final Player sender) {
            if (this.viewPermission != null && !sender.hasPermission(this.viewPermission)) {
                return;
            }
            if (this.pages.size() == 0) {
                Messaging.sendError((CommandSender)sender, "Empty shop");
                return;
            }
            InventoryMenu.createSelfRegistered(new NPCShopViewer(this, sender)).present((HumanEntity)sender);
        }
        
        public void displayEditor(final ShopTrait trait, final Player sender) {
            InventoryMenu.createSelfRegistered(new NPCShopSettings(trait, this)).present((HumanEntity)sender);
        }
        
        public String getName() {
            return (this.name == null) ? "" : this.name;
        }
        
        public NPCShopPage getOrCreatePage(final int page) {
            while (this.pages.size() <= page) {
                this.pages.add(new NPCShopPage(page));
            }
            return this.pages.get(page);
        }
        
        public String getRequiredPermission() {
            return this.viewPermission;
        }
        
        public void removePage(int index) {
            for (int i = 0; i < this.pages.size(); ++i) {
                if (this.pages.get(i).index == index) {
                    this.pages.remove(i--);
                    index = -1;
                }
                else if (index == -1) {
                    this.pages.get(i).index--;
                }
            }
        }
        
        public void setPermission(final String permission) {
            this.viewPermission = permission;
            if (this.viewPermission != null && this.viewPermission.isEmpty()) {
                this.viewPermission = null;
            }
        }
    }
    
    @Menu(title = "NPC Shop Contents Editor", type = InventoryType.CHEST, dimensions = { 5, 9 })
    public static class NPCShopContentsEditor extends InventoryMenuPage
    {
        private NPCShopItem copying;
        private MenuContext ctx;
        private int page;
        private final NPCShop shop;
        
        public NPCShopContentsEditor(final NPCShop shop) {
            this.page = 0;
            this.shop = shop;
        }
        
        public void changePage(final int newPage) {
            this.page = newPage;
            this.ctx.setTitle("NPC Shop Contents Editor Page " + newPage);
            final NPCShopPage shopPage = this.shop.getOrCreatePage(this.page);
            for (int i = 0; i < this.ctx.getInventory().getSize(); ++i) {
                final InventoryMenuSlot slot = this.ctx.getSlot(i);
                slot.clear();
                if (shopPage.getItem(i) != null) {
                    slot.setItemStack(shopPage.getItem(i).getDisplayItem(null));
                }
                final int idx = i;
                slot.setClickHandler(evt -> {
                    NPCShopItem display = shopPage.getItem(idx);
                    if (display != null && evt.isShiftClick() && evt.getCursorNonNull().getType() == Material.AIR && display.display != null) {
                        this.copying = display.clone();
                        evt.setCursor(display.getDisplayItem(null));
                        evt.setCancelled(true);
                        return;
                    }
                    else {
                        if (display == null) {
                            if (this.copying != null && evt.getCursorNonNull().getType() != Material.AIR && evt.getCursorNonNull().equals((Object)this.copying.getDisplayItem(null))) {
                                shopPage.setItem(idx, this.copying);
                                this.copying = null;
                                return;
                            }
                            else {
                                display = new NPCShopItem();
                                if (evt.getCursor() != null) {
                                    display.display = evt.getCursor().clone();
                                }
                            }
                        }
                        this.ctx.clearSlots();
                        this.ctx.getMenu().transition(new NPCShopItemEditor(display, modified -> {
                            if (modified == null) {
                                shopPage.removeItem(idx);
                            }
                            else {
                                shopPage.setItem(idx, modified);
                            }
                        }));
                        return;
                    }
                });
            }
            final InventoryMenuSlot prev = this.ctx.getSlot(39);
            final InventoryMenuSlot edit = this.ctx.getSlot(40);
            final InventoryMenuSlot next = this.ctx.getSlot(41);
            prev.clear();
            if (this.page > 0) {
                prev.setItemStack(new ItemStack(Material.FEATHER, 1), "Previous page (" + this.page + ")");
                prev.setClickHandler(evt -> {
                    evt.setCancelled(true);
                    this.changePage(this.page - 1);
                    return;
                });
            }
            next.setItemStack(new ItemStack(Material.FEATHER, 1), (this.page + 1 >= this.shop.pages.size()) ? "New page" : ("Next page (" + (this.page + 1) + ")"));
            next.setClickHandler(evt -> {
                evt.setCancelled(true);
                this.changePage(this.page + 1);
                return;
            });
            edit.setItemStack(new ItemStack(Material.BOOK), "Edit page");
            edit.setClickHandler(evt -> this.ctx.getMenu().transition(new NPCShopPageSettings(this.shop.getOrCreatePage(this.page))));
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            if (ctx.data().containsKey("removePage")) {
                final int index = ctx.data().remove("removePage");
                this.shop.removePage(index);
                this.page = Math.max(this.page - 1, 0);
            }
            this.changePage(this.page);
        }
    }
    
    public static class NPCShopItem implements Cloneable, Persistable
    {
        @Persist
        private String clickToConfirmMessage;
        @Persist
        private final List<NPCShopAction> cost;
        @Persist
        private String costMessage;
        @Persist
        private ItemStack display;
        @Persist
        private boolean maxRepeatsOnShiftClick;
        @Persist
        private final List<NPCShopAction> result;
        @Persist
        private String resultMessage;
        private static final Pattern PLACEHOLDER_REGEX;
        
        public NPCShopItem() {
            this.cost = Lists.newArrayList();
            this.result = Lists.newArrayList();
        }
        
        public List<NPCShopAction.Transaction> apply(final List<NPCShopAction> actions, final Function<NPCShopAction, NPCShopAction.Transaction> func) {
            final List<NPCShopAction.Transaction> pending = Lists.newArrayList();
            for (final NPCShopAction action : actions) {
                final NPCShopAction.Transaction take = func.apply(action);
                if (!take.isPossible()) {
                    pending.forEach(a -> a.rollback());
                    return null;
                }
                take.run();
                pending.add(take);
            }
            return pending;
        }
        
        private void changeAction(final List<NPCShopAction> source, final Function<NPCShopAction, Boolean> filter, final NPCShopAction delta) {
            for (int i = 0; i < source.size(); ++i) {
                if (filter.apply(source.get(i))) {
                    if (delta == null) {
                        source.remove(i);
                    }
                    else {
                        source.set(i, delta);
                    }
                    return;
                }
            }
            if (delta != null) {
                source.add(delta);
            }
        }
        
        public void changeCost(final Function<NPCShopAction, Boolean> filter, final NPCShopAction cost) {
            this.changeAction(this.cost, filter, cost);
        }
        
        public void changeResult(final Function<NPCShopAction, Boolean> filter, final NPCShopAction result) {
            this.changeAction(this.result, filter, result);
        }
        
        public NPCShopItem clone() {
            try {
                return (NPCShopItem)super.clone();
            }
            catch (final CloneNotSupportedException e) {
                throw new Error(e);
            }
        }
        
        public ItemStack getDisplayItem(final Player player) {
            if (this.display == null) {
                return null;
            }
            final ItemStack stack = this.display.clone();
            final ItemMeta meta = stack.getItemMeta();
            if (meta.hasDisplayName()) {
                meta.setDisplayName(this.placeholders(meta.getDisplayName(), player));
            }
            if (!meta.hasLore()) {
                final List<String> lore = Lists.newArrayList();
                this.cost.forEach(a -> lore.add(a.describe()));
                this.result.forEach(a -> lore.add(a.describe()));
            }
            if (meta.hasLore()) {
                meta.setLore(Lists.transform(meta.getLore(), line -> this.placeholders(line, player)));
            }
            stack.setItemMeta(meta);
            return stack;
        }
        
        @Override
        public void load(final DataKey key) {
            if (key.keyExists("message")) {
                this.resultMessage = key.getString("message");
                key.removeKey("message");
            }
            if (key.keyExists("clickMessage")) {
                this.resultMessage = key.getString("clickMessage");
                key.removeKey("clickMessage");
            }
        }
        
        public void onClick(final NPCShop shop, final InventoryClickEvent event, final boolean secondClick) {
            if (this.clickToConfirmMessage != null && !secondClick) {
                Messaging.sendColorless((CommandSender)event.getWhoClicked(), this.placeholders(this.clickToConfirmMessage, (Player)event.getWhoClicked()));
                return;
            }
            int max = Integer.MAX_VALUE;
            NPCShopAction action = null;
            if (this.maxRepeatsOnShiftClick && event.isShiftClick()) {
                final Iterator<NPCShopAction> iterator = this.cost.iterator();
                while (iterator.hasNext()) {
                    action = iterator.next();
                    final int r = action.getMaxRepeats((Entity)event.getWhoClicked());
                    if (r != -1) {
                        max = Math.min(max, r);
                    }
                }
                if (max == 0) {
                    return;
                }
            }
            final int repeats = (max == Integer.MAX_VALUE) ? 1 : max;
            final List<NPCShopAction.Transaction> take = this.apply(this.cost, action -> action.take((Entity)event.getWhoClicked(), repeats));
            if (take == null) {
                if (this.costMessage != null) {
                    Messaging.sendColorless((CommandSender)event.getWhoClicked(), this.placeholders(this.costMessage, (Player)event.getWhoClicked()));
                }
                return;
            }
            if (this.apply(this.result, action -> action.grant((Entity)event.getWhoClicked(), repeats)) == null) {
                take.forEach(a -> a.rollback());
                return;
            }
            if (this.resultMessage != null) {
                Messaging.sendColorless((CommandSender)event.getWhoClicked(), this.placeholders(this.resultMessage, (Player)event.getWhoClicked()));
            }
        }
        
        private String placeholders(String string, final Player player) {
            string = Placeholders.replace(string, (OfflinePlayer)player);
            final StringBuffer sb = new StringBuffer();
            final Matcher matcher = NPCShopItem.PLACEHOLDER_REGEX.matcher(string);
            while (matcher.find()) {
                matcher.appendReplacement(sb, Joiner.on(", ").join(Iterables.transform((Iterable)(matcher.group(1).equals("cost") ? this.cost : this.result), NPCShopAction::describe)));
            }
            matcher.appendTail(sb);
            return sb.toString();
        }
        
        @Override
        public void save(final DataKey key) {
        }
        
        static {
            PLACEHOLDER_REGEX = Pattern.compile("<(cost|result)>", 2);
        }
    }
    
    @Menu(title = "NPC Shop Item Editor", type = InventoryType.CHEST, dimensions = { 6, 9 })
    public static class NPCShopItemEditor extends InventoryMenuPage
    {
        @MenuPattern(offset = { 0, 6 }, slots = { @MenuSlot(pat = 'x', material = Material.AIR) }, value = "xxx\nxxx\nxxx")
        private InventoryMenuPattern actionItems;
        private NPCShopItem base;
        private final Consumer<NPCShopItem> callback;
        @MenuPattern(offset = { 0, 0 }, slots = { @MenuSlot(pat = 'x', material = Material.AIR) }, value = "xxx\nxxx\nxxx")
        private InventoryMenuPattern costItems;
        private MenuContext ctx;
        private final NPCShopItem modified;
        
        public NPCShopItemEditor(final NPCShopItem item, final Consumer<NPCShopItem> consumer) {
            this.base = item;
            this.modified = this.base.clone();
            this.callback = consumer;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            if (this.modified.display != null) {
                ctx.getSlot(40).setItemStack(this.modified.getDisplayItem(null));
            }
            ctx.getSlot(30).setItemStack(new ItemStack(Util.getFallbackMaterial("OAK_SIGN", "SIGN")), "Set message to send on successful click, currently:\n", (this.modified.resultMessage == null) ? "Unset" : this.modified.resultMessage);
            ctx.getSlot(30).setClickHandler(e -> ctx.getMenu().transition(InputMenus.stringSetter(() -> this.modified.resultMessage, s -> {
                this.modified.resultMessage = s;
                ctx.getSlot(30).setDescription(this.modified.resultMessage);
            })));
            ctx.getSlot(33).setItemStack(new ItemStack(Util.getFallbackMaterial("BARRIER", "FIRE")), "Set message to send on unsuccessful click, currently:\n", (this.modified.costMessage == null) ? "Unset" : this.modified.costMessage);
            ctx.getSlot(33).setClickHandler(e -> ctx.getMenu().transition(InputMenus.stringSetter(() -> this.modified.costMessage, s -> {
                this.modified.costMessage = s;
                ctx.getSlot(33).setDescription(this.modified.costMessage);
            })));
            ctx.getSlot(32).setItemStack(new ItemStack(Util.getFallbackMaterial("FEATHER", "SIGN")), "Set click to confirm message.", "For example, 'click again to buy this item'\nYou can use <cost> or <result> placeholders.\nCurrently:\n" + ((this.modified.clickToConfirmMessage == null) ? "Unset" : this.modified.clickToConfirmMessage));
            ctx.getSlot(32).setClickHandler(e -> ctx.getMenu().transition(InputMenus.stringSetter(() -> this.modified.clickToConfirmMessage, s -> {
                this.modified.clickToConfirmMessage = s;
                ctx.getSlot(32).setDescription(this.modified.clickToConfirmMessage);
            })));
            ctx.getSlot(31).setItemStack(new ItemStack(Material.REDSTONE), "Sell as many times as possible on shift click\n", "Currently: " + this.modified.maxRepeatsOnShiftClick);
            ctx.getSlot(31).setClickHandler(InputMenus.toggler(res -> this.modified.maxRepeatsOnShiftClick = res, this.modified.maxRepeatsOnShiftClick));
            int pos = 0;
            for (final NPCShopAction.GUI template : NPCShopAction.getGUIs()) {
                if (template.createMenuItem(null) == null) {
                    continue;
                }
                final Stream stream = this.modified.cost.stream();
                final NPCShopAction.GUI obj = template;
                Objects.requireNonNull(obj);
                final NPCShopAction oldCost = (NPCShopAction)stream.filter(obj::manages).findFirst().orElse(null);
                this.costItems.getSlots().get(pos).setItemStack(Util.editTitle(template.createMenuItem(oldCost), title -> title + " Cost"));
                this.costItems.getSlots().get(pos).setClickHandler(event -> ctx.getMenu().transition(template.createEditor(oldCost, cost -> {
                    final NPCShopItem modified = this.modified;
                    Objects.requireNonNull(template);
                    modified.changeCost(template::manages, cost);
                })));
                final Stream stream2 = this.modified.result.stream();
                final NPCShopAction.GUI obj2 = template;
                Objects.requireNonNull(obj2);
                final NPCShopAction oldResult = (NPCShopAction)stream2.filter(obj2::manages).findFirst().orElse(null);
                this.actionItems.getSlots().get(pos).setItemStack(Util.editTitle(template.createMenuItem(oldResult), title -> title + " Result"));
                this.actionItems.getSlots().get(pos).setClickHandler(event -> ctx.getMenu().transition(template.createEditor(oldResult, result -> {
                    final NPCShopItem modified2 = this.modified;
                    Objects.requireNonNull(template);
                    modified2.changeResult(template::manages, result);
                })));
                ++pos;
            }
        }
        
        @MenuSlot(slot = { 5, 3 }, material = Material.REDSTONE_BLOCK, amount = 1, title = "<7>Cancel")
        public void onCancel(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.getMenu().transitionBack();
        }
        
        @Override
        public void onClose(final HumanEntity who) {
            if (this.base != null && this.base.display == null) {
                this.base = null;
            }
            this.callback.accept(this.base);
        }
        
        @MenuSlot(slot = { 4, 5 }, material = Material.BOOK, amount = 1, title = "<f>Set description")
        public void onEditDescription(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            event.setCancelled(true);
            if (this.modified.display == null) {
                return;
            }
            this.ctx.getMenu().transition(InputMenus.stringSetter(() -> this.modified.display.getItemMeta().hasLore() ? Joiner.on("<br>").skipNulls().join((Iterable)this.modified.display.getItemMeta().getLore()) : "", description -> {
                final ItemMeta meta = this.modified.display.getItemMeta();
                meta.setLore((List)Lists.newArrayList(Splitter.on("<br>").split((CharSequence)Messaging.parseComponents(description))));
                this.modified.display.setItemMeta(meta);
            }));
        }
        
        @MenuSlot(slot = { 4, 3 }, material = Material.NAME_TAG, amount = 1, title = "<f>Set name")
        public void onEditName(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            event.setCancelled(true);
            if (this.modified.display == null) {
                return;
            }
            final InventoryMenu menu = this.ctx.getMenu();
            final ItemMeta itemMeta = this.modified.display.getItemMeta();
            Objects.requireNonNull(itemMeta);
            menu.transition(InputMenus.stringSetter(itemMeta::getDisplayName, name -> {
                final ItemMeta meta = this.modified.display.getItemMeta();
                meta.setDisplayName(ChatColor.RESET + Messaging.parseComponents(name));
                this.modified.display.setItemMeta(meta);
            }));
        }
        
        @ClickHandler(slot = { 4, 4 })
        public void onModifyDisplayItem(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            event.setCancelled(true);
            if (event.getCursor() != null) {
                event.setCurrentItem(event.getCursor());
                this.modified.display = event.getCursor().clone();
            }
            else {
                event.setCurrentItem(null);
                this.modified.display = null;
            }
        }
        
        @MenuSlot(slot = { 5, 4 }, material = Material.TNT, amount = 1, title = "<c>Remove")
        public void onRemove(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.base = null;
            this.ctx.getMenu().transitionBack();
        }
        
        @MenuSlot(slot = { 5, 5 }, material = Material.EMERALD_BLOCK, amount = 1, title = "<a>Save")
        public void onSave(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.base = this.modified;
            this.ctx.getMenu().transitionBack();
        }
    }
    
    public static class NPCShopPage
    {
        @Persist("$key")
        private int index;
        @Persist(keyType = Integer.class, reify = true)
        private final Map<Integer, NPCShopItem> items;
        @Persist
        private String title;
        
        private NPCShopPage() {
            this.items = Maps.newHashMap();
        }
        
        public NPCShopPage(final int page) {
            this.items = Maps.newHashMap();
            this.index = page;
        }
        
        public NPCShopItem getItem(final int idx) {
            return this.items.get(idx);
        }
        
        public void removeItem(final int idx) {
            this.items.remove(idx);
        }
        
        public void setItem(final int idx, final NPCShopItem modified) {
            this.items.put(idx, modified);
        }
    }
    
    @Menu(title = "NPC Shop Page Editor", type = InventoryType.CHEST, dimensions = { 5, 9 })
    public static class NPCShopPageSettings extends InventoryMenuPage
    {
        private MenuContext ctx;
        private final NPCShopPage page;
        
        public NPCShopPageSettings(final NPCShopPage page) {
            this.page = page;
        }
        
        @MenuSlot(slot = { 0, 4 }, material = Material.FEATHER, amount = 1)
        public void editPageTitle(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.getMenu().transition(InputMenus.stringSetter(() -> this.page.title, newTitle -> this.page.title = (newTitle.isEmpty() ? null : newTitle)));
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            ctx.getSlot(4).setDescription("Set page title<br>Currently: " + this.page.title);
        }
        
        @MenuSlot(slot = { 4, 4 }, material = Material.TNT, amount = 1, title = "<c>Remove page")
        public void removePage(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.data().put("removePage", this.page.index);
            this.ctx.getMenu().transitionBack();
        }
    }
    
    @Menu(title = "NPC Shop Editor", type = InventoryType.CHEST, dimensions = { 1, 9 })
    public static class NPCShopSettings extends InventoryMenuPage
    {
        private MenuContext ctx;
        private final NPCShop shop;
        private final ShopTrait trait;
        
        public NPCShopSettings(final ShopTrait trait, final NPCShop shop) {
            this.trait = trait;
            this.shop = shop;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            ctx.getSlot(2).setDescription("<f>Edit shop view permission<br>" + this.shop.getRequiredPermission());
            ctx.getSlot(6).setDescription("<f>Edit shop title<br>" + this.shop.title);
            if (this.trait != null) {
                ctx.getSlot(8).setDescription("<f>Show shop on right click<br>" + this.shop.getName().equals(this.trait.rightClickShop));
            }
        }
        
        @MenuSlot(slot = { 0, 4 }, material = Material.FEATHER, amount = 1, title = "<f>Edit shop items")
        public void onEditItems(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.getMenu().transition(new NPCShopContentsEditor(this.shop));
        }
        
        @MenuSlot(slot = { 0, 2 }, compatMaterial = { "OAK_SIGN", "SIGN" }, amount = 1)
        public void onPermissionChange(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            final InventoryMenu menu = this.ctx.getMenu();
            final NPCShop shop = this.shop;
            Objects.requireNonNull(shop);
            final Supplier<String> initialValue = shop::getRequiredPermission;
            final NPCShop shop2 = this.shop;
            Objects.requireNonNull(shop2);
            menu.transition(InputMenus.stringSetter(initialValue, shop2::setPermission));
        }
        
        @MenuSlot(slot = { 0, 6 }, material = Material.NAME_TAG, amount = 1)
        public void onSetTitle(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.getMenu().transition(InputMenus.stringSetter(() -> this.shop.title, newTitle -> this.shop.title = newTitle));
        }
        
        @MenuSlot(slot = { 0, 0 }, material = Material.BOOK, amount = 1, title = "<f>Edit shop type")
        public void onShopTypeChange(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            this.ctx.getMenu().transition(InputMenus.picker("Edit shop type", chosen -> this.shop.type = chosen.getValue(), InputMenus.Choice.of(ShopType.BUY, Material.DIAMOND, "Players buy items", this.shop.type == ShopType.BUY), InputMenus.Choice.of(ShopType.SELL, Material.EMERALD, "Players sell items", this.shop.type == ShopType.SELL), InputMenus.Choice.of(ShopType.COMMAND, Util.getFallbackMaterial("ENDER_EYE", "ENDER_PEARL"), "Clicks trigger commands only", this.shop.type == ShopType.COMMAND)));
        }
        
        @MenuSlot(slot = { 0, 8 }, compatMaterial = { "COMMAND_BLOCK", "COMMAND" }, amount = 1)
        public void onToggleRightClick(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
            event.setCancelled(true);
            if (this.trait == null) {
                return;
            }
            if (this.shop.getName().equals(this.trait.rightClickShop)) {
                this.trait.rightClickShop = null;
            }
            else {
                this.trait.rightClickShop = this.shop.name;
            }
            this.ctx.getSlot(8).setDescription("<f>Show shop on right click<br>" + this.shop.getName().equals(this.trait.rightClickShop));
        }
    }
    
    @Menu(title = "Shop", type = InventoryType.CHEST, dimensions = { 5, 9 })
    public static class NPCShopViewer extends InventoryMenuPage
    {
        private MenuContext ctx;
        private int currentPage;
        private NPCShopItem lastClickedItem;
        private final Player player;
        private final NPCShop shop;
        
        public NPCShopViewer(final NPCShop shop, final Player player) {
            this.currentPage = 0;
            this.shop = shop;
            this.player = player;
        }
        
        public void changePage(final int newPage) {
            this.currentPage = newPage;
            final NPCShopPage page = this.shop.pages.get(this.currentPage);
            if (page.title != null && !page.title.isEmpty()) {
                Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), () -> this.ctx.setTitle(Placeholders.replace(page.title, (OfflinePlayer)this.player)), 1L);
            }
            for (int i = 0; i < this.ctx.getInventory().getSize(); ++i) {
                this.ctx.getSlot(i).clear();
                final NPCShopItem item = page.getItem(i);
                if (item != null) {
                    this.ctx.getSlot(i).setItemStack(item.getDisplayItem(this.player));
                    this.ctx.getSlot(i).setClickHandler(evt -> {
                        evt.setCancelled(true);
                        item.onClick(this.shop, evt, this.lastClickedItem == item);
                        this.lastClickedItem = item;
                        return;
                    });
                }
            }
            final InventoryMenuSlot prev = this.ctx.getSlot(39);
            final InventoryMenuSlot next = this.ctx.getSlot(41);
            prev.clear();
            if (this.currentPage > 0) {
                prev.setItemStack(new ItemStack(Material.FEATHER, 1), "Previous page (" + this.currentPage + ")");
                prev.setClickHandler(evt -> {
                    evt.setCancelled(true);
                    this.changePage(this.currentPage - 1);
                    return;
                });
            }
            next.clear();
            if (this.currentPage + 1 < this.shop.pages.size()) {
                next.setItemStack(new ItemStack(Material.FEATHER, 1), "Next page (" + (this.currentPage + 1) + ")");
                next.setClickHandler(evt -> {
                    evt.setCancelled(true);
                    this.changePage(this.currentPage + 1);
                });
            }
        }
        
        @Override
        public Inventory createInventory(final String title) {
            return Bukkit.createInventory((InventoryHolder)null, 45, (this.shop.title == null || this.shop.title.isEmpty()) ? "Shop" : Placeholders.replace(this.shop.title, (OfflinePlayer)this.player));
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            this.changePage(this.currentPage);
        }
    }
    
    public enum ShopType
    {
        BUY, 
        COMMAND, 
        SELL;
    }
}
