// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;

public final class SimpleCollectionTracker implements CollectionTracker
{
    private String[] names;
    private int[] sizes;
    
    public SimpleCollectionTracker() {
        this.names = ArrayHelper.EMPTY_STRING_ARRAY;
        this.sizes = ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    @Override
    public void add(final String name, final int size) {
        for (int i = 0; i < this.names.length; ++i) {
            if (this.names[i].equals(name)) {
                this.sizes[i] = size;
                return;
            }
        }
        (this.names = Arrays.copyOf(this.names, this.names.length + 1))[this.names.length - 1] = name;
        (this.sizes = Arrays.copyOf(this.sizes, this.sizes.length + 1))[this.sizes.length - 1] = size;
    }
    
    @Override
    public int getSize(final String name) {
        for (int i = 0; i < this.names.length; ++i) {
            if (name.equals(this.names[i])) {
                return this.sizes[i];
            }
        }
        return -1;
    }
}
