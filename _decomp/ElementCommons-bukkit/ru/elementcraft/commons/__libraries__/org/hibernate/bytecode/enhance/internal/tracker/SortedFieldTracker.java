// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;

public final class SortedFieldTracker implements DirtyTracker
{
    private String[] names;
    private boolean suspended;
    
    public SortedFieldTracker() {
        this.names = ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    @Override
    public void add(final String name) {
        if (this.suspended) {
            return;
        }
        int insert = 0;
        int low = 0;
        int high = this.names.length - 1;
        while (low <= high) {
            final int middle = low + (high - low) / 2;
            final int compare = this.names[middle].compareTo(name);
            if (compare > 0) {
                high = middle - 1;
                insert = middle;
            }
            else {
                if (compare >= 0) {
                    return;
                }
                low = (insert = middle + 1);
            }
        }
        final String[] newNames = new String[this.names.length + 1];
        System.arraycopy(this.names, 0, newNames, 0, insert);
        System.arraycopy(this.names, insert, newNames, insert + 1, this.names.length - insert);
        newNames[insert] = name;
        this.names = newNames;
    }
    
    @Override
    public boolean contains(final String name) {
        int low = 0;
        int high = this.names.length - 1;
        while (low <= high) {
            final int middle = low + (high - low) / 2;
            final int compare = this.names[middle].compareTo(name);
            if (compare > 0) {
                high = middle - 1;
            }
            else {
                if (compare >= 0) {
                    return true;
                }
                low = middle + 1;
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
