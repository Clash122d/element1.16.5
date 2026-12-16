// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry.state;

import javax.annotation.Nullable;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class IntegerProperty extends AbstractProperty<Integer>
{
    private final int[] map;
    
    public IntegerProperty(final String name, final List<Integer> values) {
        this(name, values, 0);
    }
    
    private IntegerProperty(final String name, final List<Integer> values, final int bitOffset) {
        super(name, values, bitOffset);
        final int max = Collections.max((Collection<? extends Integer>)values);
        this.map = new int[max + 1];
        for (int i = 0; i < values.size(); ++i) {
            this.map[values.get(i)] = i;
        }
    }
    
    @Override
    public IntegerProperty withOffset(final int bitOffset) {
        return new IntegerProperty(this.getName(), this.getValues(), bitOffset);
    }
    
    @Override
    public int getIndex(final Integer value) {
        try {
            return this.map[value];
        }
        catch (final IndexOutOfBoundsException ignored) {
            return -1;
        }
    }
    
    @Override
    public int getIndexFor(final CharSequence string) throws IllegalArgumentException {
        return this.map[StringMan.parseInt(string)];
    }
    
    @Nullable
    @Override
    public Integer getValueFor(final String string) {
        try {
            final int val = Integer.parseInt(string);
            if (val > 0 && val >= this.map.length) {
                throw new IllegalArgumentException("Invalid int value: " + string + ". Must be in " + this.getValues().toString());
            }
            return val;
        }
        catch (final NumberFormatException e) {
            throw new IllegalArgumentException("Invalid int value: " + string + ". Not an int.");
        }
    }
}
