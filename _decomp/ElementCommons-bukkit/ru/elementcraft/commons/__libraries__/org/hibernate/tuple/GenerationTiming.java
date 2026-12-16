// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GenerationTime;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;

@Deprecated(since = "6.2", forRemoval = true)
public enum GenerationTiming
{
    NEVER, 
    INSERT, 
    UPDATE, 
    ALWAYS;
    
    public boolean includesInsert() {
        return this == GenerationTiming.INSERT || this == GenerationTiming.ALWAYS;
    }
    
    public boolean includesUpdate() {
        return this == GenerationTiming.UPDATE || this == GenerationTiming.ALWAYS;
    }
    
    public boolean includes(final GenerationTiming timing) {
        switch (this) {
            case NEVER: {
                return timing == GenerationTiming.NEVER;
            }
            case INSERT: {
                return timing.includesInsert();
            }
            case UPDATE: {
                return timing.includesUpdate();
            }
            case ALWAYS: {
                return true;
            }
            default: {
                throw new AssertionFailure("unknown timing");
            }
        }
    }
    
    public static GenerationTiming parseFromName(final String name) {
        final String lowerCase = name.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "insert": {
                return GenerationTiming.INSERT;
            }
            case "update": {
                return GenerationTiming.UPDATE;
            }
            case "always": {
                return GenerationTiming.ALWAYS;
            }
            default: {
                return GenerationTiming.NEVER;
            }
        }
    }
    
    public GenerationTime getEquivalent() {
        switch (this) {
            case ALWAYS: {
                return GenerationTime.ALWAYS;
            }
            case INSERT: {
                return GenerationTime.INSERT;
            }
            case UPDATE: {
                return GenerationTime.UPDATE;
            }
            case NEVER: {
                return GenerationTime.NEVER;
            }
            default: {
                throw new AssertionFailure("unknown timing");
            }
        }
    }
}
