// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry.state;

import javax.annotation.Nullable;
import java.util.List;

public class BooleanProperty extends AbstractProperty<Boolean>
{
    private final int defaultIndex;
    
    public BooleanProperty(final String name, final List<Boolean> values) {
        this(name, values, 0);
    }
    
    private BooleanProperty(final String name, final List<Boolean> values, final int bitOffset) {
        super(name, values, bitOffset);
        this.defaultIndex = ((values.get(0) != (boolean)Boolean.TRUE) ? 1 : 0);
    }
    
    @Override
    public int getIndex(final Boolean value) {
        return value ? this.defaultIndex : (1 - this.defaultIndex);
    }
    
    @Override
    public BooleanProperty withOffset(final int bitOffset) {
        return new BooleanProperty(this.getName(), this.getValues(), bitOffset);
    }
    
    @Override
    public int getIndexFor(final CharSequence string) throws IllegalArgumentException {
        switch (string.charAt(0)) {
            case 't': {
                return this.defaultIndex;
            }
            case 'f': {
                return 1 - this.defaultIndex;
            }
            default: {
                return -1;
            }
        }
    }
    
    @Nullable
    @Override
    public Boolean getValueFor(final String string) {
        final boolean val = Boolean.parseBoolean(string);
        if (!this.getValues().contains(val)) {
            throw new IllegalArgumentException("Invalid boolean value: " + string + ". Must be in " + this.getValues().toString());
        }
        return val;
    }
}
