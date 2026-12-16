// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry.state;

import javax.annotation.Nullable;
import java.util.Locale;
import java.util.Arrays;
import java.util.List;
import com.sk89q.worldedit.util.Direction;

public class DirectionalProperty extends AbstractProperty<Direction>
{
    private final int[] map;
    
    private DirectionalProperty(final String name, final List<Direction> values, final int bitOffset) {
        super(name, values, bitOffset);
        Arrays.fill(this.map = new int[Direction.values().length], -1);
        for (int i = 0; i < values.size(); ++i) {
            this.map[values.get(i).ordinal()] = i;
        }
    }
    
    @Override
    public DirectionalProperty withOffset(final int bitOffset) {
        return new DirectionalProperty(this.getName(), this.getValues(), bitOffset);
    }
    
    @Override
    public int getIndex(final Direction value) {
        return this.map[value.ordinal()];
    }
    
    @Override
    public int getIndexFor(final CharSequence string) throws IllegalArgumentException {
        final Direction dir = Direction.get(string);
        if (dir == null) {
            return -1;
        }
        return this.getIndex(dir);
    }
    
    public DirectionalProperty(final String name, final List<Direction> values) {
        this(name, values, 0);
    }
    
    @Nullable
    @Override
    public Direction getValueFor(final String string) {
        final Direction direction = Direction.valueOf(string.toUpperCase(Locale.ROOT));
        if (!this.getValues().contains(direction)) {
            throw new IllegalArgumentException("Invalid direction value: " + string + ". Must be in " + this.getValues().toString());
        }
        return direction;
    }
}
