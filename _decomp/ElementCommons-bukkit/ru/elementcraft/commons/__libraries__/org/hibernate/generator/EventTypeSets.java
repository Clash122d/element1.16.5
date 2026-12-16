// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import java.util.Collection;
import java.util.Set;
import java.util.EnumSet;

public class EventTypeSets
{
    public static final EnumSet<EventType> NONE;
    public static final EnumSet<EventType> INSERT_ONLY;
    public static final EnumSet<EventType> UPDATE_ONLY;
    public static final EnumSet<EventType> INSERT_AND_UPDATE;
    public static final EnumSet<EventType> ALL;
    
    public static EnumSet<EventType> fromArray(final EventType[] types) {
        return EnumSet.copyOf(Set.of(types));
    }
    
    static {
        NONE = EnumSet.noneOf(EventType.class);
        INSERT_ONLY = EnumSet.of(EventType.INSERT);
        UPDATE_ONLY = EnumSet.of(EventType.UPDATE);
        INSERT_AND_UPDATE = EnumSet.of(EventType.INSERT, EventType.UPDATE);
        ALL = EnumSet.allOf(EventType.class);
    }
}
