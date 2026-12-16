// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.inventories;

import org.bukkit.entity.Player;
import me.realized.duels.util.gui.AbstractGui;
import java.util.HashMap;
import me.realized.duels.gui.inventory.InventoryGui;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.util.gui.GuiListener;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.Loadable;

public class InventoryManager implements Loadable
{
    private final DuelsPlugin plugin;
    private final GuiListener<DuelsPlugin> guiListener;
    private final Map<UUID, InventoryGui> inventories;
    private int expireTask;
    
    public InventoryManager(final DuelsPlugin plugin) {
        this.inventories = new HashMap<UUID, InventoryGui>();
        this.plugin = plugin;
        this.guiListener = plugin.getGuiListener();
    }
    
    @Override
    public void handleLoad() {
        this.expireTask = this.plugin.doSyncRepeat(() -> {
            final long now = System.currentTimeMillis();
            this.inventories.entrySet().removeIf(entry -> {
                if (now - entry.getValue().getCreation() >= 300000L) {
                    this.guiListener.removeGui(entry.getValue());
                    return true;
                }
                else {
                    return false;
                }
            });
        }, 20L, 100L).getTaskId();
    }
    
    @Override
    public void handleUnload() {
        this.plugin.cancelTask(this.expireTask);
        this.inventories.clear();
    }
    
    public InventoryGui get(final UUID uuid) {
        return this.inventories.get(uuid);
    }
    
    public void create(final Player player, final boolean dead) {
        InventoryGui gui = this.inventories.remove(player.getUniqueId());
        if (gui != null) {
            this.guiListener.removeGui(gui);
        }
        gui = new InventoryGui(this.plugin, player, dead);
        this.guiListener.addGui(gui);
        this.inventories.put(player.getUniqueId(), gui);
    }
}
