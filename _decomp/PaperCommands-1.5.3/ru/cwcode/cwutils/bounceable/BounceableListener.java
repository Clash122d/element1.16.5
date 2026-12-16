// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bounceable;

import java.util.WeakHashMap;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import java.util.function.Consumer;
import org.bukkit.entity.Item;
import org.bukkit.Bukkit;
import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.entity.Entity;
import java.util.Map;
import org.bukkit.event.Listener;

public class BounceableListener implements Listener
{
    private static boolean isRegistered;
    private static final Map<Entity, Bounceable<? extends Entity, ? extends EntityEvent>> bouncedEntities;
    private static JavaPlugin plugin;
    
    private BounceableListener() {
    }
    
    @EventHandler
    void onChange(final EntityChangeBlockEvent event) {
        final Entity entity = event.getEntity();
        if (entity.getType() != EntityType.FALLING_BLOCK) {
            return;
        }
        final Bounceable bounceable = BounceableListener.bouncedEntities.remove(entity);
        if (bounceable == null) {
            return;
        }
        bounceable.onExecute((EntityEvent)event);
    }
    
    @EventHandler
    void onEntityRemove(final EntityRemoveFromWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity.getType() != EntityType.FALLING_BLOCK) {
            return;
        }
        final Bounceable bounceable = BounceableListener.bouncedEntities.remove(entity);
        if (bounceable == null) {
            return;
        }
        final Location location = event.getEntity().getLocation().toCenterLocation();
        Bukkit.getScheduler().runTaskLater((Plugin)BounceableListener.plugin, () -> location.getNearbyEntitiesByType((Class)Item.class, 1.0).forEach(Entity::remove), 1L);
    }
    
    @EventHandler
    void onExplode(final EntityExplodeEvent event) {
        final Entity entity = event.getEntity();
        if (entity.getType() != EntityType.PRIMED_TNT) {
            return;
        }
        final Bounceable bounceable = BounceableListener.bouncedEntities.remove(entity);
        if (bounceable == null) {
            return;
        }
        bounceable.onExecute((EntityEvent)event);
    }
    
    public static void addBouncedEntity(final Entity entity, final Bounceable<? extends Entity, ? extends EntityEvent> bounceable) {
        if (!BounceableListener.isRegistered) {
            return;
        }
        BounceableListener.bouncedEntities.put(entity, bounceable);
    }
    
    public static void register(final JavaPlugin plugin) {
        if (BounceableListener.isRegistered) {
            return;
        }
        BounceableListener.isRegistered = true;
        BounceableListener.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)new BounceableListener(), (Plugin)plugin);
    }
    
    static {
        BounceableListener.isRegistered = false;
        bouncedEntities = new WeakHashMap<Entity, Bounceable<? extends Entity, ? extends EntityEvent>>();
    }
}
