// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui;

import java.util.Arrays;
import java.util.function.BiConsumer;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.HashSet;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.VersionMatcher;
import org.apache.commons.lang.Validate;
import org.bukkit.event.HandlerList;
import org.geysermc.geyser.api.GeyserApi;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.Collections;
import org.bukkit.inventory.Inventory;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.Set;
import java.util.concurrent.Executor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version.VersionWrapper;

public class AnvilGUI
{
    private static final VersionWrapper WRAPPER;
    private static final ItemStack AIR;
    private final Plugin plugin;
    private final Player player;
    private final Executor mainThreadExecutor;
    private final Object titleComponent;
    private final ItemStack[] initialContents;
    private final boolean preventClose;
    private final boolean geyserCompatibility;
    private final Set<Integer> interactableSlots;
    private final Consumer<StateSnapshot> closeListener;
    private final BiFunction<String, StateSnapshot, ItemStack> renameVisitor;
    private final boolean concurrentClickHandlerExecution;
    private final ClickHandler clickHandler;
    private int containerId;
    private Inventory inventory;
    private final ListenUp listener;
    private boolean open;
    private VersionWrapper.AnvilContainerWrapper container;
    
    private static ItemStack itemNotNull(final ItemStack stack) {
        return (stack == null) ? AnvilGUI.AIR : stack;
    }
    
    private AnvilGUI(final Plugin plugin, final Player player, final Executor mainThreadExecutor, final Object titleComponent, final ItemStack[] initialContents, final boolean preventClose, final boolean geyserCompatibility, final Set<Integer> interactableSlots, final Consumer<StateSnapshot> closeListener, final BiFunction<String, StateSnapshot, ItemStack> renameVisitor, final boolean concurrentClickHandlerExecution, final ClickHandler clickHandler) {
        this.listener = new ListenUp();
        this.plugin = plugin;
        this.player = player;
        this.mainThreadExecutor = mainThreadExecutor;
        this.titleComponent = titleComponent;
        this.initialContents = initialContents;
        this.preventClose = preventClose;
        this.geyserCompatibility = geyserCompatibility;
        this.interactableSlots = Collections.unmodifiableSet((Set<? extends Integer>)interactableSlots);
        this.closeListener = closeListener;
        this.renameVisitor = renameVisitor;
        this.concurrentClickHandlerExecution = concurrentClickHandlerExecution;
        this.clickHandler = clickHandler;
    }
    
    public VersionWrapper.AnvilContainerWrapper getContainer() {
        return this.container;
    }
    
    private void openInventory() {
        Bukkit.getPluginManager().registerEvents((Listener)this.listener, this.plugin);
        this.container = AnvilGUI.WRAPPER.newContainerAnvil(this.player, this.titleComponent);
        if (this.renameVisitor != null) {
            this.container.setRenameVisitor(s -> {
                final StateSnapshot stateSnapshot = fromAnvilGUI(this);
                return (ItemStack)this.renameVisitor.apply(s, stateSnapshot);
            });
        }
        this.inventory = this.container.getBukkitInventory();
        for (int i = 0; i < this.initialContents.length; ++i) {
            this.inventory.setItem(i, this.initialContents[i]);
        }
        this.containerId = AnvilGUI.WRAPPER.getNextContainerId(this.player, this.container);
        AnvilGUI.WRAPPER.handleInventoryCloseEvent(this.player);
        AnvilGUI.WRAPPER.sendPacketOpenWindow(this.player, this.containerId, this.titleComponent);
        AnvilGUI.WRAPPER.setActiveContainer(this.player, this.container);
        AnvilGUI.WRAPPER.setActiveContainerId(this.container, this.containerId);
        AnvilGUI.WRAPPER.addActiveContainerSlotListener(this.container, this.player);
        if (this.geyserCompatibility && this.plugin.getServer().getPluginManager().getPlugin("Geyser-Spigot") != null && this.plugin.getServer().getPluginManager().getPlugin("Geyser-Spigot").isEnabled() && GeyserApi.api().isBedrockPlayer(this.player.getUniqueId())) {
            AnvilGUI.WRAPPER.sendPacketExperienceChange(this.player, 20);
        }
        this.open = true;
    }
    
    public void closeInventory() {
        this.closeInventory(true);
    }
    
    private void closeInventory(final boolean sendClosePacket) {
        if (!this.open) {
            return;
        }
        this.open = false;
        HandlerList.unregisterAll((Listener)this.listener);
        if (sendClosePacket) {
            AnvilGUI.WRAPPER.handleInventoryCloseEvent(this.player);
            AnvilGUI.WRAPPER.setActiveContainerDefault(this.player);
            AnvilGUI.WRAPPER.sendPacketCloseWindow(this.player, this.containerId);
        }
        if (this.geyserCompatibility && this.plugin.getServer().getPluginManager().getPlugin("Geyser-Spigot") != null && this.plugin.getServer().getPluginManager().getPlugin("Geyser-Spigot").isEnabled() && GeyserApi.api().isBedrockPlayer(this.player.getUniqueId())) {
            AnvilGUI.WRAPPER.sendPacketExperienceChange(this.player, this.player.getLevel());
        }
        if (this.closeListener != null) {
            this.closeListener.accept(fromAnvilGUI(this));
        }
    }
    
    public void setTitle(final String literalTitle, final boolean preserveRenameText) {
        Validate.notNull((Object)literalTitle, "literalTitle cannot be null");
        this.setTitle(AnvilGUI.WRAPPER.literalChatComponent(literalTitle), preserveRenameText);
    }
    
    public void setJsonTitle(final String json, final boolean preserveRenameText) {
        Validate.notNull((Object)json, "json cannot be null");
        this.setTitle(AnvilGUI.WRAPPER.jsonChatComponent(json), preserveRenameText);
    }
    
    private void setTitle(final Object title, final boolean preserveRenameText) {
        if (!AnvilGUI.WRAPPER.isCustomTitleSupported()) {
            return;
        }
        final String renameText = this.container.getRenameText();
        AnvilGUI.WRAPPER.sendPacketOpenWindow(this.player, this.containerId, title);
        if (preserveRenameText) {
            this.container.setRenameText((renameText == null) ? "" : renameText);
        }
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    static {
        WRAPPER = new VersionMatcher().match();
        AIR = new ItemStack(Material.AIR);
    }
    
    private class ListenUp implements Listener
    {
        private boolean clickHandlerRunning;
        
        private ListenUp() {
            this.clickHandlerRunning = false;
        }
        
        @EventHandler
        public void onInventoryClick(final InventoryClickEvent event) {
            if (!event.getInventory().equals((Object)AnvilGUI.this.inventory)) {
                return;
            }
            final int rawSlot = event.getRawSlot();
            if (rawSlot == -999) {
                return;
            }
            final Player clicker = (Player)event.getWhoClicked();
            final Inventory clickedInventory = event.getClickedInventory();
            if (clickedInventory != null) {
                if (clickedInventory.equals((Object)clicker.getInventory())) {
                    if (event.getClick().equals((Object)ClickType.DOUBLE_CLICK)) {
                        event.setCancelled(true);
                        return;
                    }
                    if (event.isShiftClick()) {
                        event.setCancelled(true);
                        return;
                    }
                }
                if (event.getCursor() != null && event.getCursor().getType() != Material.AIR && !AnvilGUI.this.interactableSlots.contains(rawSlot) && event.getClickedInventory().equals((Object)AnvilGUI.this.inventory)) {
                    event.setCancelled(true);
                    return;
                }
            }
            if ((rawSlot < 3 && rawSlot >= 0) || event.getAction().equals((Object)InventoryAction.MOVE_TO_OTHER_INVENTORY)) {
                event.setCancelled(!AnvilGUI.this.interactableSlots.contains(rawSlot));
                if (this.clickHandlerRunning && !AnvilGUI.this.concurrentClickHandlerExecution) {
                    return;
                }
                final CompletableFuture<List<ResponseAction>> actionsFuture = AnvilGUI.this.clickHandler.apply(rawSlot, fromAnvilGUI(AnvilGUI.this));
                final Consumer<List<ResponseAction>> actionsConsumer = actions -> {
                    actions.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final ResponseAction action = iterator.next();
                        action.accept(AnvilGUI.this, clicker);
                    }
                    return;
                };
                if (actionsFuture.isDone()) {
                    actionsFuture.thenAccept((Consumer<? super List<ResponseAction>>)actionsConsumer).join();
                }
                else {
                    this.clickHandlerRunning = true;
                    actionsFuture.thenAcceptAsync((Consumer<? super List<ResponseAction>>)actionsConsumer, AnvilGUI.this.mainThreadExecutor).handle((results, exception) -> {
                        if (exception != null) {
                            AnvilGUI.this.plugin.getLogger().log(Level.SEVERE, "An exception occurred in the AnvilGUI clickHandler", exception);
                        }
                        this.clickHandlerRunning = false;
                        return null;
                    });
                }
            }
        }
        
        @EventHandler
        public void onInventoryDrag(final InventoryDragEvent event) {
            if (event.getInventory().equals((Object)AnvilGUI.this.inventory)) {
                for (final int slot : Slot.values()) {
                    if (event.getRawSlots().contains(slot)) {
                        event.setCancelled(!AnvilGUI.this.interactableSlots.contains(slot));
                        break;
                    }
                }
            }
        }
        
        @EventHandler
        public void onInventoryClose(final InventoryCloseEvent event) {
            if (AnvilGUI.this.open && event.getInventory().equals((Object)AnvilGUI.this.inventory)) {
                AnvilGUI.this.closeInventory(false);
                if (AnvilGUI.this.preventClose) {
                    AnvilGUI.this.mainThreadExecutor.execute(() -> {
                        final Object this$0 = AnvilGUI.this;
                        rec$.openInventory();
                    });
                }
            }
        }
    }
    
    public static class Builder
    {
        private Executor mainThreadExecutor;
        private Consumer<StateSnapshot> closeListener;
        private BiFunction<String, StateSnapshot, ItemStack> renameVisitor;
        private boolean concurrentClickHandlerExecution;
        private ClickHandler clickHandler;
        private boolean preventClose;
        private boolean geyserCompatibility;
        private Set<Integer> interactableSlots;
        private Plugin plugin;
        private Object titleComponent;
        private String itemText;
        private ItemStack itemLeft;
        private ItemStack itemRight;
        private ItemStack itemOutput;
        
        public Builder() {
            this.concurrentClickHandlerExecution = false;
            this.preventClose = false;
            this.geyserCompatibility = true;
            this.interactableSlots = Collections.emptySet();
            this.titleComponent = AnvilGUI.WRAPPER.literalChatComponent("Repair & Name");
        }
        
        public Builder mainThreadExecutor(final Executor executor) {
            Validate.notNull((Object)executor, "Executor cannot be null");
            this.mainThreadExecutor = executor;
            return this;
        }
        
        public Builder preventClose() {
            this.preventClose = true;
            return this;
        }
        
        public Builder disableGeyserCompat() {
            this.geyserCompatibility = false;
            return this;
        }
        
        public Builder interactableSlots(final int... slots) {
            final Set<Integer> newValue = new HashSet<Integer>();
            for (final int slot : slots) {
                newValue.add(slot);
            }
            this.interactableSlots = newValue;
            return this;
        }
        
        public Builder onClose(final Consumer<StateSnapshot> closeListener) {
            Validate.notNull((Object)closeListener, "closeListener cannot be null");
            this.closeListener = closeListener;
            return this;
        }
        
        public Builder onRename(final BiFunction<String, StateSnapshot, ItemStack> renameVisitor) {
            Validate.notNull((Object)renameVisitor, "renameVisitor cannot be null");
            this.renameVisitor = renameVisitor;
            return this;
        }
        
        public Builder onClickAsync(final ClickHandler clickHandler) {
            Validate.notNull((Object)clickHandler, "click function cannot be null");
            this.clickHandler = clickHandler;
            return this;
        }
        
        public Builder allowConcurrentClickHandlerExecution() {
            this.concurrentClickHandlerExecution = true;
            return this;
        }
        
        public Builder onClick(final BiFunction<Integer, StateSnapshot, List<ResponseAction>> clickHandler) {
            Validate.notNull((Object)clickHandler, "click function cannot be null");
            this.clickHandler = (ClickHandler)((slot, stateSnapshot) -> CompletableFuture.completedFuture((Object)clickHandler.apply(slot, stateSnapshot)));
            return this;
        }
        
        public Builder plugin(final Plugin plugin) {
            Validate.notNull((Object)plugin, "Plugin cannot be null");
            this.plugin = plugin;
            return this;
        }
        
        public Builder text(final String text) {
            Validate.notNull((Object)text, "Text cannot be null");
            this.itemText = text;
            return this;
        }
        
        public Builder title(final String title) {
            Validate.notNull((Object)title, "title cannot be null");
            this.titleComponent = AnvilGUI.WRAPPER.literalChatComponent(title);
            return this;
        }
        
        public Builder jsonTitle(final String json) {
            Validate.notNull((Object)json, "json cannot be null");
            this.titleComponent = AnvilGUI.WRAPPER.jsonChatComponent(json);
            return this;
        }
        
        public Builder itemLeft(final ItemStack item) {
            Validate.notNull((Object)item, "item cannot be null");
            this.itemLeft = item;
            return this;
        }
        
        public Builder itemRight(final ItemStack item) {
            this.itemRight = item;
            return this;
        }
        
        public Builder itemOutput(final ItemStack item) {
            this.itemOutput = item;
            return this;
        }
        
        public AnvilGUI open(final Player player) {
            Validate.notNull((Object)this.plugin, "Plugin cannot be null");
            Validate.notNull((Object)this.clickHandler, "click handler cannot be null");
            Validate.notNull((Object)player, "Player cannot be null");
            if (this.itemText != null) {
                if (this.itemLeft == null) {
                    this.itemLeft = new ItemStack(Material.PAPER);
                }
                final ItemMeta paperMeta = this.itemLeft.getItemMeta();
                paperMeta.setDisplayName(this.itemText);
                this.itemLeft.setItemMeta(paperMeta);
            }
            if (this.mainThreadExecutor == null) {
                this.mainThreadExecutor = (task -> Bukkit.getScheduler().runTask(this.plugin, task));
            }
            final AnvilGUI anvilGUI = new AnvilGUI(this.plugin, player, this.mainThreadExecutor, this.titleComponent, new ItemStack[] { this.itemLeft, this.itemRight, this.itemOutput }, this.preventClose, this.geyserCompatibility, this.interactableSlots, this.closeListener, this.renameVisitor, this.concurrentClickHandlerExecution, this.clickHandler, null);
            anvilGUI.openInventory();
            return anvilGUI;
        }
    }
    
    @FunctionalInterface
    public interface ResponseAction extends BiConsumer<AnvilGUI, Player>
    {
        default ResponseAction replaceInputText(final String text) {
            Validate.notNull((Object)text, "text cannot be null");
            return (anvilgui, player) -> {
                ItemStack item = anvilgui.getInventory().getItem(2);
                if (item == null) {
                    item = anvilgui.getInventory().getItem(0);
                }
                if (item == null) {
                    throw new IllegalStateException("replaceInputText can only be used if slots OUTPUT or INPUT_LEFT are not empty");
                }
                else {
                    final ItemStack cloned = item.clone();
                    final ItemMeta meta = cloned.getItemMeta();
                    meta.setDisplayName(text);
                    cloned.setItemMeta(meta);
                    anvilgui.getInventory().setItem(0, cloned);
                }
            };
        }
        
        default ResponseAction updateTitle(final String literalTitle, final boolean preserveRenameText) {
            Validate.notNull((Object)literalTitle, "literalTitle cannot be null");
            return (anvilGUI, player) -> anvilGUI.setTitle(literalTitle, preserveRenameText);
        }
        
        default ResponseAction updateJsonTitle(final String json, final boolean preserveRenameText) {
            Validate.notNull((Object)json, "json cannot be null");
            return (anvilGUI, player) -> anvilGUI.setJsonTitle(json, preserveRenameText);
        }
        
        default ResponseAction openInventory(final Inventory otherInventory) {
            Validate.notNull((Object)otherInventory, "otherInventory cannot be null");
            return (anvilgui, player) -> player.openInventory(otherInventory);
        }
        
        default ResponseAction close() {
            return (anvilgui, player) -> anvilgui.closeInventory();
        }
        
        default ResponseAction run(final Runnable runnable) {
            Validate.notNull((Object)runnable, "runnable cannot be null");
            return (anvilgui, player) -> runnable.run();
        }
    }
    
    @Deprecated
    public static class Response
    {
        @Deprecated
        public static List<ResponseAction> close() {
            return Arrays.asList(ResponseAction.close());
        }
        
        @Deprecated
        public static List<ResponseAction> text(final String text) {
            return Arrays.asList(ResponseAction.replaceInputText(text));
        }
        
        @Deprecated
        public static List<ResponseAction> openInventory(final Inventory inventory) {
            return Arrays.asList(ResponseAction.openInventory(inventory));
        }
    }
    
    public static class Slot
    {
        private static final int[] values;
        public static final int INPUT_LEFT = 0;
        public static final int INPUT_RIGHT = 1;
        public static final int OUTPUT = 2;
        
        public static int[] values() {
            return Slot.values;
        }
        
        static {
            values = new int[] { 0, 1, 2 };
        }
    }
    
    public static final class StateSnapshot
    {
        private final VersionWrapper.AnvilContainerWrapper container;
        private final ItemStack leftItem;
        private final ItemStack rightItem;
        private final ItemStack outputItem;
        private final Player player;
        
        private static StateSnapshot fromAnvilGUI(final AnvilGUI anvilGUI) {
            final Inventory inventory = anvilGUI.getInventory();
            return new StateSnapshot(anvilGUI.container, itemNotNull(inventory.getItem(0)).clone(), itemNotNull(inventory.getItem(1)).clone(), itemNotNull(inventory.getItem(2)).clone(), anvilGUI.player);
        }
        
        public StateSnapshot(final VersionWrapper.AnvilContainerWrapper container, final ItemStack leftItem, final ItemStack rightItem, final ItemStack outputItem, final Player player) {
            this.container = container;
            this.leftItem = leftItem;
            this.rightItem = rightItem;
            this.outputItem = outputItem;
            this.player = player;
        }
        
        public VersionWrapper.AnvilContainerWrapper getContainer() {
            return this.container;
        }
        
        public ItemStack getLeftItem() {
            return this.leftItem;
        }
        
        public ItemStack getRightItem() {
            return this.rightItem;
        }
        
        public ItemStack getOutputItem() {
            return this.outputItem;
        }
        
        public Player getPlayer() {
            return this.player;
        }
        
        public String getText() {
            return this.container.getRenameText();
        }
    }
    
    @FunctionalInterface
    public interface ClickHandler extends BiFunction<Integer, StateSnapshot, CompletableFuture<List<ResponseAction>>>
    {
    }
}
