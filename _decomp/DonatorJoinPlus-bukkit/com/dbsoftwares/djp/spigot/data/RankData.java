// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.data;

import java.util.HashMap;
import be.dieterblancke.configuration.api.ISection;
import java.util.Map;

public class RankData
{
    private String name;
    private int priority;
    private String permission;
    private Map<EventData.EventType, EventData> events;
    private Map<EventData.EventType, EventData> worldEvents;
    
    public void fromSection(final ISection section) {
        this.name = section.getString("name");
        this.priority = section.getInteger("priority");
        this.permission = section.getString("permission");
        final ISection worldSection = section.exists("world") ? section.getSection("world") : null;
        for (final EventData.EventType type : EventData.EventType.values()) {
            final EventData eventData = this.getData(type, section, false);
            if (eventData != null) {
                this.events.put(type, eventData);
            }
            if (worldSection != null) {
                final EventData worldEventData = this.getData(type, worldSection, true);
                if (worldEventData != null) {
                    this.worldEvents.put(type, worldEventData);
                }
            }
        }
    }
    
    private EventData getData(final EventData.EventType type, final ISection section, final boolean world) {
        final String path = type.toString().toLowerCase();
        final ISection typeSection = section.exists(path) ? section.getSection(path) : null;
        if (typeSection == null) {
            return null;
        }
        if (world) {
            final WorldEventData worldEventData = new WorldEventData(type);
            worldEventData.fromSection(section, typeSection);
            return worldEventData;
        }
        final EventData eventData = new EventData(type);
        eventData.fromSection(typeSection);
        return eventData;
    }
    
    public RankData() {
        this.events = new HashMap<EventData.EventType, EventData>();
        this.worldEvents = new HashMap<EventData.EventType, EventData>();
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public Map<EventData.EventType, EventData> getEvents() {
        return this.events;
    }
    
    public Map<EventData.EventType, EventData> getWorldEvents() {
        return this.worldEvents;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setPriority(final int priority) {
        this.priority = priority;
    }
    
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    public void setEvents(final Map<EventData.EventType, EventData> events) {
        this.events = events;
    }
    
    public void setWorldEvents(final Map<EventData.EventType, EventData> worldEvents) {
        this.worldEvents = worldEvents;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RankData)) {
            return false;
        }
        final RankData other = (RankData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getPriority() != other.getPriority()) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0078: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0078;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        Label_0115: {
            if (this$permission == null) {
                if (other$permission == null) {
                    break Label_0115;
                }
            }
            else if (this$permission.equals(other$permission)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$events = this.getEvents();
        final Object other$events = other.getEvents();
        Label_0152: {
            if (this$events == null) {
                if (other$events == null) {
                    break Label_0152;
                }
            }
            else if (this$events.equals(other$events)) {
                break Label_0152;
            }
            return false;
        }
        final Object this$worldEvents = this.getWorldEvents();
        final Object other$worldEvents = other.getWorldEvents();
        if (this$worldEvents == null) {
            if (other$worldEvents == null) {
                return true;
            }
        }
        else if (this$worldEvents.equals(other$worldEvents)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof RankData;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getPriority();
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        final Object $events = this.getEvents();
        result = result * 59 + (($events == null) ? 43 : $events.hashCode());
        final Object $worldEvents = this.getWorldEvents();
        result = result * 59 + (($worldEvents == null) ? 43 : $worldEvents.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "RankData(name=" + this.getName() + ", priority=" + this.getPriority() + ", permission=" + this.getPermission() + ", events=" + this.getEvents() + ", worldEvents=" + this.getWorldEvents();
    }
}
