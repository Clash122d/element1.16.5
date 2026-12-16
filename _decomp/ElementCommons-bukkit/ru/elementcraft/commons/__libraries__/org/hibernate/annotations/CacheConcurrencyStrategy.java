// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;

public enum CacheConcurrencyStrategy
{
    NONE, 
    READ_ONLY, 
    NONSTRICT_READ_WRITE, 
    READ_WRITE, 
    TRANSACTIONAL;
    
    public AccessType toAccessType() {
        switch (this) {
            case NONE: {
                return null;
            }
            case READ_ONLY: {
                return AccessType.READ_ONLY;
            }
            case NONSTRICT_READ_WRITE: {
                return AccessType.NONSTRICT_READ_WRITE;
            }
            case READ_WRITE: {
                return AccessType.READ_WRITE;
            }
            case TRANSACTIONAL: {
                return AccessType.TRANSACTIONAL;
            }
            default: {
                throw new AssertionFailure("unknown CacheConcurrencyStrategy");
            }
        }
    }
    
    public static CacheConcurrencyStrategy fromAccessType(final AccessType accessType) {
        if (accessType == null) {
            return CacheConcurrencyStrategy.NONE;
        }
        switch (accessType) {
            case READ_ONLY: {
                return CacheConcurrencyStrategy.READ_ONLY;
            }
            case READ_WRITE: {
                return CacheConcurrencyStrategy.READ_WRITE;
            }
            case NONSTRICT_READ_WRITE: {
                return CacheConcurrencyStrategy.NONSTRICT_READ_WRITE;
            }
            case TRANSACTIONAL: {
                return CacheConcurrencyStrategy.TRANSACTIONAL;
            }
            default: {
                return CacheConcurrencyStrategy.NONE;
            }
        }
    }
    
    public static CacheConcurrencyStrategy parse(final String name) {
        for (final CacheConcurrencyStrategy strategy : values()) {
            if (strategy.isMatch(name)) {
                return strategy;
            }
        }
        return null;
    }
    
    private boolean isMatch(final String name) {
        final AccessType accessType = this.toAccessType();
        return (accessType != null && accessType.getExternalName().equalsIgnoreCase(name)) || this.name().equalsIgnoreCase(name);
    }
}
