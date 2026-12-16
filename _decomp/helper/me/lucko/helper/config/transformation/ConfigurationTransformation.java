// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Map;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.SortedMap;
import me.lucko.helper.config.ConfigurationNode;

public abstract class ConfigurationTransformation
{
    public static final Object WILDCARD_OBJECT;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static VersionedBuilder versionedBuilder() {
        return new VersionedBuilder();
    }
    
    public static ConfigurationTransformation chain(final ConfigurationTransformation... transformations) {
        return new ChainedConfigurationTransformation(transformations);
    }
    
    public abstract void apply(final ConfigurationNode node);
    
    static {
        WILDCARD_OBJECT = new Object();
    }
    
    public static final class Builder
    {
        private MoveStrategy strategy;
        private final SortedMap<Object[], TransformAction> actions;
        
        protected Builder() {
            this.strategy = MoveStrategy.OVERWRITE;
            this.actions = new TreeMap<Object[], TransformAction>(new NodePathComparator());
        }
        
        public Builder addAction(final Object[] path, final TransformAction action) {
            this.actions.put(path, action);
            return this;
        }
        
        public MoveStrategy getMoveStrategy() {
            return this.strategy;
        }
        
        public Builder setMoveStrategy(final MoveStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        
        public ConfigurationTransformation build() {
            return new SingleConfigurationTransformation(this.actions, this.strategy);
        }
    }
    
    public static final class VersionedBuilder
    {
        private Object[] versionKey;
        private final SortedMap<Integer, ConfigurationTransformation> versions;
        
        protected VersionedBuilder() {
            this.versionKey = new Object[] { "version" };
            this.versions = new TreeMap<Integer, ConfigurationTransformation>();
        }
        
        public VersionedBuilder setVersionKey(final Object... versionKey) {
            this.versionKey = Arrays.copyOf(versionKey, versionKey.length, (Class<? extends Object[]>)Object[].class);
            return this;
        }
        
        public VersionedBuilder addVersion(final int version, final ConfigurationTransformation transformation) {
            this.versions.put(version, transformation);
            return this;
        }
        
        public ConfigurationTransformation build() {
            return new VersionedTransformation(this.versionKey, this.versions);
        }
    }
    
    public static final class NodePath implements me.lucko.helper.config.transformation.NodePath
    {
        Object[] arr;
        
        NodePath() {
        }
        
        @Override
        public Object get(final int i) {
            return this.arr[i];
        }
        
        @Override
        public int size() {
            return this.arr.length;
        }
        
        @Override
        public Object[] getArray() {
            return Arrays.copyOf(this.arr, this.arr.length);
        }
        
        @Override
        public Iterator<Object> iterator() {
            return (Iterator<Object>)Iterators.forArray(this.arr);
        }
    }
}
