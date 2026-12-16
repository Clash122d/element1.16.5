// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import lombok.Generated;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.event.block.NotePlayEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import dev.lone.itemsadder.api.Events.CustomBlockInteractEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.ArrayList;
import java.util.function.Supplier;
import ru.cwcode.cwutils.event.EventHandler;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = AntimageItem.class, name = "antimage"), @JsonSubTypes.Type(value = ChronosItem.class, name = "chronos"), @JsonSubTypes.Type(value = CustomTNT.class, name = "customTnt"), @JsonSubTypes.Type(value = PotionEffectItem.class, name = "potionEffect"), @JsonSubTypes.Type(value = SchematicItem.class, name = "schematic"), @JsonSubTypes.Type(value = SpawnerBreakerTNT.class, name = "spawnerBreakerTnt"), @JsonSubTypes.Type(value = MendingItem.class, name = "mendingItem"), @JsonSubTypes.Type(value = UnbreakableAnvilBlock.class, name = "unbreakableAnvil"), @JsonSubTypes.Type(value = CustomFurnaceItem.class, name = "customFurnace") })
public abstract class CustomItem implements RepositoryEntry<String>
{
    private static JavaPlugin plugin;
    private static final List<EventHandler> eventHandlers;
    transient List<Supplier<EventHandler>> pendingEventHandlers;
    String key;
    
    public CustomItem() {
        this.pendingEventHandlers = new ArrayList<Supplier<EventHandler>>();
        this.key = ("namespace:" + this.getClass().getSimpleName()).toLowerCase();
    }
    
    public void handleEventOnBlock(final PlayerInteractEvent event) {
    }
    
    public void handleEventOnBlock(final ProjectileHitEvent event) {
    }
    
    public void handleExplodeOnBlock(final BlockExplodeEvent event, final Block block) {
    }
    
    public void handleExplodeOnBlock(final EntityExplodeEvent event, final Block block) {
    }
    
    public void handleRedstonePower(final Block block) {
    }
    
    public void handleCustomBlockInteract(final CustomBlockInteractEvent event) {
    }
    
    protected <E extends Event> void subscribe(final Class<E> eventClass, final EventPriority priority, final EventHandler.TemporaryEvent<E> event) {
        this.pendingEventHandlers.add(() -> new EventHandler(eventClass, priority, (Plugin)CustomItem.plugin, event));
    }
    
    public void registerEventHandlers() {
        this.pendingEventHandlers.forEach(Supplier::get);
        this.pendingEventHandlers.clear();
    }
    
    public static void unregisterEventHandlers() {
        CustomItem.eventHandlers.forEach(EventHandler::unregister);
        CustomItem.eventHandlers.clear();
    }
    
    public void handleEvent(final PlayerInteractEvent event) {
    }
    
    public void handleEvent(final PlayerInteractAtEntityEvent event) {
    }
    
    public void handleEvent(final BlockPlaceEvent event) {
    }
    
    public void handleEvent(final NotePlayEvent event) {
    }
    
    protected List<Player> getNearbyPlayers(final Location center, final double radius, final Player player) {
        final double radiusSquared = radius * radius;
        return center.getNearbyPlayers(radius).stream().filter(x -> x.getLocation().distanceSquared(center) < radiusSquared && x != player).filter(enemy -> new EntityDamageByEntityEvent((Entity)player, (Entity)enemy, EntityDamageEvent.DamageCause.CUSTOM, 1.0).callEvent()).toList();
    }
    
    @Generated
    public List<Supplier<EventHandler>> getPendingEventHandlers() {
        return this.pendingEventHandlers;
    }
    
    @Generated
    public String getKey() {
        return this.key;
    }
    
    static {
        eventHandlers = new ArrayList<EventHandler>();
    }
}
