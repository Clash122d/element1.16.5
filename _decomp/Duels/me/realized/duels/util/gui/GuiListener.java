// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.gui;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Set;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Collection;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashMultimap;
import java.util.List;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import org.bukkit.event.Listener;
import me.realized.duels.util.Loadable;
import org.bukkit.plugin.java.JavaPlugin;

public class GuiListener<P extends JavaPlugin> implements Loadable, Listener
{
    private final Multimap<UUID, AbstractGui<P>> privateGuis;
    private final List<AbstractGui<P>> publicGuis;
    
    public GuiListener(final P plugin) {
        this.privateGuis = (Multimap<UUID, AbstractGui<P>>)HashMultimap.create();
        this.publicGuis = new ArrayList<AbstractGui<P>>();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() {
    }
    
    @Override
    public void handleUnload() {
        this.privateGuis.values().forEach(AbstractGui::clear);
        this.privateGuis.clear();
        this.publicGuis.forEach(AbstractGui::clear);
        this.publicGuis.clear();
    }
    
    public void addGui(final AbstractGui<P> gui) {
        this.publicGuis.add(gui);
    }
    
    public <T extends AbstractGui<P>> T addGui(final Player player, final T gui, final boolean removeSameType) {
        if (removeSameType) {
            final Collection<AbstractGui<P>> guis = this.privateGuis.asMap().get(player.getUniqueId());
            if (guis != null) {
                guis.removeIf(cached -> gui.getClass().isInstance(cached));
            }
        }
        this.privateGuis.put((Object)player.getUniqueId(), (Object)gui);
        return gui;
    }
    
    public <T extends AbstractGui<P>> T addGui(final Player player, final T gui) {
        return this.addGui(player, gui, false);
    }
    
    public void removeGui(final AbstractGui<P> gui) {
        gui.clear();
        this.publicGuis.remove(gui);
    }
    
    public void removeGui(final Player player, final AbstractGui<P> gui) {
        gui.clear();
        final Collection<AbstractGui<P>> guis = this.privateGuis.asMap().get(player.getUniqueId());
        if (guis != null) {
            guis.remove(gui);
        }
    }
    
    private List<AbstractGui<P>> get(final Player player) {
        final List<AbstractGui<P>> guis = Lists.newArrayList((Iterable)this.publicGuis);
        if (this.privateGuis.containsKey((Object)player.getUniqueId())) {
            guis.addAll(this.privateGuis.get((Object)player.getUniqueId()));
        }
        return guis;
    }
    
    @EventHandler
    public void on(final InventoryClickEvent event) {
        final Player player = (Player)event.getWhoClicked();
        final Inventory top = player.getOpenInventory().getTopInventory();
        for (final AbstractGui<P> gui : this.get(player)) {
            if (gui.isPart(top)) {
                gui.on(player, top, event);
                break;
            }
        }
    }
    
    @EventHandler
    public void on(final InventoryDragEvent event) {
        final Player player = (Player)event.getWhoClicked();
        final Inventory inventory = event.getInventory();
        for (final AbstractGui<P> gui : this.get(player)) {
            if (gui.isPart(inventory)) {
                gui.on(player, event.getRawSlots(), event);
                break;
            }
        }
    }
    
    @EventHandler
    public void on(final InventoryCloseEvent event) {
        final Player player = (Player)event.getPlayer();
        final Inventory inventory = event.getInventory();
        for (final AbstractGui<P> gui : this.get(player)) {
            if (gui.isPart(inventory)) {
                gui.on(player, event.getInventory(), event);
                break;
            }
        }
    }
    
    @EventHandler
    public void on(final PlayerQuitEvent event) {
        this.privateGuis.removeAll((Object)event.getPlayer().getUniqueId());
    }
}
