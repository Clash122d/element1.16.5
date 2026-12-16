// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OptimisticLockType;

public enum OptimisticLockStyle
{
    NONE, 
    VERSION, 
    DIRTY, 
    ALL;
    
    public static OptimisticLockStyle fromLockType(final OptimisticLockType type) {
        switch (type) {
            case VERSION: {
                return OptimisticLockStyle.VERSION;
            }
            case NONE: {
                return OptimisticLockStyle.NONE;
            }
            case DIRTY: {
                return OptimisticLockStyle.DIRTY;
            }
            case ALL: {
                return OptimisticLockStyle.ALL;
            }
            default: {
                throw new AssertionFailure("Unrecognized OptimisticLockType");
            }
        }
    }
    
    public boolean isAllOrDirty() {
        return this.isAll() || this.isDirty();
    }
    
    public boolean isAll() {
        return this == OptimisticLockStyle.ALL;
    }
    
    public boolean isDirty() {
        return this == OptimisticLockStyle.DIRTY;
    }
    
    public boolean isVersion() {
        return this == OptimisticLockStyle.VERSION;
    }
    
    public boolean isNone() {
        return this == OptimisticLockStyle.NONE;
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public int getOldCode() {
        switch (this) {
            case NONE: {
                return -1;
            }
            case VERSION: {
                return 0;
            }
            case DIRTY: {
                return 1;
            }
            case ALL: {
                return 2;
            }
            default: {
                throw new AssertionFailure("Unknown OptimisticLockStyle");
            }
        }
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public static OptimisticLockStyle interpretOldCode(final int oldCode) {
        switch (oldCode) {
            case -1: {
                return OptimisticLockStyle.NONE;
            }
            case 0: {
                return OptimisticLockStyle.VERSION;
            }
            case 1: {
                return OptimisticLockStyle.DIRTY;
            }
            case 2: {
                return OptimisticLockStyle.ALL;
            }
            default: {
                throw new IllegalArgumentException("Illegal legacy optimistic lock style code : " + oldCode);
            }
        }
    }
}
