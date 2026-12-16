// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry.state;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnumProperty extends AbstractProperty<String>
{
    private final Map<CharSequence, Integer> offsets;
    
    public EnumProperty(final String name, final List<String> values) {
        this(name, values, 0);
    }
    
    private EnumProperty(final String name, final List<String> values, final int bitOffset) {
        super(name, values, bitOffset);
        this.offsets = new HashMap<CharSequence, Integer>();
        for (int i = 0; i < values.size(); ++i) {
            final String value = values.get(i).intern();
            values.set(i, value);
            this.offsets.put(value, i);
        }
    }
    
    @Override
    public EnumProperty withOffset(final int bitOffset) {
        return new EnumProperty(this.getName(), this.getValues(), bitOffset);
    }
    
    @Override
    public int getIndexFor(final CharSequence string) throws IllegalArgumentException {
        final Integer value = this.offsets.get(string);
        return (value == null) ? -1 : value;
    }
    
    @Nullable
    @Override
    public String getValueFor(final String string) {
        final Integer offset = this.offsets.get(string);
        if (offset == null) {
            throw new IllegalArgumentException("Invalid value: " + string + ". Must be in " + this.getValues().toString());
        }
        return this.getValues().get(offset);
    }
}
