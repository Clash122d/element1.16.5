// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;

public enum FetchTiming
{
    IMMEDIATE, 
    DELAYED;
    
    public static FetchTiming forType(final FetchType type) {
        switch (type) {
            case EAGER: {
                return FetchTiming.IMMEDIATE;
            }
            case LAZY: {
                return FetchTiming.DELAYED;
            }
            default: {
                throw new IllegalArgumentException("Unknown FetchType");
            }
        }
    }
}
