// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.data;

import lombok.Generated;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import ru.cwcode.tkach.boosters.service.PlayerDataService;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.function.Supplier;
import ru.cwcode.cwutils.event.EventHandler;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = CompradorBooster.class, name = "CompradorBooster"), @JsonSubTypes.Type(value = ExperienceBooster.class, name = "ExperienceBooster"), @JsonSubTypes.Type(value = FarmerBooster.class, name = "FarmerBooster"), @JsonSubTypes.Type(value = MoneyBooster.class, name = "MoneyBooster") })
public abstract class BoosterData implements RepositoryEntry<String>
{
    static List<EventHandler> eventHandlers;
    transient List<Supplier<EventHandler>> pendingEventHandlers;
    private static JavaPlugin plugin;
    private static PlayerDataService playerDataService;
    String key;
    
    public BoosterData() {
        this.pendingEventHandlers = new ArrayList<Supplier<EventHandler>>();
        this.key = this.getClass().getSimpleName().toLowerCase();
    }
    
    public static void unregisterEventHandlers() {
        BoosterData.eventHandlers.forEach(EventHandler::unregister);
        BoosterData.eventHandlers.clear();
    }
    
    public void registerEventHandlers() {
        this.pendingEventHandlers.forEach(Supplier::get);
        this.pendingEventHandlers.clear();
    }
    
    public boolean hasBooster(final Player player) {
        return player != null && BoosterData.playerDataService.getBoosterTime(player, this) > 0L;
    }
    
    protected <E extends Event> void subscribe(final Class<E> eventClass, final EventPriority priority, final EventHandler.TemporaryEvent<E> event) {
        this.pendingEventHandlers.add(() -> new EventHandler(eventClass, priority, (Plugin)BoosterData.plugin, event));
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
        BoosterData.eventHandlers = new ArrayList<EventHandler>();
    }
}
