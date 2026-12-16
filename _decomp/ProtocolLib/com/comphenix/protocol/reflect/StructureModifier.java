// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect;

import java.util.function.Supplier;
import com.google.common.collect.HashBasedTable;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.lang.reflect.ParameterizedType;
import java.util.Collections;
import java.util.function.UnaryOperator;
import java.util.Optional;
import java.lang.ref.SoftReference;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import java.util.Iterator;
import com.comphenix.protocol.injector.StructureCache;
import com.comphenix.protocol.reflect.instances.BannedGenerator;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.instances.InstanceProvider;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.lang.ref.Reference;
import com.google.common.collect.Table;
import java.util.Map;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.List;
import com.comphenix.protocol.reflect.instances.DefaultInstances;

public class StructureModifier<T>
{
    private static final DefaultInstances DEFAULT_GENERATOR;
    private static final StructureModifier<Object> NO_OP_MODIFIER;
    protected Object target;
    protected Class<?> targetType;
    protected Class<?> fieldType;
    protected List<FieldAccessor> accessors;
    protected EquivalentConverter<T> converter;
    protected Map<FieldAccessor, Integer> defaultFields;
    protected Map<Class<?>, StructureModifier<?>> subtypeCache;
    protected boolean customConvertHandling;
    private static final ThreadLocal<Table<Class<?>, Class<?>, Reference<List<FieldAccessor>>>> fieldCacheLocal;
    private static final Class<?> NULL_CACHE_CLASS_REPLACEMENT;
    
    public StructureModifier(final Class<?> targetType) {
        this(targetType, Object.class, true);
    }
    
    public StructureModifier(final Class<?> targetType, final Class<?> superclassExclude, final boolean requireDefault) {
        this.accessors = new ArrayList<FieldAccessor>();
        final List<FieldAccessor> fields = getFields(targetType, superclassExclude);
        final Map<FieldAccessor, Integer> defaults = requireDefault ? generateDefaultFields(fields) : new HashMap<FieldAccessor, Integer>();
        this.initialize(targetType, Object.class, fields, defaults, null, new HashMap<Class<?>, StructureModifier<?>>());
    }
    
    protected StructureModifier() {
        this.accessors = new ArrayList<FieldAccessor>();
    }
    
    private static DefaultInstances getDefaultGenerator() {
        final List<InstanceProvider> providers = new ArrayList<InstanceProvider>();
        providers.add(new BannedGenerator((Class<?>[])new Class[] { MinecraftReflection.getItemStackClass(), MinecraftReflection.getBlockClass() }));
        providers.addAll((Collection<? extends InstanceProvider>)DefaultInstances.DEFAULT.getRegistered());
        return DefaultInstances.fromCollection(providers);
    }
    
    private static Map<FieldAccessor, Integer> generateDefaultFields(final Collection<FieldAccessor> fields) {
        int currentFieldIndex = 0;
        final Map<FieldAccessor, Integer> requireDefaults = new HashMap<FieldAccessor, Integer>();
        for (final FieldAccessor accessor : fields) {
            final Field field = accessor.getField();
            if (!field.getType().isPrimitive() && StructureCache.canCreateInstance(field.getType())) {
                requireDefaults.put(accessor, currentFieldIndex);
            }
            ++currentFieldIndex;
        }
        return requireDefaults;
    }
    
    private static List<FieldAccessor> getFields(final Class<?> type, final Class<?> superclassExclude) {
        if (type == null) {
            throw new IllegalArgumentException("Type cannot be NULL.");
        }
        final Table<Class<?>, Class<?>, Reference<List<FieldAccessor>>> fieldCache = StructureModifier.fieldCacheLocal.get();
        final Class<?> superclassKey = (superclassExclude == null) ? StructureModifier.NULL_CACHE_CLASS_REPLACEMENT : superclassExclude;
        final Reference<List<FieldAccessor>> cacheEntryReference = (Reference<List<FieldAccessor>>)fieldCache.get((Object)type, (Object)superclassKey);
        if (cacheEntryReference != null) {
            final List<FieldAccessor> cacheEntry = cacheEntryReference.get();
            if (cacheEntry != null) {
                return cacheEntry;
            }
        }
        final List<FieldAccessor> accessors = FuzzyReflection.fromClass(type, true).getDeclaredFields(superclassExclude).stream().filter(field -> !Modifier.isStatic(field.getModifiers())).map((Function<? super Object, ?>)Accessors::getFieldAccessor).collect((Collector<? super Object, ?, List<FieldAccessor>>)Collectors.toList());
        fieldCache.put((Object)type, (Object)superclassKey, (Object)new SoftReference(accessors));
        fieldCache.cellSet().removeIf(entry -> ((Reference)entry.getValue()).get() == null);
        return accessors;
    }
    
    protected void initialize(final StructureModifier<T> other) {
        this.initialize(other.targetType, other.fieldType, other.accessors, other.defaultFields, other.converter, other.subtypeCache);
    }
    
    protected void initialize(final Class<?> targetType, final Class<?> fieldType, final List<FieldAccessor> data, final Map<FieldAccessor, Integer> defaultFields, final EquivalentConverter<T> converter, final Map<Class<?>, StructureModifier<?>> subTypeCache) {
        this.targetType = targetType;
        this.fieldType = fieldType;
        this.accessors = data;
        this.defaultFields = defaultFields;
        this.converter = converter;
        this.subtypeCache = subTypeCache;
    }
    
    public T read(final int fieldIndex) throws FieldAccessException {
        final FieldAccessor accessor = this.findFieldAccessor(fieldIndex);
        if (accessor == null) {
            throw FieldAccessException.fromFormat("Field index %d is out of bounds for length %s", fieldIndex, this.accessors.size());
        }
        return this.readInternal(accessor);
    }
    
    public T readSafely(final int fieldIndex) throws FieldAccessException {
        return this.readInternal(this.findFieldAccessor(fieldIndex));
    }
    
    public Optional<T> optionRead(final int fieldIndex) {
        return Optional.ofNullable(this.readSafely(fieldIndex));
    }
    
    private T readInternal(final FieldAccessor accessor) {
        if (accessor == null) {
            return null;
        }
        final Object fieldValue = accessor.get(this.target);
        return (T)(this.needConversion() ? this.converter.getSpecific(fieldValue) : fieldValue);
    }
    
    public StructureModifier<T> write(final int fieldIndex, final T value) throws FieldAccessException {
        final FieldAccessor accessor = this.findFieldAccessor(fieldIndex);
        if (accessor == null) {
            throw FieldAccessException.fromFormat("Field index %d is out of bounds for length %s", fieldIndex, this.accessors.size());
        }
        return this.writeInternal(accessor, value);
    }
    
    public StructureModifier<T> writeSafely(final int fieldIndex, final T value) throws FieldAccessException {
        final FieldAccessor accessor = this.findFieldAccessor(fieldIndex);
        return this.writeInternal(accessor, value);
    }
    
    public StructureModifier<T> modify(final int fieldIndex, final UnaryOperator<T> select) throws FieldAccessException {
        final T value = this.read(fieldIndex);
        return this.write(fieldIndex, select.apply(value));
    }
    
    private StructureModifier<T> writeInternal(final FieldAccessor accessor, final T value) throws FieldAccessException {
        if (accessor == null) {
            return this;
        }
        final Object fieldValue = this.needConversion() ? this.converter.getGeneric(value) : value;
        accessor.set(this.target, fieldValue);
        return this;
    }
    
    protected FieldAccessor findFieldAccessor(final int fieldIndex) {
        if (this.target == null) {
            throw new IllegalStateException("Cannot read from modifier which has no target!");
        }
        if (fieldIndex < 0 || fieldIndex >= this.accessors.size()) {
            return null;
        }
        return this.accessors.get(fieldIndex);
    }
    
    private boolean needConversion() {
        return this.converter != null && !this.customConvertHandling;
    }
    
    public StructureModifier<T> writeDefaults() throws FieldAccessException {
        for (final FieldAccessor accessor : this.defaultFields.keySet()) {
            final Field field = accessor.getField();
            if (field.getType().getCanonicalName().equals("net.md_5.bungee.api.chat.BaseComponent[]")) {
                accessor.set(this.target, null);
            }
            else {
                final Object value = StructureCache.newInstance(field.getType());
                accessor.set(this.target, value);
            }
        }
        return this;
    }
    
    public Class<?> getFieldType() {
        return this.fieldType;
    }
    
    public Class<?> getTargetType() {
        return this.targetType;
    }
    
    public Object getTarget() {
        return this.target;
    }
    
    public int size() {
        return this.accessors.size();
    }
    
    public List<FieldAccessor> getFields() {
        return Collections.unmodifiableList((List<? extends FieldAccessor>)this.accessors);
    }
    
    public Field getField(final int fieldIndex) {
        final FieldAccessor accessor = this.findFieldAccessor(fieldIndex);
        if (accessor == null) {
            throw new IllegalArgumentException(String.format("Field index %d is out of bounds for length %s", fieldIndex, this.accessors.size()));
        }
        return accessor.getField();
    }
    
    public List<T> getValues() throws FieldAccessException {
        final List<T> values = new ArrayList<T>();
        for (int i = 0; i < this.size(); ++i) {
            values.add(this.readSafely(i));
        }
        return values;
    }
    
    public <R> StructureModifier<R> withType(final Class<?> fieldType) {
        return this.withType(fieldType, (EquivalentConverter<R>)null);
    }
    
    public <R> StructureModifier<R> withType(final Class<?> fieldType, final EquivalentConverter<R> converter) {
        return this.withParamType(fieldType, converter, (Class<?>[])new Class[0]);
    }
    
    public <R> StructureModifier<R> withParamType(final Class<?> fieldType, final EquivalentConverter<R> converter, final Class<?>... paramTypes) {
        if (fieldType == null) {
            return (StructureModifier<R>)StructureModifier.NO_OP_MODIFIER;
        }
        StructureModifier<R> result = (StructureModifier<R>)this.subtypeCache.get(fieldType);
        if (result == null) {
            final List<FieldAccessor> fields = new ArrayList<FieldAccessor>();
            final Map<FieldAccessor, Integer> defaults = new HashMap<FieldAccessor, Integer>();
            for (int i = 0; i < this.accessors.size(); ++i) {
                final FieldAccessor accessor = this.accessors.get(i);
                final Field field = accessor.getField();
                if (fieldType.isAssignableFrom(field.getType())) {
                    if (paramTypes.length > 0) {
                        final Type generic = field.getGenericType();
                        if (!(generic instanceof ParameterizedType)) {
                            continue;
                        }
                        final ParameterizedType parameterized = (ParameterizedType)generic;
                        if (!Arrays.equals(parameterized.getActualTypeArguments(), paramTypes)) {
                            continue;
                        }
                    }
                    fields.add(accessor);
                    if (this.defaultFields.containsKey(accessor)) {
                        defaults.put(accessor, i);
                    }
                }
            }
            result = this.withFieldType(fieldType, fields, defaults);
            this.subtypeCache.put(fieldType, result);
        }
        result = result.withTarget(this.target);
        result.converter = converter;
        return result;
    }
    
    protected <V> StructureModifier<V> withFieldType(final Class<?> fieldType, final List<FieldAccessor> filtered, final Map<FieldAccessor, Integer> defaults) {
        return this.withFieldType(fieldType, filtered, defaults, (EquivalentConverter<V>)null);
    }
    
    protected <V> StructureModifier<V> withFieldType(final Class<?> fieldType, final List<FieldAccessor> filtered, final Map<FieldAccessor, Integer> defaults, final EquivalentConverter<V> converter) {
        final StructureModifier<V> result = new StructureModifier<V>();
        result.initialize(this.targetType, fieldType, filtered, defaults, converter, new HashMap<Class<?>, StructureModifier<?>>());
        return result;
    }
    
    public StructureModifier<T> withTarget(final Object target) {
        final StructureModifier<T> copy = new StructureModifier<T>();
        copy.initialize(this);
        copy.target = target;
        return copy;
    }
    
    private <V> StructureModifier<V> withConverter(final EquivalentConverter<V> converter) {
        final StructureModifier<V> copy = this.withTarget(this.target);
        copy.setConverter(converter);
        return copy;
    }
    
    protected void setConverter(final EquivalentConverter<T> converter) {
        this.converter = converter;
    }
    
    @Override
    public String toString() {
        return "StructureModifier[fieldType=" + this.fieldType + ", data=" + this.accessors + "]";
    }
    
    static {
        DEFAULT_GENERATOR = getDefaultGenerator();
        NO_OP_MODIFIER = new StructureModifier<Object>() {
            @Override
            public Object read(final int fieldIndex) throws FieldAccessException {
                return null;
            }
            
            @Override
            public StructureModifier<Object> write(final int fieldIndex, final Object value) throws FieldAccessException {
                return this;
            }
            
            @Override
            protected FieldAccessor findFieldAccessor(final int fieldIndex) {
                return null;
            }
        };
        fieldCacheLocal = ThreadLocal.withInitial((Supplier<? extends Table<Class<?>, Class<?>, Reference<List<FieldAccessor>>>>)HashBasedTable::create);
        NULL_CACHE_CLASS_REPLACEMENT = Void.class;
    }
}
