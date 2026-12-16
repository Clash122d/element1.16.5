// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.ftue;

import java.util.HashMap;
import ru.elementcraft.elementmetrics.common.repository.entity.FTUEEventEntity;
import java.util.List;
import lombok.Generated;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import java.util.UUID;
import java.util.Map;

public final class FTUEEventManager
{
    private static final Map<String, FTUEEvents> events;
    
    public static FTUEEvents get(final String playerName, final UUID uuid) {
        return FTUEEventManager.events.computeIfAbsent(playerName, k -> new FTUEEvents(playerName, uuid));
    }
    
    public static CompletableFuture<FTUEEvents> load(final MetricsRepository repository, final String playerName, final UUID uuid) {
        return CompletableFuture.supplyAsync(() -> repository.getFTUEEvents(playerName, uuid)).thenApply(events -> {
            final FTUEEvents ftueEvents = get(playerName, uuid);
            events.forEach(event -> ftueEvents.passEvent(event.getEventName(), event.getTimeAdded()));
            return ftueEvents;
        });
    }
    
    public static void remove(final String playerName) {
        FTUEEventManager.events.remove(playerName);
    }
    
    @Generated
    private FTUEEventManager() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        events = new HashMap<String, FTUEEvents>();
    }
}
