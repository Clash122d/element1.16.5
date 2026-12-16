// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu;

import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import me.lucko.helper.Events;
import me.lucko.helper.metadata.MetadataMap;
import me.lucko.helper.metadata.Metadata;
import me.lucko.helper.Schedulers;
import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import java.util.Optional;
import java.util.Iterator;
import javax.annotation.Nonnull;
import java.util.HashMap;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import me.lucko.helper.text.Text;
import java.util.Objects;
import com.google.common.base.Preconditions;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import javax.annotation.Nullable;
import java.util.function.Function;
import java.util.Map;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import me.lucko.helper.metadata.MetadataKey;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.terminable.TerminableConsumer;

@NonnullByDefault
public abstract class Gui implements TerminableConsumer
{
    public static final MetadataKey<Gui> OPEN_GUI_KEY;
    private final Player player;
    private final Inventory inventory;
    private final String initialTitle;
    private final Map<Integer, SimpleSlot> slots;
    private boolean firstDraw;
    @Nullable
    private Function<Player, Gui> fallbackGui;
    private final CompositeTerminable compositeTerminable;
    private boolean valid;
    private boolean invalidated;
    
    public static int getMenuSize(final int count) {
        Preconditions.checkArgument(count >= 0, (Object)"count < 0");
        return getMenuSize(count, 9);
    }
    
    public static int getMenuSize(final int count, final int itemsPerLine) {
        Preconditions.checkArgument(itemsPerLine >= 1, (Object)"itemsPerLine < 1");
        return count / itemsPerLine + ((count % itemsPerLine != 0) ? 1 : 0);
    }
    
    public Gui(final Player player, final int lines, final String title) {
        this.firstDraw = true;
        this.fallbackGui = null;
        this.compositeTerminable = CompositeTerminable.create();
        this.valid = false;
        this.invalidated = false;
        this.player = Objects.requireNonNull(player, "player");
        this.initialTitle = Text.colorize(Objects.requireNonNull(title, "title"));
        this.inventory = Bukkit.createInventory((InventoryHolder)player, lines * 9, this.initialTitle);
        this.slots = new HashMap<Integer, SimpleSlot>();
    }
    
    public abstract void redraw();
    
    public Player getPlayer() {
        return this.player;
    }
    
    public Inventory getHandle() {
        return this.inventory;
    }
    
    public String getInitialTitle() {
        return this.initialTitle;
    }
    
    @Nullable
    public Function<Player, Gui> getFallbackGui() {
        return this.fallbackGui;
    }
    
    public void setFallbackGui(@Nullable final Function<Player, Gui> fallbackGui) {
        this.fallbackGui = fallbackGui;
    }
    
    @Nonnull
    @Override
    public <T extends AutoCloseable> T bind(@Nonnull final T terminable) {
        return this.compositeTerminable.bind(terminable);
    }
    
    public boolean isFirstDraw() {
        return this.firstDraw;
    }
    
    public Slot getSlot(final int slot) {
        if (slot < 0 || slot >= this.inventory.getSize()) {
            throw new IllegalArgumentException("Invalid slot id: " + slot);
        }
        if (this.invalidated) {
            return new DummySlot(this, slot);
        }
        return this.slots.computeIfAbsent(slot, i -> new SimpleSlot(this, i));
    }
    
    public void setItem(final int slot, final Item item) {
        this.getSlot(slot).applyFromItem(item);
    }
    
    public void setItems(final Item item, final int... slots) {
        Objects.requireNonNull(item, "item");
        for (final int slot : slots) {
            this.setItem(slot, item);
        }
    }
    
    public void setItems(final Iterable<Integer> slots, final Item item) {
        Objects.requireNonNull(item, "item");
        Objects.requireNonNull(slots, "slots");
        for (final int slot : slots) {
            this.setItem(slot, item);
        }
    }
    
    public int getFirstEmpty() {
        final int ret = this.inventory.firstEmpty();
        if (ret < 0) {
            throw new IndexOutOfBoundsException("no empty slots");
        }
        return ret;
    }
    
    public Optional<Slot> getFirstEmptySlot() {
        final int ret = this.inventory.firstEmpty();
        if (ret < 0) {
            return Optional.empty();
        }
        return Optional.of(this.getSlot(ret));
    }
    
    public void addItem(final Item item) {
        Objects.requireNonNull(item, "item");
        this.getFirstEmptySlot().ifPresent(s -> s.applyFromItem(item));
    }
    
    public void addItems(final Iterable<Item> items) {
        Objects.requireNonNull(items, "items");
        for (final Item item : items) {
            this.addItem(item);
        }
    }
    
    public void fillWith(final Item item) {
        Objects.requireNonNull(item, "item");
        for (int i = 0; i < this.inventory.getSize(); ++i) {
            this.setItem(i, item);
        }
    }
    
    public void removeItem(final int slot) {
        this.getSlot(slot).clear();
    }
    
    public void removeItems(final int... slots) {
        for (final int slot : slots) {
            this.removeItem(slot);
        }
    }
    
    public void removeItems(final Iterable<Integer> slots) {
        Objects.requireNonNull(slots, "slots");
        for (final int slot : slots) {
            this.removeItem(slot);
        }
    }
    
    public void clearItems() {
        this.inventory.clear();
        this.slots.values().forEach(Slot::clearBindings);
    }
    
    public void open() {
        if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_16)) {
            Schedulers.sync().runLater(() -> {
                if (!(!this.player.isOnline())) {
                    this.handleOpen();
                }
            }, 1L);
        }
        else {
            this.handleOpen();
        }
    }
    
    private void handleOpen() {
        if (this.valid) {
            throw new IllegalStateException("Gui is already opened.");
        }
        this.firstDraw = true;
        this.invalidated = false;
        try {
            this.redraw();
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.invalidate();
            return;
        }
        this.firstDraw = false;
        this.startListening();
        this.player.openInventory(this.inventory);
        Metadata.provideForPlayer(this.player).put(Gui.OPEN_GUI_KEY, this);
        this.valid = true;
    }
    
    public void close() {
        this.player.closeInventory();
    }
    
    private void invalidate() {
        this.valid = false;
        this.invalidated = true;
        final MetadataMap metadataMap = Metadata.provideForPlayer(this.player);
        final Gui existing = metadataMap.getOrNull(Gui.OPEN_GUI_KEY);
        if (existing == this) {
            metadataMap.remove(Gui.OPEN_GUI_KEY);
        }
        this.compositeTerminable.closeAndReportException();
        this.clearItems();
    }
    
    public boolean isValid() {
        return this.valid;
    }
    
    private void startListening() {
        Events.merge(Player.class).bindEvent(PlayerDeathEvent.class, PlayerDeathEvent::getEntity).bindEvent(PlayerQuitEvent.class, PlayerEvent::getPlayer).bindEvent(PlayerChangedWorldEvent.class, PlayerEvent::getPlayer).bindEvent(PlayerTeleportEvent.class, PlayerEvent::getPlayer).filter(p -> p.equals(this.player)).filter(p -> this.isValid()).handler(p -> this.invalidate()).bindWith(this);
        Events.subscribe(InventoryDragEvent.class).filter(e -> e.getInventory().getHolder() != null).filter(e -> e.getInventory().getHolder().equals(this.player)).handler(e -> {
            e.setCancelled(true);
            if (!this.isValid()) {
                this.close();
            }
            return;
        }).bindWith(this);
        Events.subscribe(InventoryClickEvent.class).filter(e -> e.getInventory().getHolder() != null).filter(e -> e.getInventory().getHolder().equals(this.player)).handler(e -> {
            e.setCancelled(true);
            if (!this.isValid()) {
                this.close();
                return;
            }
            else if (!e.getInventory().equals(this.inventory)) {
                return;
            }
            else {
                final int slotId = e.getRawSlot();
                if (slotId != e.getSlot()) {
                    return;
                }
                else {
                    final SimpleSlot slot = this.slots.get(slotId);
                    if (slot != null) {
                        slot.handle(e);
                    }
                    return;
                }
            }
        }).bindWith(this);
        Events.subscribe(InventoryOpenEvent.class).filter(e -> e.getPlayer().equals(this.player)).filter(e -> !e.getInventory().equals(this.inventory)).filter(e -> this.isValid()).handler(e -> this.invalidate()).bindWith(this);
        Events.subscribe(InventoryCloseEvent.class).filter(e -> e.getPlayer().equals(this.player)).filter(e -> this.isValid()).handler(e -> {
            this.invalidate();
            if (!(!e.getInventory().equals(this.inventory))) {
                final Function<Player, Gui> fallback = this.fallbackGui;
                if (fallback != null) {
                    Schedulers.sync().runLater(() -> {
                        if (!(!this.player.isOnline())) {
                            final Gui fallbackGui = fallback.apply(this.player);
                            if (fallbackGui == null) {
                                new IllegalStateException("Fallback function " + fallback + " returned null");
                                throw;
                            }
                            else if (fallbackGui.valid) {
                                new IllegalStateException("Fallback function " + fallback + " produced a GUI " + fallbackGui + " which is already open");
                                throw;
                            }
                            else {
                                fallbackGui.open();
                            }
                        }
                    }, 1L);
                }
            }
        }).bindWith(this);
    }
    
    static {
        OPEN_GUI_KEY = MetadataKey.create("open-gui", Gui.class);
    }
}
