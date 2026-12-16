// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.Optional;
import net.skinsrestorer.shadow.configme.properties.inlinearray.InlineArrayConverter;
import java.util.function.IntFunction;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import java.util.Collection;
import java.util.Set;
import java.util.List;
import java.util.regex.Pattern;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class PropertyInitializer
{
    protected PropertyInitializer() {
    }
    
    @NotNull
    public static Property<Boolean> newProperty(@NotNull final String path, final boolean defaultValue) {
        return new BooleanProperty(path, defaultValue);
    }
    
    @NotNull
    public static Property<Short> newProperty(@NotNull final String path, final short defaultValue) {
        return new ShortProperty(path, defaultValue);
    }
    
    @NotNull
    public static Property<Integer> newProperty(@NotNull final String path, final int defaultValue) {
        return new IntegerProperty(path, defaultValue);
    }
    
    @NotNull
    public static Property<Long> newProperty(@NotNull final String path, final long defaultValue) {
        return new LongProperty(path, defaultValue);
    }
    
    @NotNull
    public static Property<Double> newProperty(@NotNull final String path, final double defaultValue) {
        return new DoubleProperty(path, defaultValue);
    }
    
    @NotNull
    public static Property<String> newProperty(@NotNull final String path, @NotNull final String defaultValue) {
        return new StringProperty(path, defaultValue);
    }
    
    @NotNull
    public static <E extends Enum<E>> Property<E> newProperty(@NotNull final Class<E> clazz, @NotNull final String path, @NotNull final E defaultValue) {
        return new EnumProperty<E>(clazz, path, defaultValue);
    }
    
    @NotNull
    public static RegexProperty newRegexProperty(@NotNull final String path, @NotNull final String defaultRegexValue) {
        return new RegexProperty(path, defaultRegexValue);
    }
    
    @NotNull
    public static RegexProperty newRegexProperty(@NotNull final String path, @NotNull final Pattern defaultRegexValue) {
        return new RegexProperty(path, defaultRegexValue);
    }
    
    @NotNull
    public static Property<List<String>> newListProperty(@NotNull final String path, @NotNull final String... defaultValues) {
        return (Property<List<String>>)new StringListProperty(path, defaultValues);
    }
    
    @NotNull
    public static Property<List<String>> newListProperty(@NotNull final String path, @NotNull final List<String> defaultValues) {
        return (Property<List<String>>)new StringListProperty(path, defaultValues);
    }
    
    @NotNull
    public static Property<Set<String>> newSetProperty(@NotNull final String path, @NotNull final String... defaultValues) {
        return (Property<Set<String>>)new StringSetProperty(path, defaultValues);
    }
    
    @NotNull
    public static Property<Set<String>> newSetProperty(@NotNull final String path, @NotNull final Set<String> defaultValues) {
        return (Property<Set<String>>)new StringSetProperty(path, defaultValues);
    }
    
    @NotNull
    public static Property<Set<String>> newLowercaseStringSetProperty(@NotNull final String path, @NotNull final String... defaultValues) {
        return (Property<Set<String>>)new LowercaseStringSetProperty(path, defaultValues);
    }
    
    @NotNull
    public static Property<Set<String>> newLowercaseStringSetProperty(@NotNull final String path, @NotNull final Collection<String> defaultValues) {
        return (Property<Set<String>>)new LowercaseStringSetProperty(path, defaultValues);
    }
    
    @NotNull
    public static <B> Property<B> newBeanProperty(@NotNull final Class<B> beanClass, @NotNull final String path, @NotNull final B defaultValue) {
        return new BeanProperty<B>(beanClass, path, defaultValue);
    }
    
    public static <T> PropertyBuilder.TypeBasedPropertyBuilder<T> typeBasedProperty(@NotNull final PropertyType<T> type) {
        return new PropertyBuilder.TypeBasedPropertyBuilder<T>(type);
    }
    
    public static <T> PropertyBuilder.ListPropertyBuilder<T> listProperty(@NotNull final PropertyType<T> type) {
        return new PropertyBuilder.ListPropertyBuilder<T>(type);
    }
    
    public static <T> PropertyBuilder.SetPropertyBuilder<T> setProperty(@NotNull final PropertyType<T> type) {
        return new PropertyBuilder.SetPropertyBuilder<T>(type);
    }
    
    public static <T> PropertyBuilder.MapPropertyBuilder<T> mapProperty(@NotNull final PropertyType<T> type) {
        return new PropertyBuilder.MapPropertyBuilder<T>(type);
    }
    
    public static <T> PropertyBuilder.ArrayPropertyBuilder<T> arrayProperty(@NotNull final PropertyType<T> type, @NotNull final IntFunction<T[]> arrayProducer) {
        return new PropertyBuilder.ArrayPropertyBuilder<T>(type, arrayProducer);
    }
    
    public static <T> PropertyBuilder.InlineArrayPropertyBuilder<T> inlineArrayProperty(@NotNull final InlineArrayConverter<T> inlineConverter) {
        return new PropertyBuilder.InlineArrayPropertyBuilder<T>(inlineConverter);
    }
    
    @NotNull
    public static Property<Optional<Boolean>> optionalBooleanProperty(@NotNull final String path) {
        return new OptionalProperty<Boolean>(new BooleanProperty(path, false));
    }
    
    @NotNull
    public static Property<Optional<Integer>> optionalIntegerProperty(@NotNull final String path) {
        return new OptionalProperty<Integer>(new IntegerProperty(path, 0));
    }
    
    @NotNull
    public static Property<Optional<String>> optionalStringProperty(@NotNull final String path) {
        return new OptionalProperty<String>(new StringProperty(path, ""));
    }
    
    @NotNull
    public static <E extends Enum<E>> Property<Optional<E>> optionalEnumProperty(@NotNull final Class<E> clazz, @NotNull final String path) {
        return new OptionalProperty<E>(new EnumProperty<E>(clazz, path, clazz.getEnumConstants()[0]));
    }
}
