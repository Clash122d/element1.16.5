// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.event;

public enum EventType
{
    BREAK((Class<? extends BlacklistEvent>)BlockBreakBlacklistEvent.class, "on-break"), 
    PLACE((Class<? extends BlacklistEvent>)BlockPlaceBlacklistEvent.class, "on-place"), 
    INTERACT((Class<? extends BlacklistEvent>)BlockInteractBlacklistEvent.class, "on-interact"), 
    DISPENSE((Class<? extends BlacklistEvent>)BlockDispenseBlacklistEvent.class, "on-dispense"), 
    DESTROY_WITH((Class<? extends BlacklistEvent>)ItemDestroyWithBlacklistEvent.class, "on-destroy-with"), 
    ACQUIRE((Class<? extends BlacklistEvent>)ItemAcquireBlacklistEvent.class, "on-acquire"), 
    EQUIP((Class<? extends BlacklistEvent>)ItemEquipBlacklistEvent.class, "on-equip"), 
    DROP((Class<? extends BlacklistEvent>)ItemDropBlacklistEvent.class, "on-drop"), 
    USE((Class<? extends BlacklistEvent>)ItemUseBlacklistEvent.class, "on-use");
    
    private final Class<? extends BlacklistEvent> eventClass;
    private final String ruleName;
    
    private EventType(final Class<? extends BlacklistEvent> eventClass, final String ruleName) {
        this.eventClass = eventClass;
        this.ruleName = ruleName;
    }
    
    public Class<? extends BlacklistEvent> getEventClass() {
        return this.eventClass;
    }
    
    public String getRuleName() {
        return this.ruleName;
    }
}
