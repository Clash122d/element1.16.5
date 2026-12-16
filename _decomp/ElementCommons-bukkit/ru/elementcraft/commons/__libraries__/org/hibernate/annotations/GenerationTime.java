// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;

@Deprecated(since = "6.2")
public enum GenerationTime
{
    NEVER, 
    INSERT, 
    UPDATE, 
    ALWAYS;
    
    public EnumSet<EventType> eventTypes() {
        switch (this) {
            case NEVER: {
                return EventTypeSets.NONE;
            }
            case ALWAYS: {
                return EventTypeSets.ALL;
            }
            case INSERT: {
                return EventTypeSets.INSERT_ONLY;
            }
            case UPDATE: {
                return EventTypeSets.UPDATE_ONLY;
            }
            default: {
                throw new AssertionFailure("unknown event");
            }
        }
    }
    
    @Internal
    @Deprecated(forRemoval = true)
    public GenerationTiming getEquivalent() {
        switch (this) {
            case ALWAYS: {
                return GenerationTiming.ALWAYS;
            }
            case INSERT: {
                return GenerationTiming.INSERT;
            }
            case UPDATE: {
                return GenerationTiming.UPDATE;
            }
            case NEVER: {
                return GenerationTiming.NEVER;
            }
            default: {
                throw new AssertionFailure("unknown event");
            }
        }
    }
}
