// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;

public enum LockMode
{
    NONE, 
    READ, 
    OPTIMISTIC, 
    OPTIMISTIC_FORCE_INCREMENT, 
    @Internal
    WRITE, 
    UPGRADE_NOWAIT, 
    UPGRADE_SKIPLOCKED, 
    PESSIMISTIC_READ, 
    PESSIMISTIC_WRITE, 
    PESSIMISTIC_FORCE_INCREMENT;
    
    public static LockMode fromJpaLockMode(final LockModeType lockMode) {
        return LockModeTypeHelper.getLockMode(lockMode);
    }
    
    public static LockModeType toJpaLockMode(final LockMode lockMode) {
        return LockModeTypeHelper.getLockModeType(lockMode);
    }
    
    public LockModeType toJpaLockMode() {
        return LockModeTypeHelper.getLockModeType(this);
    }
    
    public boolean greaterThan(final LockMode mode) {
        return this.level() > mode.level();
    }
    
    public boolean lessThan(final LockMode mode) {
        return this.level() < mode.level();
    }
    
    public boolean requiresVersion() {
        return this == LockMode.OPTIMISTIC || this == LockMode.OPTIMISTIC_FORCE_INCREMENT || this == LockMode.PESSIMISTIC_FORCE_INCREMENT;
    }
    
    public String toExternalForm() {
        final String externalForm = this.toString().toLowerCase(Locale.ROOT);
        return (this == LockMode.UPGRADE_NOWAIT || this == LockMode.UPGRADE_SKIPLOCKED) ? externalForm.replace('_', '-') : externalForm;
    }
    
    private int level() {
        switch (this) {
            case NONE: {
                return 0;
            }
            case READ: {
                return 1;
            }
            case OPTIMISTIC: {
                return 2;
            }
            case OPTIMISTIC_FORCE_INCREMENT: {
                return 3;
            }
            case PESSIMISTIC_READ: {
                return 4;
            }
            case UPGRADE_NOWAIT:
            case UPGRADE_SKIPLOCKED:
            case PESSIMISTIC_WRITE: {
                return 5;
            }
            case PESSIMISTIC_FORCE_INCREMENT:
            case WRITE: {
                return 6;
            }
            default: {
                throw new AssertionFailure("Unrecognized LockMode: " + this);
            }
        }
    }
    
    public static LockMode fromExternalForm(final String externalForm) {
        if (externalForm == null) {
            return LockMode.NONE;
        }
        for (final LockMode lockMode : values()) {
            if (lockMode.toExternalForm().equalsIgnoreCase(externalForm)) {
                return lockMode;
            }
        }
        if (externalForm.equalsIgnoreCase("upgrade")) {
            return LockMode.PESSIMISTIC_WRITE;
        }
        throw new IllegalArgumentException("Unable to interpret LockMode reference from incoming external form: " + externalForm);
    }
    
    public LockOptions toLockOptions() {
        switch (this) {
            case NONE: {
                return LockOptions.NONE;
            }
            case READ: {
                return LockOptions.READ;
            }
            case OPTIMISTIC: {
                return LockOptions.OPTIMISTIC;
            }
            case OPTIMISTIC_FORCE_INCREMENT: {
                return LockOptions.OPTIMISTIC_FORCE_INCREMENT;
            }
            case UPGRADE_NOWAIT: {
                return LockOptions.UPGRADE_NOWAIT;
            }
            case UPGRADE_SKIPLOCKED: {
                return LockOptions.UPGRADE_SKIPLOCKED;
            }
            case PESSIMISTIC_READ: {
                return LockOptions.PESSIMISTIC_READ;
            }
            case PESSIMISTIC_WRITE: {
                return LockOptions.PESSIMISTIC_WRITE;
            }
            case PESSIMISTIC_FORCE_INCREMENT: {
                return LockOptions.PESSIMISTIC_FORCE_INCREMENT;
            }
            case WRITE: {
                throw new UnsupportedOperationException("WRITE is not a valid LockMode as an argument");
            }
            default: {
                throw new AssertionFailure("Unrecognized LockMode: " + this);
            }
        }
    }
}
