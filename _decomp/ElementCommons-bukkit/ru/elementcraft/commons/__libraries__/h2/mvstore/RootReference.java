// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

public final class RootReference<K, V>
{
    public final Page<K, V> root;
    public final long version;
    private final byte holdCount;
    private final long ownerId;
    volatile RootReference<K, V> previous;
    final long updateCounter;
    final long updateAttemptCounter;
    private final byte appendCounter;
    
    RootReference(final Page<K, V> root, final long version) {
        this.root = root;
        this.version = version;
        this.previous = null;
        this.updateCounter = 1L;
        this.updateAttemptCounter = 1L;
        this.holdCount = 0;
        this.ownerId = 0L;
        this.appendCounter = 0;
    }
    
    private RootReference(final RootReference<K, V> rootReference, final Page<K, V> root, final long n) {
        this.root = root;
        this.version = rootReference.version;
        this.previous = rootReference.previous;
        this.updateCounter = rootReference.updateCounter + 1L;
        this.updateAttemptCounter = rootReference.updateAttemptCounter + n;
        this.holdCount = 0;
        this.ownerId = 0L;
        this.appendCounter = rootReference.appendCounter;
    }
    
    private RootReference(final RootReference<K, V> obj, final int n) {
        this.root = obj.root;
        this.version = obj.version;
        this.previous = obj.previous;
        this.updateCounter = obj.updateCounter + 1L;
        this.updateAttemptCounter = obj.updateAttemptCounter + n;
        assert obj.ownerId == Thread.currentThread().getId() : Thread.currentThread().getId() + " " + obj;
        this.holdCount = (byte)(obj.holdCount + 1);
        this.ownerId = Thread.currentThread().getId();
        this.appendCounter = obj.appendCounter;
    }
    
    private RootReference(final RootReference<K, V> obj, final Page<K, V> root, final boolean b, final int n) {
        this.root = root;
        this.version = obj.version;
        this.previous = obj.previous;
        this.updateCounter = obj.updateCounter;
        this.updateAttemptCounter = obj.updateAttemptCounter;
        assert obj.holdCount > 0 && obj.ownerId == Thread.currentThread().getId() : Thread.currentThread().getId() + " " + obj;
        this.holdCount = (byte)(obj.holdCount - (b ? 0 : 1));
        this.ownerId = ((this.holdCount == 0) ? 0L : Thread.currentThread().getId());
        this.appendCounter = (byte)n;
    }
    
    private RootReference(final RootReference<K, V> rootReference, final long version, final int n) {
        RootReference<K, V> previous;
        RootReference<K, V> previous2;
        for (previous = rootReference; (previous2 = previous.previous) != null && previous2.root == rootReference.root; previous = previous2) {}
        this.root = rootReference.root;
        this.version = version;
        this.previous = previous;
        this.updateCounter = rootReference.updateCounter + 1L;
        this.updateAttemptCounter = rootReference.updateAttemptCounter + n;
        this.holdCount = (byte)((rootReference.holdCount == 0) ? 0 : ((byte)(rootReference.holdCount - 1)));
        this.ownerId = ((this.holdCount == 0) ? 0L : rootReference.ownerId);
        assert rootReference.appendCounter == 0;
        this.appendCounter = 0;
    }
    
    RootReference<K, V> updateRootPage(final Page<K, V> page, final long n) {
        return this.isFree() ? this.tryUpdate(new RootReference<K, V>(this, page, n)) : null;
    }
    
    RootReference<K, V> tryLock(final int n) {
        return this.canUpdate() ? this.tryUpdate(new RootReference<K, V>(this, n)) : null;
    }
    
    RootReference<K, V> tryUnlockAndUpdateVersion(final long n, final int n2) {
        return this.canUpdate() ? this.tryUpdate(new RootReference<K, V>(this, n, n2)) : null;
    }
    
    RootReference<K, V> updatePageAndLockedStatus(final Page<K, V> page, final boolean b, final int n) {
        return this.canUpdate() ? this.tryUpdate(new RootReference<K, V>(this, page, b, n)) : null;
    }
    
    void removeUnusedOldVersions(final long lng) {
        for (RootReference previous = this; previous != null; previous = previous.previous) {
            if (previous.version < lng) {
                final RootReference<K, V> previous2;
                assert previous2.getAppendCounter() == 0 : lng + " " + previous.previous;
                previous.previous = null;
            }
        }
    }
    
    boolean isLocked() {
        return this.holdCount != 0;
    }
    
    private boolean isFree() {
        return this.holdCount == 0;
    }
    
    private boolean canUpdate() {
        return this.isFree() || this.ownerId == Thread.currentThread().getId();
    }
    
    public boolean isLockedByCurrentThread() {
        return this.holdCount != 0 && this.ownerId == Thread.currentThread().getId();
    }
    
    private RootReference<K, V> tryUpdate(final RootReference<K, V> rootReference) {
        assert this.canUpdate();
        return this.root.map.compareAndSetRoot(this, rootReference) ? rootReference : null;
    }
    
    long getVersion() {
        final RootReference<K, V> previous = this.previous;
        return (previous == null || previous.root != this.root || previous.appendCounter != this.appendCounter) ? this.version : previous.getVersion();
    }
    
    boolean hasChangesSince(final long n, final boolean b) {
        if (b) {
            if (this.root.isSaved()) {
                if (this.getAppendCounter() > 0) {
                    return true;
                }
            }
            else if (this.getTotalCount() > 0L) {
                return true;
            }
        }
        if (this.getVersion() <= n) {
            return false;
        }
        return true;
    }
    
    int getAppendCounter() {
        return this.appendCounter & 0xFF;
    }
    
    public boolean needFlush() {
        return this.appendCounter != 0;
    }
    
    public long getTotalCount() {
        return this.root.getTotalCount() + this.getAppendCounter();
    }
    
    @Override
    public String toString() {
        return "RootReference(" + System.identityHashCode(this.root) + ", v=" + this.version + ", owner=" + this.ownerId + ((this.ownerId == Thread.currentThread().getId()) ? "(current)" : "") + ", holdCnt=" + this.holdCount + ", keys=" + this.root.getTotalCount() + ", append=" + this.getAppendCounter() + ")";
    }
}
