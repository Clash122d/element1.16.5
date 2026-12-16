// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.option;

import java.util.function.Consumer;
import java.util.TreeMap;
import java.util.Iterator;
import java.util.Collections;
import java.util.SortedMap;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Map;
import java.util.IdentityHashMap;

final class OptionStateImpl implements OptionState
{
    static final OptionState EMPTY;
    private final IdentityHashMap<Option<?>, Object> values;
    
    OptionStateImpl(final IdentityHashMap<Option<?>, Object> values) {
        this.values = new IdentityHashMap<Option<?>, Object>(values);
    }
    
    @Override
    public boolean has(@NotNull final Option<?> option) {
        return this.values.containsKey(Objects.requireNonNull(option, "flag"));
    }
    
    @Override
    public <V> V value(@NotNull final Option<V> option) {
        final V value = option.type().cast(this.values.get(Objects.requireNonNull(option, "flag")));
        return (value == null) ? option.defaultValue() : value;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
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
    
    static {
        EMPTY = new OptionStateImpl(new IdentityHashMap<Option<?>, Object>());
    }
    
    static final class VersionedImpl implements Versioned
    {
        private final SortedMap<Integer, OptionState> sets;
        private final int targetVersion;
        private final OptionState filtered;
        
        VersionedImpl(final SortedMap<Integer, OptionState> sets, final int targetVersion, final OptionState filtered) {
            this.sets = sets;
            this.targetVersion = targetVersion;
            this.filtered = filtered;
        }
        
        @Override
        public boolean has(@NotNull final Option<?> option) {
            return this.filtered.has(option);
        }
        
        @Override
        public <V> V value(@NotNull final Option<V> option) {
            return this.filtered.value(option);
        }
        
        @NotNull
        @Override
        public Map<Integer, OptionState> childStates() {
            return (Map<Integer, OptionState>)Collections.unmodifiableSortedMap((SortedMap<Integer, ?>)this.sets.headMap(this.targetVersion + 1));
        }
        
        @NotNull
        @Override
        public Versioned at(final int version) {
            return new VersionedImpl(this.sets, version, flattened(this.sets, version));
        }
        
        public static OptionState flattened(final SortedMap<Integer, OptionState> versions, final int targetVersion) {
            final Map<Integer, OptionState> applicable = versions.headMap(targetVersion + 1);
            final Builder builder = OptionState.optionState();
            for (final OptionState child : applicable.values()) {
                builder.values(child);
            }
            return builder.build();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final VersionedImpl that = (VersionedImpl)other;
            return this.targetVersion == that.targetVersion && Objects.equals(this.sets, that.sets) && Objects.equals(this.filtered, that.filtered);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.sets, this.targetVersion, this.filtered);
        }
        
        @Override
        public String toString() {
            return this.getClass().getSimpleName() + "{sets=" + this.sets + ", targetVersion=" + this.targetVersion + ", filtered=" + this.filtered + '}';
        }
    }
    
    static final class BuilderImpl implements Builder
    {
        private final IdentityHashMap<Option<?>, Object> values;
        
        BuilderImpl() {
            this.values = new IdentityHashMap<Option<?>, Object>();
        }
        
        @NotNull
        @Override
        public OptionState build() {
            if (this.values.isEmpty()) {
                return OptionStateImpl.EMPTY;
            }
            return new OptionStateImpl(this.values);
        }
        
        @NotNull
        @Override
        public <V> Builder value(@NotNull final Option<V> option, @NotNull final V value) {
            this.values.put(Objects.requireNonNull(option, "flag"), Objects.requireNonNull(value, "value"));
            return this;
        }
        
        @NotNull
        @Override
        public Builder values(@NotNull final OptionState existing) {
            if (existing instanceof OptionStateImpl) {
                this.values.putAll(((OptionStateImpl)existing).values);
            }
            else {
                if (!(existing instanceof VersionedImpl)) {
                    throw new IllegalArgumentException("existing set " + existing + " is of an unknown implementation type");
                }
                this.values.putAll(((OptionStateImpl)((VersionedImpl)existing).filtered).values);
            }
            return this;
        }
    }
    
    static final class VersionedBuilderImpl implements VersionedBuilder
    {
        private final Map<Integer, BuilderImpl> builders;
        
        VersionedBuilderImpl() {
            this.builders = new TreeMap<Integer, BuilderImpl>();
        }
        
        @Override
        public Versioned build() {
            if (this.builders.isEmpty()) {
                return new VersionedImpl(Collections.emptySortedMap(), 0, OptionState.emptyOptionState());
            }
            final SortedMap<Integer, OptionState> built = new TreeMap<Integer, OptionState>();
            for (final Map.Entry<Integer, BuilderImpl> entry : this.builders.entrySet()) {
                built.put(entry.getKey(), entry.getValue().build());
            }
            return new VersionedImpl(built, built.lastKey(), VersionedImpl.flattened(built, built.lastKey()));
        }
        
        @NotNull
        @Override
        public VersionedBuilder version(final int version, @NotNull final Consumer<Builder> versionBuilder) {
            Objects.requireNonNull(versionBuilder, "versionBuilder").accept(this.builders.computeIfAbsent(version, $ -> new BuilderImpl()));
            return this;
        }
    }
}
