// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.menu;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import java.util.HashSet;
import java.util.Arrays;
import java.util.HashMap;
import me.clip.placeholderapi.util.Msg;
import org.bukkit.command.CommandSender;
import org.bukkit.command.SimpleCommandMap;
import java.lang.reflect.Field;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import com.extendedclip.deluxemenus.DeluxeMenus;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.dupe.MenuItemMarker;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.extendedclip.deluxemenus.utils.StringUtils;
import com.extendedclip.deluxemenus.action.ClickHandler;
import com.extendedclip.deluxemenus.requirement.RequirementList;
import java.util.List;
import org.bukkit.event.inventory.InventoryType;
import java.util.TreeMap;
import org.bukkit.command.CommandMap;
import java.util.Set;
import java.util.Map;
import org.bukkit.command.Command;

public class Menu extends Command
{
    private static final Map<String, Menu> menus;
    private static final Set<MenuHolder> holders;
    private static CommandMap commandMap;
    private final String menuName;
    private final String menuTitle;
    private final int size;
    private final Map<Integer, TreeMap<Integer, MenuItem>> items;
    private InventoryType type;
    private List<String> menuCommands;
    private int updateInterval;
    private RequirementList openRequirements;
    private ClickHandler openHandler;
    private ClickHandler closeHandler;
    private boolean registersCommand;
    private List<String> args;
    private String argUsageMessage;
    
    public Menu(final String menuName, final String menuTitle, final Map<Integer, TreeMap<Integer, MenuItem>> items, final int size, final List<String> menuCommands, final boolean registerCommand, final List<String> args) {
        super((String)menuCommands.get(0));
        this.menuName = menuName;
        this.menuTitle = StringUtils.color(menuTitle);
        this.items = items;
        this.size = size;
        this.menuCommands = menuCommands;
        this.registersCommand = registerCommand;
        this.args = args;
        if (registerCommand) {
            if (menuCommands.size() > 1) {
                this.setAliases((List)menuCommands.subList(1, menuCommands.size()));
            }
            this.addCommand();
        }
        Menu.menus.put(this.menuName, this);
    }
    
    public Menu(final String menuName, final String menuTitle, final Map<Integer, TreeMap<Integer, MenuItem>> items, final int size) {
        super(menuName);
        this.menuName = menuName;
        this.menuTitle = StringUtils.color(menuTitle);
        this.items = items;
        this.size = size;
        Menu.menus.put(this.menuName, this);
    }
    
    public static void unload(final String menu) {
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if (inMenu(p, menu)) {
                closeMenu(p, true);
            }
        }
        final Menu m = getMenu(menu);
        if (m == null) {
            return;
        }
        m.removeCommand();
        Menu.menus.remove(menu);
    }
    
    public static void unload() {
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if (inMenu(p)) {
                closeMenu(p, true);
            }
        }
        if (getAllMenus() != null) {
            for (final Menu menu : getAllMenus()) {
                menu.removeCommand();
            }
        }
        Menu.menus.clear();
        Menu.holders.clear();
    }
    
    public static void unloadForShutdown() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (inMenu(player)) {
                closeMenuForShutdown(player);
            }
        }
        Menu.menus.clear();
    }
    
    public static int getLoadedMenuSize() {
        return Menu.menus.size();
    }
    
    public static Menu getMenu(final Player p) {
        return getOpenMenu(p);
    }
    
    public static Collection<Menu> getAllMenus() {
        return Menu.menus.isEmpty() ? null : Menu.menus.values();
    }
    
    public static Menu getMenu(final String menuName) {
        for (final Map.Entry<String, Menu> e : Menu.menus.entrySet()) {
            if (e.getKey().equalsIgnoreCase(menuName)) {
                return e.getValue();
            }
        }
        return null;
    }
    
    public static Menu getMenuByCommand(final String command) {
        for (final Menu m : Menu.menus.values()) {
            if (m.getMenuCommandUsed(command) != null) {
                return m;
            }
        }
        return null;
    }
    
    public static boolean isMenuCommand(final String command) {
        return getMenuByCommand(command) != null;
    }
    
    public static boolean inMenu(final Player p) {
        return Menu.holders.stream().anyMatch(h -> h.getViewerName().equals(p.getName()));
    }
    
    public static boolean inMenu(final Player p, final String menu) {
        return Menu.holders.stream().anyMatch(h -> h.getMenuName().equals(menu) && h.getViewerName().equals(p.getName()));
    }
    
    public static MenuHolder getMenuHolder(final Player p) {
        return Menu.holders.stream().filter(h -> h.getViewerName().equals(p.getName())).findFirst().orElse(null);
    }
    
    public static Menu getOpenMenu(final Player p) {
        final MenuHolder h = getMenuHolder(p);
        return (h == null) ? null : h.getMenu();
    }
    
    public static void cleanInventory(final Player player, @NotNull final MenuItemMarker marker) {
        if (player == null) {
            return;
        }
        for (final ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack != null) {
                if (marker.isMarked(itemStack)) {
                    DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "Found a DeluxeMenus item in a player's inventory. Removing it.");
                    player.getInventory().remove(itemStack);
                }
            }
        }
        player.updateInventory();
    }
    
    public static void closeMenu(final Player p, final boolean close, final boolean executeCloseActions) {
        final MenuHolder holder = getMenuHolder(p);
        if (holder == null) {
            return;
        }
        holder.stopPlaceholderUpdate();
        if (executeCloseActions && holder.getMenu().getCloseHandler() != null) {
            holder.getMenu().getCloseHandler().onClick(holder);
        }
        if (close) {
            Bukkit.getScheduler().runTask((Plugin)DeluxeMenus.getInstance(), () -> {
                p.closeInventory();
                cleanInventory(p, DeluxeMenus.getInstance().getMenuItemMarker());
                return;
            });
        }
        Menu.holders.remove(holder);
    }
    
    public static void closeMenuForShutdown(final Player p) {
        final MenuHolder holder = getMenuHolder(p);
        if (holder == null) {
            return;
        }
        holder.stopPlaceholderUpdate();
        p.closeInventory();
        cleanInventory(p, DeluxeMenus.getInstance().getMenuItemMarker());
    }
    
    public static void closeMenu(final Player p, final boolean close) {
        closeMenu(p, close, false);
    }
    
    private void addCommand() {
        if (Menu.commandMap == null) {
            try {
                final Field f = Bukkit.getServer().getClass().getDeclaredField("commandMap");
                f.setAccessible(true);
                Menu.commandMap = (CommandMap)f.get(Bukkit.getServer());
            }
            catch (final Exception e) {
                e.printStackTrace();
                return;
            }
        }
        final boolean registered = Menu.commandMap.register("DeluxeMenus", (Command)this);
        if (registered) {
            DeluxeMenus.debug(DebugLevel.LOW, Level.INFO, "Registered command: " + this.getName() + " for menu: " + this.getMenuName());
        }
    }
    
    private void removeCommand() {
        if (Menu.commandMap != null && this.registersCommand()) {
            try {
                final Field cMap = Bukkit.getServer().getClass().getDeclaredField("commandMap");
                cMap.setAccessible(true);
                final Field knownCommands = SimpleCommandMap.class.getDeclaredField("knownCommands");
                knownCommands.setAccessible(true);
                ((Map)knownCommands.get(cMap.get(Bukkit.getServer()))).remove(this.getName());
                final boolean unregistered = this.unregister((CommandMap)cMap.get(Bukkit.getServer()));
                this.unregister(Menu.commandMap);
                if (unregistered) {
                    DeluxeMenus.debug(DebugLevel.HIGH, Level.INFO, "Successfully unregistered command: " + this.getName());
                }
                else {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to unregister command: " + this.getName());
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public boolean execute(final CommandSender sender, final String commandLabel, final String[] typedArgs) {
        if (!(sender instanceof Player)) {
            Msg.msg(sender, new String[] { "Menus can only be opened by players!" });
            return true;
        }
        Map<String, String> argMap = null;
        if (this.args != null) {
            if (typedArgs.length < this.args.size()) {
                if (this.argUsageMessage != null) {
                    Msg.msg(sender, new String[] { this.argUsageMessage });
                }
                return true;
            }
            argMap = new HashMap<String, String>();
            int index = 0;
            for (final String arg : this.args) {
                if (index + 1 == this.args.size()) {
                    final String last = String.join(" ", Arrays.asList(typedArgs).subList(index, typedArgs.length));
                    argMap.put(arg, last);
                }
                else {
                    argMap.put(arg, typedArgs[index]);
                }
                ++index;
            }
        }
        final Player player = (Player)sender;
        this.openMenu(player, argMap, null);
        return true;
    }
    
    private boolean hasOpenBypassPerm(final Player viewer) {
        return viewer.hasPermission("deluxemenus.openrequirement.bypass." + this.menuName) || viewer.hasPermission("deluxemenus.openrequirement.bypass.*");
    }
    
    private boolean handleOpenRequirements(final MenuHolder holder) {
        if (this.openRequirements == null || this.openRequirements.getRequirements() == null) {
            return true;
        }
        if (holder.getViewer() != null && this.hasOpenBypassPerm(holder.getViewer())) {
            return true;
        }
        if (!this.openRequirements.evaluate(holder)) {
            if (this.openRequirements.getDenyHandler() != null) {
                this.openRequirements.getDenyHandler().onClick(holder);
            }
            return false;
        }
        return true;
    }
    
    public void openMenu(final Player viewer) {
        this.openMenu(viewer, null, null);
    }
    
    public void openMenu(final Player viewer, final Map<String, String> args, final Player placeholderPlayer) {
        if (this.menuTitle == null || this.items == null || this.items.size() <= 0) {
            return;
        }
        final MenuHolder holder = new MenuHolder(viewer);
        if (placeholderPlayer != null) {
            holder.setPlaceholderPlayer(placeholderPlayer);
        }
        holder.setTypedArgs(args);
        if (!this.handleOpenRequirements(holder)) {
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)DeluxeMenus.getInstance(), () -> {
            final Set<MenuItem> activeItems = new HashSet<MenuItem>();
            this.items.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<Integer, TreeMap<Integer, MenuItem>> entry = iterator.next();
                entry.getValue().values().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final MenuItem item = iterator2.next();
                    final int slot = item.getSlot();
                    if (slot >= this.size) {
                        DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Item set to slot " + slot + " for menu: " + this.menuName + " exceeds the inventory size!", "This item will not be added to the menu!");
                    }
                    else if (item.hasViewRequirement()) {
                        if (item.getViewRequirements().evaluate(holder)) {
                            activeItems.add(item);
                            break;
                        }
                        else {
                            continue;
                        }
                    }
                    else {
                        activeItems.add(item);
                        break;
                    }
                }
            }
            if (!activeItems.isEmpty()) {
                holder.setMenuName(this.menuName);
                holder.setActiveItems(activeItems);
                if (this.openHandler != null) {
                    this.openHandler.onClick(holder);
                }
                final String title = StringUtils.color(holder.setPlaceholders(this.menuTitle));
                Inventory inventory;
                if (this.type != null) {
                    inventory = Bukkit.createInventory((InventoryHolder)holder, this.type, title);
                }
                else {
                    inventory = Bukkit.createInventory((InventoryHolder)holder, this.size, title);
                }
                holder.setInventory(inventory);
                boolean update = false;
                activeItems.iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final MenuItem item2 = iterator3.next();
                    final ItemStack iStack = item2.getItemStack(holder);
                    if (iStack == null) {
                        continue;
                    }
                    else {
                        final ItemStack iStack2 = DeluxeMenus.getInstance().getMenuItemMarker().mark(iStack);
                        final int slot2 = item2.getSlot();
                        if (slot2 >= this.size) {
                            DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Item set to slot " + slot2 + " for menu: " + this.menuName + " exceeds the inventory size!", "This item will not be added to the menu!");
                        }
                        else {
                            if (item2.updatePlaceholders()) {
                                update = true;
                            }
                            inventory.setItem(item2.getSlot(), iStack2);
                        }
                    }
                }
                final boolean updatePlaceholders = update;
                Bukkit.getScheduler().runTask((Plugin)DeluxeMenus.getInstance(), () -> {
                    if (inMenu(holder.getViewer())) {
                        closeMenu(holder.getViewer(), false);
                    }
                    viewer.openInventory(inventory);
                    Menu.holders.add(holder);
                    if (updatePlaceholders) {
                        holder.startUpdatePlaceholdersTask();
                    }
                });
            }
        });
    }
    
    public String getMenuTitle() {
        return this.menuTitle;
    }
    
    public String getMenuName() {
        return this.menuName;
    }
    
    public List<String> getMenuCommands() {
        return this.menuCommands;
    }
    
    public Map<Integer, TreeMap<Integer, MenuItem>> getMenuItems() {
        return this.items;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public int getUpdateInterval() {
        return (this.updateInterval >= 1) ? this.updateInterval : 10;
    }
    
    public void setUpdateInterval(final int updateInterval) {
        this.updateInterval = updateInterval;
    }
    
    public String getMenuCommandUsed(final String command) {
        if (this.getMenuCommands() == null) {
            return null;
        }
        for (final String c : this.getMenuCommands()) {
            if (command.equalsIgnoreCase(c)) {
                return c;
            }
        }
        return null;
    }
    
    public RequirementList getOpenRequirements() {
        return this.openRequirements;
    }
    
    public void setOpenRequirements(final RequirementList openRequirements) {
        this.openRequirements = openRequirements;
    }
    
    public InventoryType getInventoryType() {
        return this.type;
    }
    
    public void setInventoryType(final InventoryType type) {
        this.type = type;
    }
    
    public ClickHandler getOpenHandler() {
        return this.openHandler;
    }
    
    public void setOpenHandler(final ClickHandler openHandler) {
        this.openHandler = openHandler;
    }
    
    public ClickHandler getCloseHandler() {
        return this.closeHandler;
    }
    
    public void setCloseHandler(final ClickHandler closeHandler) {
        this.closeHandler = closeHandler;
    }
    
    public boolean registersCommand() {
        return this.registersCommand;
    }
    
    public String getArgUsageMessage() {
        return this.argUsageMessage;
    }
    
    public void setArgUsageMessage(final String argUsageMessage) {
        this.argUsageMessage = argUsageMessage;
    }
    
    static {
        menus = new HashMap<String, Menu>();
        holders = new HashSet<MenuHolder>();
        Menu.commandMap = null;
    }
}
