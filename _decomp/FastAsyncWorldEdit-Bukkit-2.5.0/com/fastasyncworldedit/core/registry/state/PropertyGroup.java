// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.registry.state;

import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.function.Function;

public class PropertyGroup<G, A>
{
    public static final PropertyGroup<Integer, Integer> LEVEL;
    private final G defaultValue;
    private final PropertyFunction[] states;
    private static final Function VOID_FUNCTION;
    
    private PropertyGroup(final PropertyFunction[] states, final G defaultValue) {
        this.states = states;
        this.defaultValue = defaultValue;
    }
    
    public <B extends BlockStateHolder<B>> G get(final BlockStateHolder<B> state) {
        final BlockType type = state.getBlockType();
        final PropertyFunction func = this.states[type.getInternalId()];
        if (func == null) {
            return this.defaultValue;
        }
        final Object value = state.getState((Property<Object>)func.key);
        return (G)func.getFunc.apply((G)value);
    }
    
    public <B extends BlockStateHolder<B>> BlockStateHolder<B> set(BlockStateHolder<B> state, A value) {
        final BlockType type = state.getBlockType();
        final PropertyFunction func = this.states[type.getInternalId()];
        if (func != null) {
            value = (A)func.setFunc.apply((A)value);
            state = state.with(func.key, value);
        }
        return state;
    }
    
    static {
        LEVEL = new PropertyGroupBuilder().add(PropertyKey.LEVEL).add(PropertyKey.LAYERS, o -> o << 1, o -> o >> 1).setDefault(15).build();
        VOID_FUNCTION = (o -> o);
    }
    
    private static class PropertyFunction<G, A>
    {
        private final Function<A, A> setFunc;
        private final Function<G, G> getFunc;
        private final Property key;
        
        public PropertyFunction(final Property key, final Function<G, G> getProcessor, final Function<A, A> setProcessor) {
            this.key = key;
            this.getFunc = getProcessor;
            this.setFunc = setProcessor;
        }
    }
    
    public static class PropertyGroupBuilder<G, A>
    {
        private final List<Object[]> funcs;
        private G defaultValue;
        
        public PropertyGroupBuilder() {
            this.funcs = new ArrayList<Object[]>();
        }
        
        public PropertyGroupBuilder add(final PropertyKey key) {
            return this.add(key, null, null);
        }
        
        public PropertyGroupBuilder add(final PropertyKey key, Function<Object, G> getProcessor, Function<A, A> setProcessor) {
            if (getProcessor == null) {
                getProcessor = PropertyGroup.VOID_FUNCTION;
            }
            if (setProcessor == null) {
                setProcessor = PropertyGroup.VOID_FUNCTION;
            }
            final Object[] pf = { key, getProcessor, setProcessor };
            this.funcs.add(pf);
            return this;
        }
        
        public PropertyGroupBuilder setDefault(final G value) {
            this.defaultValue = value;
            return this;
        }
        
        public PropertyGroup build() {
            final PropertyFunction[] states = new PropertyFunction[BlockTypes.size()];
            for (final BlockType type : BlockTypesCache.values) {
                for (final Object[] func : this.funcs) {
                    final Property prop;
                    if ((prop = type.getProperty((PropertyKey)func[0])) != null) {
                        final PropertyFunction pf = new PropertyFunction(prop, (Function<G, G>)func[1], (Function<A, A>)func[2]);
                        states[type.getInternalId()] = pf;
                        break;
                    }
                }
            }
            return new PropertyGroup(states, (G)this.defaultValue);
        }
    }
}
