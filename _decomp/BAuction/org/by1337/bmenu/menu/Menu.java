// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import org.by1337.blib.command.argument.ArgumentString;
import org.by1337.blib.command.argument.ArgumentFloat;
import org.by1337.blib.command.argument.ArgumentEnumValue;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentStrings;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.by1337.bauction.action.BuyItemProcess;
import org.by1337.bauction.action.TakeItemProcess;
import org.by1337.bauction.action.TakeUnsoldItemProcess;
import org.by1337.bauction.api.util.UniqueName;
import org.by1337.bauction.util.id.CUniqueName;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.bauction.Main;
import org.by1337.bauction.action.BuyItemCountProcess;
import org.by1337.bauction.menu.SelectCountMenu;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.NBT;
import org.by1337.blib.nbt.NBTParser;
import org.by1337.blib.nbt.impl.ListNBT;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import java.util.Locale;
import org.by1337.blib.command.CommandException;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collection;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bmenu.BMenuApi;
import java.util.HashMap;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.Map;
import org.by1337.blib.command.Command;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.requirement.Requirements;
import java.util.List;

public abstract class Menu extends AsyncClickListener
{
    protected final List<MenuItemBuilder> items;
    protected List<MenuItem> customItems;
    private List<MenuItem> currentItems;
    protected final String title;
    protected final int size;
    protected Requirements openRequirements;
    @Nullable
    protected final Menu previousMenu;
    protected static final Command<Menu> commands;
    protected List<String> openCommands;
    protected final MenuSetting setting;
    protected final MenuLoader menuLoader;
    @Nullable
    protected MenuItem lastClickedItem;
    protected final Map<Integer, MenuItem> matrix;
    
    public Menu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        this(setting, player, previousMenu, true, menuLoader);
    }
    
    public Menu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final boolean async, final MenuLoader menuLoader) {
        super(player, async);
        this.customItems = new ArrayList<MenuItem>();
        this.currentItems = new ArrayList<MenuItem>();
        this.openCommands = new ArrayList<String>();
        this.matrix = new HashMap<Integer, MenuItem>();
        this.setting = setting;
        this.openCommands = setting.getOpenCommands();
        this.openRequirements = setting.getViewRequirement();
        this.items = setting.getItems();
        this.title = setting.getTitle();
        this.size = setting.getSize();
        this.previousMenu = previousMenu;
        this.menuLoader = menuLoader;
        this.registerPlaceholder("{has-back-menu}", () -> String.valueOf(previousMenu != null));
    }
    
    public void open() {
        if (this.inventory == null) {
            this.createInventory(this.size, BMenuApi.getMessage().componentBuilder(this.replace(this.title)), this.setting.getType());
        }
        AsyncClickListener.syncUtil(() -> {
            if (this.openRequirements != null && !this.openRequirements.check((Placeholderable)this, this.viewer)) {
                final ArrayList<String> list = new ArrayList<String>((Collection<? extends String>)this.openRequirements.getDenyCommands());
                list.replaceAll(this::replace);
                this.runCommands(list);
            }
            else {
                if (!this.openCommands.isEmpty()) {
                    this.runCommands(this.openCommands);
                }
                this.viewer.openInventory(this.inventory);
                this.generate0();
            }
        });
    }
    
    protected abstract void generate();
    
    private void generate0() {
        this.inventory.clear();
        this.currentItems.clear();
        this.matrix.clear();
        this.generate();
        this.setItems(this.currentItems = new ArrayList<MenuItem>((Collection<? extends MenuItem>)this.items.stream().map(m -> m.build(this)).filter(Objects::nonNull).toList()));
        this.setItems(this.customItems);
        this.sendFakeTitle(this.replace(this.title));
    }
    
    public void refresh() {
        this.generate0();
    }
    
    protected void setItems(final List<MenuItem> list) {
        for (final MenuItem menuItem : list) {
            for (final int slot : menuItem.getSlots()) {
                final ItemStack item = menuItem.getItemStack();
                this.inventory.setItem(slot, item);
                this.matrix.put(slot, menuItem);
            }
        }
    }
    
    protected abstract boolean runCommand(final String[] cmd) throws CommandException;
    
    public void runCommands(final List<String> commands) {
        for (final String command : commands) {
            final String[] args = this.replace(command).split(" ");
            args[0] = args[0].toUpperCase(Locale.ENGLISH);
            try {
                if (this.runCommand(args)) {
                    continue;
                }
                Menu.commands.process((Object)this, args);
            }
            catch (final CommandException e) {
                BMenuApi.getMessage().error((Throwable)e);
            }
        }
    }
    
    @Override
    protected void onClick(final InventoryDragEvent e) {
    }
    
    public void onClick(final InventoryClickEvent e) {
        if (e.getCurrentItem() == null || e.getCurrentItem().getItemMeta() == null) {
            return;
        }
        if (!this.inventory.equals(e.getClickedInventory())) {
            return;
        }
        final MenuItem menuItem = this.matrix.get(e.getSlot());
        if ((this.lastClickedItem = menuItem) == null) {
            this.inventory.clear();
            this.generate0();
            return;
        }
        this.runCommands(menuItem.getCommands(e, this.viewer));
    }
    
    public void onClose(final InventoryCloseEvent e) {
    }
    
    @Nullable
    protected MenuItem findItemInSlot(final int slot) {
        final MenuItem item = this.findItemInSlot(slot, this.customItems);
        return (item == null) ? this.findItemInSlot(slot, this.currentItems) : item;
    }
    
    @Nullable
    protected MenuItem findItemInSlot(final int slot, final List<MenuItem> list) {
        for (final MenuItem item : list) {
            for (final int itemSlot : item.getSlots()) {
                if (itemSlot == slot) {
                    return item;
                }
            }
        }
        return null;
    }
    
    @Override
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public Player getPlayer() {
        return this.viewer;
    }
    
    public void reopen() {
        if (this.getPlayer() == null || !this.getPlayer().isOnline()) {
            throw new IllegalArgumentException();
        }
        AsyncClickListener.syncUtil(() -> {
            this.reRegister();
            if (!this.viewer.getOpenInventory().getTopInventory().equals(this.inventory)) {
                this.viewer.openInventory(this.getInventory());
            }
            this.generate0();
        });
    }
    
    @Nullable
    public Menu getPreviousMenu() {
        return this.previousMenu;
    }
    
    public String replace(final String string) {
        return super.replace(BMenuApi.getMessage().setPlaceholders((OfflinePlayer)this.viewer, string));
    }
    
    public void back() {
        this.getPreviousMenu().reopen();
    }
    
    protected List<MenuItem> getCurrentItems() {
        return this.currentItems;
    }
    
    @Nullable
    public MenuItem getLastClickedItem() {
        return this.lastClickedItem;
    }
    
    private static void runIn(final String rawNBT, final Menu menu) {
        if (rawNBT != null) {
            try {
                final ListNBT listNBT = (ListNBT)NBTParser.parseList(rawNBT);
                final List<String> list = new ArrayList<String>();
                for (final NBT nbt : listNBT) {
                    if (!(nbt instanceof StringNBT)) {
                        throw new IllegalArgumentException(String.format("Input: '%s' expected StringNBT", nbt));
                    }
                    final StringNBT stringNBT = (StringNBT)nbt;
                    list.add(stringNBT.getValue());
                }
                menu.runCommands(list);
            }
            catch (final Throwable t) {
                BMenuApi.getMessage().error("Failed to parse commands \"%s\"", t, new Object[] { Menu.commands });
            }
        }
    }
    
    static {
        (commands = new Command("cmd")).addSubCommand(new Command("[CONSOLE]").argument((Argument)new ArgumentStrings("cmd")).executor((v, args) -> {
            final String cmd = (String)args.getOrThrow((Object)"cmd");
            AsyncClickListener.syncUtil(() -> Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd));
        }));
        Menu.commands.addSubCommand(new Command("[PLAYER]").argument((Argument)new ArgumentStrings("cmd")).executor((v, args) -> {
            final String cmd = (String)args.getOrThrow((Object)"cmd");
            AsyncClickListener.syncUtil(() -> Objects.requireNonNull(v.viewer, "player is null!").performCommand(cmd));
        }));
        Menu.commands.addSubCommand(new Command("[SOUND]").argument((Argument)new ArgumentEnumValue("sound", (Class)Sound.class)).argument((Argument)new ArgumentFloat("volume")).argument((Argument)new ArgumentFloat("pitch")).executor((v, args) -> {
            final float volume = (float)args.getOrDefault((Object)"volume", (Object)1.0f);
            final float pitch = (float)args.getOrDefault((Object)"pitch", (Object)1.0f);
            final Sound sound = (Sound)args.getOrThrow((Object)"sound");
            BMenuApi.getMessage().sendSound((Player)Objects.requireNonNull(v.viewer, "player is null!"), sound, volume, pitch);
        }));
        Menu.commands.addSubCommand(new Command("[CLOSE]").executor((v, args) -> AsyncClickListener.syncUtil(() -> Objects.requireNonNull(v.viewer, "player is null!").closeInventory())));
        Menu.commands.addSubCommand(new Command("[BACK_OR_CLOSE]").argument((Argument)new ArgumentStrings("commands")).executor((v, args) -> AsyncClickListener.syncUtil(() -> {
            if (v.previousMenu != null) {
                v.previousMenu.reopen();
                runIn((String)args.get((Object)"commands"), v.previousMenu);
            }
            else {
                Objects.requireNonNull(v.viewer, "player is null!").closeInventory();
            }
        })));
        Menu.commands.addSubCommand(new Command("[BACK_TO_OR_CLOSE]").argument((Argument)new ArgumentString("id")).argument((Argument)new ArgumentStrings("commands")).executor((v, args) -> {
            final String id = (String)args.getOrThrow((Object)"id", "Use: [BACK_TO_OR_CLOSE] <id>");
            AsyncClickListener.syncUtil(() -> {
                Menu m;
                for (m = v.previousMenu; m != null && !m.setting.getId().getName().equals(id); m = m.previousMenu) {}
                if (m != null) {
                    m.reopen();
                    runIn((String)args.get((Object)"commands"), m);
                }
                else {
                    Objects.requireNonNull(v.viewer, "player is null!").closeInventory();
                }
            });
        }));
        Menu.commands.addSubCommand(new Command("[BACK]").argument((Argument)new ArgumentStrings("commands")).executor((v, args) -> {
            final Menu m = Objects.requireNonNull(v.previousMenu, "does not have a previous menu!");
            m.reopen();
            runIn((String)args.get((Object)"commands"), m);
        }));
        Menu.commands.addSubCommand(new Command("[REFRESH]").executor((v, args) -> v.refresh()));
        Menu.commands.addSubCommand(new Command("[MESSAGE]").argument((Argument)new ArgumentStrings("msg")).executor((v, args) -> {
            final String cmd = (String)args.getOrThrow((Object)"msg");
            BMenuApi.getMessage().sendMsg((CommandSender)v.viewer, cmd);
        }));
        Menu.commands.addSubCommand(new Command("[OPEN_MENU]").argument((Argument)new ArgumentString("menu")).argument((Argument)new ArgumentStrings("commands")).executor((v, args) -> {
            final String menu = (String)args.getOrThrow((Object)"menu", "User [OPEN_MENU] <menu id>");
            final MenuSetting settings = v.menuLoader.getMenu(menu);
            if (settings == null) {
                throw new CommandException("Unknown menu %s", new Object[] { menu });
            }
            final Menu m = settings.create(v.viewer, v);
            m.open();
            runIn((String)args.get((Object)"commands"), m);
        }));
        Menu.commands.addSubCommand(new Command("[BUY_ITEM_FULL]").argument((Argument)new ArgumentString("id")).executor((v, args) -> {
            BuyItemProcess buyItemProcess;
            if (args.containsKey((Object)"id")) {
                final CUniqueName uniqueName = new CUniqueName((String)args.get((Object)"id"));
                buyItemProcess = new BuyItemProcess(v, Main.getStorage().getUserOrCreate(v.viewer), Main.getStorage().getSellItem(uniqueName));
            }
            else {
                buyItemProcess = new BuyItemProcess(v);
            }
            buyItemProcess.run();
        }));
        Menu.commands.addSubCommand(new Command("[TAKE_ITEM]").argument((Argument)new ArgumentString("id")).executor((v, args) -> {
            TakeItemProcess takeItemProcess;
            if (args.containsKey((Object)"id")) {
                final CUniqueName uniqueName = new CUniqueName((String)args.get((Object)"id"));
                takeItemProcess = new TakeItemProcess(v, Main.getStorage().getUserOrCreate(v.viewer), Main.getStorage().getSellItem(uniqueName));
            }
            else {
                takeItemProcess = new TakeItemProcess(v);
            }
            takeItemProcess.run();
        }));
        Menu.commands.addSubCommand(new Command("[TAKE_UNSOLD_ITEM]").argument((Argument)new ArgumentString("id")).executor((v, args) -> {
            TakeUnsoldItemProcess takeUnsoldItemProcess;
            if (args.containsKey((Object)"id")) {
                final CUniqueName uniqueName = new CUniqueName((String)args.get((Object)"id"));
                takeUnsoldItemProcess = new TakeUnsoldItemProcess(v, Main.getStorage().getUserOrCreate(v.viewer), Main.getStorage().getUnsoldItem(uniqueName));
            }
            else {
                takeUnsoldItemProcess = new TakeUnsoldItemProcess(v);
            }
            takeUnsoldItemProcess.run();
        }));
        Menu.commands.addSubCommand(new Command("[REMOVE_SELL_ITEM]").argument((Argument)new ArgumentString("id")).executor((v, args) -> {
            SellItem sellItem = null;
            Label_0125: {
                if (!args.containsKey((Object)"id")) {
                    if (v.lastClickedItem != null) {
                        final Object patt16423$temp = v.lastClickedItem.getData();
                        if (patt16423$temp instanceof final SellItem sellItem) {
                            final SellItem s = sellItem = sellItem;
                            break Label_0125;
                        }
                    }
                    Main.getMessage().error("[REMOVE_SELL_ITEM] The command does not specify an id which means that I will expect the item clicked by the player to be a SellItem! Last click %s", new Object[] { v.lastClickedItem });
                    return;
                }
                final CUniqueName uniqueName = new CUniqueName((String)args.get((Object)"id"));
                sellItem = Main.getStorage().getSellItem(uniqueName);
                if (sellItem == null) {
                    Main.getMessage().error("Unknown sell item %s!", new Object[] { args.get((Object)"id") });
                    return;
                }
            }
            Main.getStorage().removeSellItem(sellItem.getUniqueName());
            v.refresh();
        }));
        Menu.commands.addSubCommand(new Command("[BUY_COUNT]").executor((v, args) -> {
            Menu menu;
            for (menu = v; !(menu instanceof SelectCountMenu) && menu != null; menu = menu.previousMenu) {}
            if (menu instanceof final SelectCountMenu selectCountMenu) {
                final int count = selectCountMenu.getCount();
                final SellItem sellItem = selectCountMenu.getSellItem();
                final BuyItemCountProcess buyItemCount = new BuyItemCountProcess(selectCountMenu, sellItem, count);
                buyItemCount.run();
            }
            else {
                Main.getMessage().error("The [BUY_COUNT] command can only be called from selectCount selectCount! It is allowed to open other menus on top of selectCount");
            }
        }));
    }
}
