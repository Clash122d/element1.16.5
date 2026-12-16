// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.option;

import java.util.function.Consumer;
import java.util.TreeMap;
import com.earth2me.essentials.libs.kyori.option.value.ValueSource;
import java.util.Iterator;
import java.util.Collections;
import java.util.SortedMap;
import java.util.Objects;
import java.util.Map;
import java.util.IdentityHashMap;

final class OptionStateImpl implements OptionState
{
    private final OptionSchema schema;
    private final IdentityHashMap<Option<?>, Object> values;
    
    OptionStateImpl(final OptionSchema schema, final IdentityHashMap<Option<?>, Object> values) {
        this.schema = schema;
        this.values = new IdentityHashMap<Option<?>, Object>(values);
    }
    
    @Override
    public OptionSchema schema() {
        return this.schema;
    }
    
    @Override
    public boolean has(final Option<?> option) {
        return this.values.containsKey(Objects.requireNonNull(option, "flag"));
    }
    
    @Override
    public <V> V value(final Option<V> option) {
        final V value = option.valueType().type().cast(this.values.get(Objects.requireNonNull(option, "flag")));
        return (value == null) ? option.defaultValue() : value;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final OptionStateImpl that = (OptionStateImpl)other;
        return Objects.equals(this.values, that.values);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.values);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{values=" + this.values + '}';
    }
    
    static final class VersionedImpl implements Versioned
    {
        private final OptionSchema schema;
        private final SortedMap<Integer, OptionState> sets;
        private final int targetVersion;
        private final OptionState filtered;
        
        VersionedImpl(final OptionSchema schema, final SortedMap<Integer, OptionState> sets, final int targetVersion, final OptionState filtered) {
            this.schema = schema;
            this.sets = sets;
            this.targetVersion = targetVersion;
            this.filtered = filtered;
        }
        
        @Override
        public OptionSchema schema() {
            return this.schema;
        }
        
        @Override
        public boolean has(final Option<?> option) {
            return this.filtered.has(option);
        }
        
        @Override
        public <V> V value(final Option<V> option) {
            return this.filtered.value(option);
        }
        
        @Override
        public Map<Integer, OptionState> childStates() {
            return (Map<Integer, OptionState>)Collections.unmodifiableSortedMap((SortedMap<Integer, ?>)this.sets.headMap(this.targetVersion + 1));
        }
        
        @Override
        public Versioned at(final int version) {
            return new VersionedImpl(this.schema, this.sets, version, flattened(this.schema, this.sets, version));
        }
        
        public static OptionState flattened(final OptionSchema schema, final SortedMap<Integer, OptionState> versions, final int targetVersion) {
            final Map<Integer, OptionState> applicable = versions.headMap(targetVersion + 1);
            final Builder builder = schema.stateBuilder();
            for (final OptionState child : applicable.values()) {
                builder.values(child);
            }
            return builder.build();
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final VersionedImpl that = (VersionedImpl)other;
            return this.targetVersion == that.targetVersion && Objects.equals(this.schema, that.schema) && Objects.equals(this.sets, that.sets) && Objects.equals(this.filtered, that.filtered);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.schema, this.sets, this.targetVersion, this.filtered);
        }
        
        @Override
        public String toString() {
            return this.getClass().getSimpleName() + "{schema=" + this.schema + ", sets=" + this.sets + ", targetVersion=" + this.targetVersion + ", filtered=" + this.filtered + '}';
        }
    }
    
    static final class BuilderImpl implements Builder
    {
        private final OptionSchema schema;
        private final IdentityHashMap<Option<?>, Object> values;
        
        BuilderImpl(final OptionSchema schema) {
            this.values = new IdentityHashMap<Option<?>, Object>();
            this.schema = schema;
        }
        
        @Override
        public OptionState build() {
            if (this.values.isEmpty()) {
                return this.schema.emptyState();
            }
            return new OptionStateImpl(this.schema, this.values);
        }
        
        @Override
        public <V> Builder value(final Option<V> option, final V value) {
            if (!this.schema.has(Objects.requireNonNull(option, "option"))) {
                throw new IllegalStateException("Option '" + option.id() + "' was not present in active schema");
            }
            if (value == null) {
                this.values.remove(option);
            }
            else {
                this.values.put(option, value);
            }
            return this;
        }
        
        private void putAll(final Map<Option<?>, Object> values) {
            for (final Map.Entry<Option<?>, Object> entry : values.entrySet()) {
                if (!this.schema.has(entry.getKey())) {
                    throw new IllegalStateException("Option '" + entry.getKey().id() + "' was not present in active schema");
                }
                this.values.put(entry.getKey(), entry.getValue());
            }
        }
        
        @Override
        public Builder values(final OptionState existing) {
            if (existing instanceof OptionStateImpl) {
                this.putAll(((OptionStateImpl)existing).values);
            }
            else {
                if (!(existing instanceof VersionedImpl)) {
                    throw new IllegalArgumentException("existing set " + existing + " is of an unknown implementation type");
                }
                this.putAll(((OptionStateImpl)((VersionedImpl)existing).filtered).values);
            }
            return this;
        }
        
        @Override
        public Builder values(final ValueSource source) {
            for (final Option<?> opt : this.schema.knownOptions()) {
                final Object value = source.value(opt);
                if (value != null) {
                    this.values.put(opt, value);
                }
            }
            return this;
        }
    }
    
    static final class VersionedBuilderImpl implements VersionedBuilder
    {
        private final OptionSchema schema;
        private final Map<Integer, BuilderImpl> builders;
        
        VersionedBuilderImpl(final OptionSchema schema) {
            this.builders = new TreeMap<Integer, BuilderImpl>();
            this.schema = schema;
        }
        
        @Override
        public Versioned build() {
            if (this.builders.isEmpty()) {
                return new VersionedImpl(this.schema, Collections.emptySortedMap(), 0, this.schema.emptyState());
            }
            final SortedMap<Integer, OptionState> built = new TreeMap<Integer, OptionState>();
            for (final Map.Entry<Integer, BuilderImpl> entry : this.builders.entrySet()) {
                built.put(entry.getKey(), entry.getValue().build());
            }
            return new VersionedImpl(this.schema, built, built.lastKey(), VersionedImpl.flattened(this.schema, built, built.lastKey()));
        }
        
        @Override
        public VersionedBuilder version(final int version, final Consumer<Builder> versionBuilder) {
            Objects.requireNonNull(versionBuilder, "versionBuilder").accept(this.builders.computeIfAbsent(version, $ -> new BuilderImpl(this.schema)));
            return this;
        }
    }
}
