// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Arrays;
import java.util.List;
import net.skinsrestorer.shadow.configme.properties.inlinearray.InlineArrayConverter;
import java.util.function.IntFunction;
import java.util.LinkedHashMap;
import java.util.Map;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;

public abstract class PropertyBuilder<K, T, B extends PropertyBuilder<K, T, B>>
{
    private String path;
    private T defaultValue;
    private PropertyType<K> type;
    
    public PropertyBuilder(@NotNull final PropertyType<K> type) {
        this.type = type;
    }
    
    @NotNull
    public B path(@NotNull final String path) {
        this.path = path;
        return (B)this;
    }
    
    @NotNull
    public B defaultValue(@NotNull final T defaultValue) {
        this.defaultValue = defaultValue;
        return (B)this;
    }
    
    @NotNull
    public abstract Property<T> build();
    
    @NotNull
    protected final String getPath() {
        return this.path;
    }
    
    @NotNull
    protected final T getDefaultValue() {
        return this.defaultValue;
    }
    
    @NotNull
    protected final PropertyType<K> getType() {
        return this.type;
    }
    
    public static class MapPropertyBuilder<T> extends PropertyBuilder<T, Map<String, T>, MapPropertyBuilder<T>>
    {
        public MapPropertyBuilder(@NotNull final PropertyType<T> type) {
            super(type);
            this.defaultValue(new LinkedHashMap<String, T>());
        }
        
        @NotNull
        public MapPropertyBuilder<T> defaultEntry(@NotNull final String key, @NotNull final T value) {
            this.getDefaultValue().put(key, value);
            return this;
        }
        
        @NotNull
        @Override
        public MapProperty<T> build() {
            return new MapProperty<T>(this.getPath(), this.getDefaultValue(), this.getType());
        }
    }
    
    public static class TypeBasedPropertyBuilder<T> extends PropertyBuilder<T, T, TypeBasedPropertyBuilder<T>>
    {
        private CreateFunction<T, T> createFunction;
        
        public TypeBasedPropertyBuilder(@NotNull final PropertyType<T> type) {
            super(type);
            this.createFunction = TypeBasedProperty::new;
        }
        
        @NotNull
        public TypeBasedPropertyBuilder<T> createFunction(@NotNull final CreateFunction<T, T> createFunction) {
            this.createFunction = createFunction;
            return this;
        }
        
        @NotNull
        @Override
        public Property<T> build() {
            return this.createFunction.apply(this.getPath(), this.getDefaultValue(), this.getType());
        }
    }
    
    public static class ArrayPropertyBuilder<T> extends PropertyBuilder<T, T[], ArrayPropertyBuilder<T>>
    {
        private final IntFunction<T[]> arrayProducer;
        
        public ArrayPropertyBuilder(@NotNull final PropertyType<T> type, @NotNull final IntFunction<T[]> arrayProducer) {
            super(type);
            this.arrayProducer = arrayProducer;
        }
        
        @NotNull
        @Override
        public ArrayPropertyBuilder<T> defaultValue(@NotNull final T... defaultValue) {
            return super.defaultValue(defaultValue);
        }
        
        @NotNull
        @Override
        public Property<T[]> build() {
            return (Property<T[]>)new ArrayProperty(this.getPath(), this.getDefaultValue(), this.getType(), (IntFunction<Object[]>)this.arrayProducer);
        }
    }
    
    public static class InlineArrayPropertyBuilder<T> extends PropertyBuilder<T, T[], InlineArrayPropertyBuilder<T>>
    {
        private InlineArrayConverter<T> inlineConverter;
        
        public InlineArrayPropertyBuilder(@NotNull final InlineArrayConverter<T> inlineConverter) {
            super(null);
            this.inlineConverter = inlineConverter;
        }
        
        @NotNull
        @Override
        public InlineArrayPropertyBuilder<T> defaultValue(@NotNull final T... defaultValue) {
            return super.defaultValue(defaultValue);
        }
        
        @NotNull
        @Override
        public Property<T[]> build() {
            return (Property<T[]>)new InlineArrayProperty(this.getPath(), this.getDefaultValue(), (InlineArrayConverter<Object>)this.inlineConverter);
        }
    }
    
    public static class ListPropertyBuilder<T> extends PropertyBuilder<T, List<T>, ListPropertyBuilder<T>>
    {
        public ListPropertyBuilder(@NotNull final PropertyType<T> type) {
            super(type);
        }
        
        @NotNull
        public ListPropertyBuilder<T> defaultValue(@NotNull final T... defaultValue) {
            return super.defaultValue(Arrays.asList(defaultValue));
        }
        
        @NotNull
        @Override
        public Property<List<T>> build() {
            return (Property<List<T>>)new ListProperty(this.getPath(), this.getType(), this.getDefaultValue());
        }
    }
    
    public static class SetPropertyBuilder<T> extends PropertyBuilder<T, Set<T>, SetPropertyBuilder<T>>
    {
        public SetPropertyBuilder(@NotNull final PropertyType<T> type) {
            super(type);
        }
        
        @NotNull
        public SetPropertyBuilder<T> defaultValue(@NotNull final T... defaultValue) {
            final Set<T> defaultSet = Arrays.stream(defaultValue).collect((Collector<? super T, ?, Set<T>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
            return super.defaultValue(defaultSet);
        }
        
        @NotNull
        @Override
        public Property<Set<T>> build() {
            return (Property<Set<T>>)new SetProperty(this.getPath(), this.getType(), this.getDefaultValue());
        }
    }
    
    @FunctionalInterface
    public interface CreateFunction<K, T>
    {
        @NotNull
        Property<T> apply(@NotNull final String p0, @NotNull final T p1, @NotNull final PropertyType<K> p2);
    }
}
