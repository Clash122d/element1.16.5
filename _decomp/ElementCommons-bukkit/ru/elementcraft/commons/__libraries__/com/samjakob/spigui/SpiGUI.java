// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui;

import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import java.util.Objects;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGOpenMenu;
import java.util.List;
import org.bukkit.event.inventory.ClickType;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGMenu;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu.SGMenuListener;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGDefaultToolbarBuilder;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGToolbarBuilder;
import org.bukkit.plugin.java.JavaPlugin;

public class SpiGUI
{
    private final JavaPlugin plugin;
    private boolean blockDefaultInteractions;
    private boolean enableAutomaticPagination;
    private SGToolbarBuilder defaultToolbarBuilder;
    
    public SpiGUI(final JavaPlugin plugin) {
        this.blockDefaultInteractions = true;
        this.enableAutomaticPagination = true;
        this.defaultToolbarBuilder = new SGDefaultToolbarBuilder();
        this.plugin = plugin;
        plugin.getServer().getPluginManager().registerEvents((Listener)new SGMenuListener(plugin, this), (Plugin)plugin);
    }
    
    public SGMenu create(final String name, final int rows) {
        return this.create(name, rows, null);
    }
    
    public SGMenu create(final String name, final int rows, final String tag) {
        return new SGMenu(this.plugin, this, name, rows, tag, new ClickType[0]);
    }
    
    public void setBlockDefaultInteractions(final boolean blockDefaultInteractions) {
        this.blockDefaultInteractions = blockDefaultInteractions;
    }
    
    public boolean areDefaultInteractionsBlocked() {
        return this.blockDefaultInteractions;
    }
    
    public void setEnableAutomaticPagination(final boolean enableAutomaticPagination) {
        this.enableAutomaticPagination = enableAutomaticPagination;
    }
    
    public boolean isAutomaticPaginationEnabled() {
        return this.enableAutomaticPagination;
    }
    
    public void setDefaultToolbarBuilder(final SGToolbarBuilder defaultToolbarBuilder) {
        this.defaultToolbarBuilder = defaultToolbarBuilder;
    }
    
    public SGToolbarBuilder getDefaultToolbarBuilder() {
        return this.defaultToolbarBuilder;
    }
    
    public List<SGOpenMenu> findOpenWithTag(final String tag) {
        final List<SGOpenMenu> foundInventories = new ArrayList<SGOpenMenu>();
        for (final Player player : this.plugin.getServer().getOnlinePlayers()) {
            if (player.getOpenInventory().getTopInventory() != null) {
                final Inventory topInventory = player.getOpenInventory().getTopInventory();
                if (topInventory.getHolder() == null || !(topInventory.getHolder() instanceof SGMenu)) {
                    continue;
                }
                final SGMenu inventory = (SGMenu)topInventory.getHolder();
                if (!Objects.equals(inventory.getTag(), tag)) {
                    continue;
                }
                foundInventories.add(new SGOpenMenu(inventory, player));
            }
        }
        return foundInventories;
    }
}
