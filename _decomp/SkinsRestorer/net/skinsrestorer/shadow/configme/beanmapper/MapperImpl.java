// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import java.util.TreeMap;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import java.util.Optional;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.skinsrestorer.shadow.configme.beanmapper.propertydescription.BeanPropertyDescription;
import java.util.LinkedHashMap;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler.StandardLeafValueHandlers;
import net.skinsrestorer.shadow.configme.beanmapper.propertydescription.BeanDescriptionFactoryImpl;
import net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler.LeafValueHandler;
import net.skinsrestorer.shadow.configme.beanmapper.propertydescription.BeanDescriptionFactory;

public class MapperImpl implements Mapper
{
    public static final Object RETURN_NULL;
    private final BeanDescriptionFactory beanDescriptionFactory;
    private final LeafValueHandler leafValueHandler;
    
    public MapperImpl() {
        this(new BeanDescriptionFactoryImpl(), StandardLeafValueHandlers.getDefaultLeafValueHandler());
    }
    
    public MapperImpl(@NotNull final BeanDescriptionFactory beanDescriptionFactory, @NotNull final LeafValueHandler leafValueHandler) {
        this.beanDescriptionFactory = beanDescriptionFactory;
        this.leafValueHandler = leafValueHandler;
    }
    
    @NotNull
    protected final BeanDescriptionFactory getBeanDescriptionFactory() {
        return this.beanDescriptionFactory;
    }
    
    @NotNull
    protected final LeafValueHandler getLeafValueHandler() {
        return this.leafValueHandler;
    }
    
    @NotNull
    protected MappingContext createRootMappingContext(@NotNull final TypeInformation beanType, @NotNull final ConvertErrorRecorder errorRecorder) {
        return MappingContextImpl.createRoot(beanType, errorRecorder);
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        Object simpleValue = this.leafValueHandler.toExportValue(value);
        if (simpleValue != null || value == null) {
            return unwrapReturnNull(simpleValue);
        }
        simpleValue = this.createExportValueForSpecialTypes(value);
        if (simpleValue != null) {
            return unwrapReturnNull(simpleValue);
        }
        final Map<String, Object> mappedBean = new LinkedHashMap<String, Object>();
        for (final BeanPropertyDescription property : this.beanDescriptionFactory.getAllProperties(value.getClass())) {
            final Object exportValueOfProperty = this.toExportValue(property.getValue(value));
            if (exportValueOfProperty != null) {
                mappedBean.put(property.getName(), exportValueOfProperty);
            }
        }
        return mappedBean;
    }
    
    @Nullable
    protected Object createExportValueForSpecialTypes(@Nullable final Object value) {
        if (value instanceof Collection) {
            return ((Collection)value).stream().map((Function<? super Object, ?>)this::toExportValue).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        }
        if (value instanceof Map) {
            final Map<Object, Object> result = new LinkedHashMap<Object, Object>();
            for (final Map.Entry<?, ?> entry : ((Map)value).entrySet()) {
                result.put(entry.getKey(), this.toExportValue(entry.getValue()));
            }
            return result;
        }
        if (value instanceof Optional) {
            final Optional<?> optional = (Optional<?>)value;
            return optional.map((Function<?, ?>)this::toExportValue).orElse(MapperImpl.RETURN_NULL);
        }
        return null;
    }
    
    @Nullable
    protected static Object unwrapReturnNull(@Nullable final Object o) {
        return (o == MapperImpl.RETURN_NULL) ? null : o;
    }
    
    @Nullable
    @Override
    public Object convertToBean(@Nullable final Object value, @NotNull final TypeInformation beanType, @NotNull final ConvertErrorRecorder errorRecorder) {
        if (value == null) {
            return null;
        }
        return this.convertValueForType(this.createRootMappingContext(beanType, errorRecorder), value);
    }
    
    @Nullable
    protected Object convertValueForType(@NotNull final MappingContext context, @Nullable final Object value) {
        final Class<?> rawClass = context.getTypeInformation().getSafeToWriteClass();
        if (rawClass == null) {
            throw new ConfigMeMapperException(context, "Cannot determine required type");
        }
        Object result = this.leafValueHandler.convert(context.getTypeInformation(), value);
        if (result != null) {
            return result;
        }
        result = this.handleSpecialTypes(context, value);
        if (result != null) {
            return result;
        }
        return this.createBean(context, value);
    }
    
    @Nullable
    protected Object handleSpecialTypes(@NotNull final MappingContext context, @Nullable final Object value) {
        final Class<?> rawClass = context.getTypeInformation().getSafeToWriteClass();
        if (Collection.class.isAssignableFrom(rawClass)) {
            return this.createCollection(context, value);
        }
        if (Map.class.isAssignableFrom(rawClass)) {
            return this.createMap(context, value);
        }
        if (Optional.class.isAssignableFrom(rawClass)) {
            return this.createOptional(context, value);
        }
        return null;
    }
    
    @Nullable
    protected Collection createCollection(@NotNull final MappingContext context, @Nullable final Object value) {
        if (value instanceof Iterable) {
            final TypeInformation entryType = context.getGenericTypeInfoOrFail(0);
            final Collection result = this.createCollectionMatchingType(context);
            final int index = 0;
            for (final Object entry : (Iterable)value) {
                final Object convertedEntry = this.convertValueForType(context.createChild("[" + index + "]", entryType), entry);
                if (convertedEntry == null) {
                    context.registerError("Cannot convert value at index " + index);
                }
                else {
                    result.add(convertedEntry);
                }
            }
            return result;
        }
        return null;
    }
    
    @NotNull
    protected Collection createCollectionMatchingType(@NotNull final MappingContext mappingContext) {
        final Class<?> collectionType = mappingContext.getTypeInformation().getSafeToWriteClass();
        if (collectionType.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (collectionType.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        throw new ConfigMeMapperException(mappingContext, "Unsupported collection type '" + collectionType + "'");
    }
    
    @Nullable
    protected Map createMap(@NotNull final MappingContext context, @Nullable final Object value) {
        if (!(value instanceof Map)) {
            return null;
        }
        if (context.getGenericTypeInfoOrFail(0).getSafeToWriteClass() != String.class) {
            throw new ConfigMeMapperException(context, "The key type of maps may only be of String type");
        }
        final TypeInformation mapValueType = context.getGenericTypeInfoOrFail(1);
        final Map<String, ?> entries = (Map<String, ?>)value;
        final Map result = this.createMapMatchingType(context);
        for (final Map.Entry<String, ?> entry : entries.entrySet()) {
            final Object mappedValue = this.convertValueForType(context.createChild("[k=" + entry.getKey() + "]", mapValueType), entry.getValue());
            if (mappedValue == null) {
                context.registerError("Cannot map value for key " + entry.getKey());
            }
            else {
                result.put(entry.getKey(), mappedValue);
            }
        }
        return result;
    }
    
    @NotNull
    protected Map createMapMatchingType(@NotNull final MappingContext mappingContext) {
        final Class<?> mapType = mappingContext.getTypeInformation().getSafeToWriteClass();
        if (mapType.isAssignableFrom(LinkedHashMap.class)) {
            return new LinkedHashMap();
        }
        if (mapType.isAssignableFrom(TreeMap.class)) {
            return new TreeMap();
        }
        throw new ConfigMeMapperException(mappingContext, "Unsupported map type '" + mapType + "'");
    }
    
    @NotNull
    protected Object createOptional(@NotNull final MappingContext context, @Nullable final Object value) {
        final MappingContext childContext = context.createChild("[v]", context.getGenericTypeInfoOrFail(0));
        final Object result = this.convertValueForType(childContext, value);
        return Optional.ofNullable(result);
    }
    
    @Nullable
    protected Object createBean(@NotNull final MappingContext context, @Nullable final Object value) {
        if (!(value instanceof Map)) {
            return null;
        }
        final Collection<BeanPropertyDescription> properties = this.beanDescriptionFactory.getAllProperties(context.getTypeInformation().getSafeToWriteClass());
        if (properties.isEmpty()) {
            return null;
        }
        final Map<?, ?> entries = (Map<?, ?>)value;
        final Object bean = this.createBeanMatchingType(context);
        for (final BeanPropertyDescription property : properties) {
            final Object result = this.convertValueForType(context.createChild(property.getName(), property.getTypeInformation()), entries.get(property.getName()));
            if (result == null) {
                if (property.getValue(bean) == null) {
                    return null;
                }
                context.registerError("No value found, fallback to field default value");
            }
            else {
                property.setValue(bean, result);
            }
        }
        return bean;
    }
    
    @NotNull
    protected Object createBeanMatchingType(@NotNull final MappingContext mappingContext) {
        final Class<?> clazz = mappingContext.getTypeInformation().getSafeToWriteClass();
        try {
            return clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new ConfigMeMapperException(mappingContext, "Could not create object of type '" + clazz.getName() + "'. It is required to have a default constructor", e);
        }
    }
    
    static {
        RETURN_NULL = new Object();
    }
}
