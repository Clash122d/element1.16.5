// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.ftue;

import java.util.HashMap;
import lombok.Generated;
import java.util.function.BiConsumer;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.elementmetrics.common.repository.entity.FTUEEventEntity;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import java.util.Map;
import java.util.UUID;

public class FTUEEvents
{
    private final String playerName;
    private final UUID uuid;
    private final Map<String, Long> events;
    
    public boolean isPassed(final String eventName) {
        return this.events.containsKey(eventName);
    }
    
    public void passEvent(final MetricsRepository repository, final String eventName) {
        if (this.isPassed(eventName)) {
            return;
        }
        final long timestamp = System.currentTimeMillis();
        this.passEvent(eventName, timestamp);
        CompletableFuture.runAsync(() -> repository.saveFTUEEvent(new FTUEEventEntity(this.playerName, this.uuid, eventName, timestamp)));
    }
    
    public void passEvent(final String eventName, final long timestamp) {
        this.events.put(eventName, timestamp);
    }
    
    public void merge(final FTUEEvents events) {
        events.getEvents().forEach(this::passEvent);
    }
    
    @Generated
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Map<String, Long> getEvents() {
        return this.events;
    }
    
    @Generated
    public FTUEEvents(final String playerName, final UUID uuid) {
        this.events = new HashMap<String, Long>();
        this.playerName = playerName;
        this.uuid = uuid;
    }
}
