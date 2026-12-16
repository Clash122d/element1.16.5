// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import org.by1337.blib.BLib;
import org.by1337.bauction.Main;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
import net.kyori.adventure.text.Component;
import java.util.Objects;
import java.util.concurrent.Executors;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.Bukkit;
import java.util.concurrent.ExecutorService;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.Listener;
import org.by1337.blib.chat.placeholder.Placeholder;

public abstract class AsyncClickListener extends Placeholder implements Listener
{
    @Nullable
    protected Inventory inventory;
    protected final Player viewer;
    private long lastClick;
    @Nullable
    private ExecutorService executor;
    private RunManager runManager;
    private final boolean async;
    
    public AsyncClickListener(final Player viewer) {
        this(viewer, true);
    }
    
    public AsyncClickListener(final Player viewer, final boolean async) {
        this.lastClick = 0L;
        this.viewer = viewer;
        this.async = async;
        Bukkit.getPluginManager().registerEvents((Listener)this, BMenuApi.getInstance());
        if (async) {
            this.executor = Executors.newSingleThreadExecutor(BMenuApi.getThreadFactory());
            final ExecutorService executor = this.executor;
            Objects.requireNonNull(executor);
            this.runManager = executor::execute;
        }
        else {
            this.runManager = Runnable::run;
        }
    }
    
    protected void createInventory(final int size, final Component title, final InventoryType type) {
        if (type == InventoryType.CHEST) {
            this.inventory = Bukkit.createInventory((InventoryHolder)null, size, title);
        }
        else {
            this.inventory = Bukkit.createInventory((InventoryHolder)null, type, title);
        }
    }
    
    protected abstract void onClose(final InventoryCloseEvent e);
    
    protected abstract void onClick(final InventoryClickEvent e);
    
    protected abstract void onClick(final InventoryDragEvent e);
    
    @EventHandler
    public void onClose0(final InventoryCloseEvent e) {
        if (Objects.equals(e.getInventory(), this.inventory)) {
            this.onClose(e);
            this.close();
        }
    }
    
    public void close() {
        HandlerList.unregisterAll((Listener)this);
        if (this.executor != null) {
            this.executor.shutdown();
            this.executor = null;
        }
    }
    
    @EventHandler
    public void onClick0(final InventoryClickEvent e) {
        this.doClick((InventoryInteractEvent)e);
    }
    
    @EventHandler
    public void onClick0(final InventoryDragEvent e) {
        this.doClick((InventoryInteractEvent)e);
    }
    
    private void doClick(final InventoryInteractEvent e) {
        if (Objects.equals(e.getInventory(), this.inventory)) {
            e.setCancelled(true);
            if (System.currentTimeMillis() - this.lastClick < 50L) {
                return;
            }
            this.lastClick = System.currentTimeMillis() + 50L;
            this.runManager.run(() -> {
                try {
                    if (e instanceof final InventoryDragEvent dragEvent) {
                        this.onClick(dragEvent);
                    }
                    else if (e instanceof final InventoryClickEvent clickEvent) {
                        this.onClick(clickEvent);
                    }
                }
                catch (final Throwable t) {
                    Main.getMessage().error("An error occurred while processing the click!", t);
                }
            });
        }
    }
    
    protected void reRegister() {
        Bukkit.getPluginManager().registerEvents((Listener)this, BMenuApi.getInstance());
        if (this.async) {
            this.executor = Executors.newSingleThreadExecutor(BMenuApi.getThreadFactory());
            final ExecutorService executor = this.executor;
            Objects.requireNonNull(executor);
            this.runManager = executor::execute;
        }
        else {
            this.runManager = Runnable::run;
        }
    }
    
    protected void sendFakeTitle(final String title) {
        BLib.getApi().getFakeTitleFactory().get().send(this.inventory, BMenuApi.getMessage().componentBuilder(title));
    }
    
    public static void syncUtil(final Runnable runnable) {
        syncUtil(runnable, 0L);
    }
    
    public static void syncUtil(final Runnable runnable, final long delay) {
        Bukkit.getScheduler().runTaskLater(BMenuApi.getInstance(), runnable, delay);
    }
    
    public Player getViewer() {
        return this.viewer;
    }
    
    @Nullable
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public String toString() {
        return "AsyncClickListener{inventory=" + String.valueOf(this.inventory) + ", viewer=" + String.valueOf(this.viewer) + ", lastClick=" + this.lastClick + ", executor=" + String.valueOf(this.executor) + ", runManager=" + String.valueOf(this.runManager) + ", async=" + this.async;
    }
    
    @FunctionalInterface
    private interface RunManager
    {
        void run(final Runnable runnable);
    }
}
