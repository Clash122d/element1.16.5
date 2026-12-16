// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;

public final class SimpleFieldTracker implements DirtyTracker
{
    private String[] names;
    private boolean suspended;
    
    public SimpleFieldTracker() {
        this.names = ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    @Override
    public void add(final String name) {
        if (this.suspended) {
            return;
        }
        if (!this.contains(name)) {
            (this.names = Arrays.copyOf(this.names, this.names.length + 1))[this.names.length - 1] = name;
        }
    }
    
    @Override
    public boolean contains(final String name) {
        for (final String existing : this.names) {
            if (existing.equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void clear() {
        if (!this.isEmpty()) {
            this.names = ArrayHelper.EMPTY_STRING_ARRAY;
        }
    }
    
    @Override
    public boolean isEmpty() {
        return this.names.length == 0;
    }
    
    @Override
    public String[] get() {
        return this.names;
    }
    
    @Override
    public void suspend(final boolean suspend) {
        this.suspended = suspend;
    }
}
