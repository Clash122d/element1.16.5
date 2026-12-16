// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Objects;
import java.util.HashMap;
import java.util.function.BiConsumer;
import java.util.Collections;
import java.util.Set;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockScope;
import java.util.Map;
import java.io.Serializable;

public class LockOptions implements Serializable
{
    public static final LockOptions NONE;
    public static final LockOptions READ;
    static final LockOptions OPTIMISTIC;
    static final LockOptions OPTIMISTIC_FORCE_INCREMENT;
    static final LockOptions PESSIMISTIC_READ;
    static final LockOptions PESSIMISTIC_WRITE;
    static final LockOptions PESSIMISTIC_FORCE_INCREMENT;
    static final LockOptions UPGRADE_NOWAIT;
    static final LockOptions UPGRADE_SKIPLOCKED;
    public static final LockOptions UPGRADE;
    public static final int NO_WAIT = 0;
    public static final int WAIT_FOREVER = -1;
    @Deprecated
    public static final int SKIP_LOCKED = -2;
    private final boolean immutable;
    private LockMode lockMode;
    private int timeout;
    private boolean scope;
    private Boolean followOnLocking;
    private Map<String, LockMode> aliasSpecificLockModes;
    
    public LockOptions() {
        this.immutable = false;
        this.lockMode = LockMode.NONE;
        this.timeout = -1;
    }
    
    public LockOptions(final LockMode lockMode) {
        this.immutable = false;
        this.lockMode = lockMode;
        this.timeout = -1;
    }
    
    public LockOptions(final LockMode lockMode, final int timeout) {
        this.immutable = false;
        this.lockMode = lockMode;
        this.timeout = timeout;
    }
    
    public LockOptions(final LockMode lockMode, final int timeout, final PessimisticLockScope scope) {
        this.immutable = false;
        this.lockMode = lockMode;
        this.timeout = timeout;
        this.scope = (scope == PessimisticLockScope.EXTENDED);
    }
    
    private LockOptions(final boolean immutable, final LockMode lockMode) {
        this.immutable = immutable;
        this.lockMode = lockMode;
        this.timeout = -1;
    }
    
    public boolean isEmpty() {
        return this.lockMode == LockMode.NONE && this.timeout == -1 && this.followOnLocking == null && !this.scope && !this.hasAliasSpecificLockModes();
    }
    
    public LockMode getLockMode() {
        return this.lockMode;
    }
    
    public LockOptions setLockMode(final LockMode lockMode) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        this.lockMode = lockMode;
        return this;
    }
    
    public LockOptions setAliasSpecificLockMode(final String alias, final LockMode lockMode) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        if (this.aliasSpecificLockModes == null) {
            this.aliasSpecificLockModes = new LinkedHashMap<String, LockMode>();
        }
        if (lockMode == null) {
            this.aliasSpecificLockModes.remove(alias);
        }
        else {
            this.aliasSpecificLockModes.put(alias, lockMode);
        }
        return this;
    }
    
    public LockMode getAliasSpecificLockMode(final String alias) {
        return (this.aliasSpecificLockModes == null) ? null : this.aliasSpecificLockModes.get(alias);
    }
    
    public LockMode getEffectiveLockMode(final String alias) {
        LockMode lockMode = this.getAliasSpecificLockMode(alias);
        if (lockMode == null) {
            lockMode = this.lockMode;
        }
        return (lockMode == null) ? LockMode.NONE : lockMode;
    }
    
    public boolean hasAliasSpecificLockModes() {
        return this.aliasSpecificLockModes != null && !this.aliasSpecificLockModes.isEmpty();
    }
    
    public int getAliasLockCount() {
        return (this.aliasSpecificLockModes == null) ? 0 : this.aliasSpecificLockModes.size();
    }
    
    @Deprecated
    public Iterator<Map.Entry<String, LockMode>> getAliasLockIterator() {
        return this.getAliasSpecificLocks().iterator();
    }
    
    public Set<Map.Entry<String, LockMode>> getAliasSpecificLocks() {
        return (this.aliasSpecificLockModes == null) ? Collections.emptySet() : Collections.unmodifiableSet((Set<? extends Map.Entry<String, LockMode>>)this.aliasSpecificLockModes.entrySet());
    }
    
    public LockMode findGreatestLockMode() {
        LockMode lockModeToUse = this.getLockMode();
        if (lockModeToUse == null) {
            lockModeToUse = LockMode.NONE;
        }
        if (this.aliasSpecificLockModes == null) {
            return lockModeToUse;
        }
        for (final LockMode lockMode : this.aliasSpecificLockModes.values()) {
            if (lockMode.greaterThan(lockModeToUse)) {
                lockModeToUse = lockMode;
            }
        }
        return lockModeToUse;
    }
    
    public int getTimeOut() {
        return this.timeout;
    }
    
    public LockOptions setTimeOut(final int timeout) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        this.timeout = timeout;
        return this;
    }
    
    public PessimisticLockScope getLockScope() {
        return this.scope ? PessimisticLockScope.EXTENDED : PessimisticLockScope.NORMAL;
    }
    
    public LockOptions setLockScope(final PessimisticLockScope scope) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        return this.setScope(scope == PessimisticLockScope.EXTENDED);
    }
    
    @Deprecated(since = "6.2")
    public boolean getScope() {
        return this.scope;
    }
    
    @Deprecated(since = "6.2")
    public LockOptions setScope(final boolean scope) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        this.scope = scope;
        return this;
    }
    
    public Boolean getFollowOnLocking() {
        return this.followOnLocking;
    }
    
    public LockOptions setFollowOnLocking(final Boolean followOnLocking) {
        if (this.immutable) {
            throw new UnsupportedOperationException("immutable global instance of LockMode");
        }
        this.followOnLocking = followOnLocking;
        return this;
    }
    
    public LockOptions makeCopy() {
        final LockOptions copy = new LockOptions();
        copy(this, copy);
        return copy;
    }
    
    public LockOptions makeDefensiveCopy() {
        if (this.immutable) {
            return this;
        }
        final LockOptions copy = new LockOptions();
        copy(this, copy);
        return copy;
    }
    
    public void overlay(final LockOptions lockOptions) {
        this.setLockMode(lockOptions.getLockMode());
        this.setScope(lockOptions.getScope());
        this.setTimeOut(lockOptions.getTimeOut());
        if (lockOptions.aliasSpecificLockModes != null) {
            lockOptions.aliasSpecificLockModes.forEach(this::setAliasSpecificLockMode);
        }
        this.setFollowOnLocking(lockOptions.getFollowOnLocking());
    }
    
    public static LockOptions copy(final LockOptions source, final LockOptions destination) {
        destination.setLockMode(source.getLockMode());
        destination.setScope(source.getScope());
        destination.setTimeOut(source.getTimeOut());
        if (source.aliasSpecificLockModes != null) {
            destination.aliasSpecificLockModes = new HashMap<String, LockMode>(source.aliasSpecificLockModes);
        }
        destination.setFollowOnLocking(source.getFollowOnLocking());
        return destination;
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof LockOptions)) {
            return false;
        }
        final LockOptions that = (LockOptions)object;
        return this.timeout == that.timeout && this.scope == that.scope && this.lockMode == that.lockMode && Objects.equals(this.aliasSpecificLockModes, that.aliasSpecificLockModes) && Objects.equals(this.followOnLocking, that.followOnLocking);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lockMode, this.timeout, this.aliasSpecificLockModes, this.followOnLocking, this.scope);
    }
    
    static {
        NONE = new LockOptions(true, LockMode.NONE);
        READ = new LockOptions(true, LockMode.READ);
        OPTIMISTIC = new LockOptions(true, LockMode.OPTIMISTIC);
        OPTIMISTIC_FORCE_INCREMENT = new LockOptions(true, LockMode.OPTIMISTIC_FORCE_INCREMENT);
        PESSIMISTIC_READ = new LockOptions(true, LockMode.PESSIMISTIC_READ);
        PESSIMISTIC_WRITE = new LockOptions(true, LockMode.PESSIMISTIC_WRITE);
        PESSIMISTIC_FORCE_INCREMENT = new LockOptions(true, LockMode.PESSIMISTIC_FORCE_INCREMENT);
        UPGRADE_NOWAIT = new LockOptions(true, LockMode.UPGRADE_NOWAIT);
        UPGRADE_SKIPLOCKED = new LockOptions(true, LockMode.UPGRADE_SKIPLOCKED);
        UPGRADE = LockOptions.PESSIMISTIC_WRITE;
    }
}
