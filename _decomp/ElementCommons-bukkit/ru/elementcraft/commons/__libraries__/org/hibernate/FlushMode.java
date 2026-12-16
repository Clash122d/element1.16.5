// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;

public enum FlushMode
{
    MANUAL, 
    COMMIT, 
    AUTO, 
    ALWAYS;
    
    public boolean lessThan(final FlushMode other) {
        return this.level() < other.level();
    }
    
    public static FlushMode interpretExternalSetting(final String externalName) {
        return FlushModeTypeHelper.interpretExternalSetting(externalName);
    }
    
    private int level() {
        switch (this) {
            case ALWAYS: {
                return 20;
            }
            case AUTO: {
                return 10;
            }
            case COMMIT: {
                return 5;
            }
            case MANUAL: {
                return 0;
            }
            default: {
                throw new AssertionFailure("Impossible FlushMode");
            }
        }
    }
    
    public static FlushMode fromJpaFlushMode(final FlushModeType flushModeType) {
        return FlushModeTypeHelper.getFlushMode(flushModeType);
    }
    
    public static FlushModeType toJpaFlushMode(final FlushMode flushMode) {
        return FlushModeTypeHelper.getFlushModeType(flushMode);
    }
    
    public FlushModeType toJpaFlushMode() {
        return FlushModeTypeHelper.getFlushModeType(this);
    }
}
