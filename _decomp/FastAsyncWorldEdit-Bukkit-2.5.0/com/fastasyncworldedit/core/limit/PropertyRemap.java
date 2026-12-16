// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.limit;

import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.registry.state.Property;

record PropertyRemap<T>(Property<T> property, T oldValue, T newValue) {
    public <B extends BlockStateHolder<B>> B apply(B state) {
        if (!state.getBlockType().hasProperty(this.property.getKey())) {
            return state;
        }
        final T current = state.getState(this.property);
        if (current == this.oldValue) {
            state = state.with(this.property.getKey(), this.newValue);
        }
        return state;
    }
    
    public T apply(final BlockType type, final T value) {
        if (type.hasProperty(this.property.getKey())) {
            return (value == this.oldValue) ? this.newValue : value;
        }
        return value;
    }
}
