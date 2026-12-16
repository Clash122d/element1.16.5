// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.propertydescription;

import java.util.Collections;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Comparator;
import java.util.ArrayList;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.configme.beanmapper.ExportName;
import java.util.Set;
import net.skinsrestorer.shadow.configme.beanmapper.ConfigMeMapperException;
import java.util.HashSet;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.beans.PropertyDescriptor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.Collection;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BeanDescriptionFactoryImpl implements BeanDescriptionFactory
{
    private final Map<Class<?>, List<BeanPropertyDescription>> classProperties;
    
    public BeanDescriptionFactoryImpl() {
        this.classProperties = new HashMap<Class<?>, List<BeanPropertyDescription>>();
    }
    
    @NotNull
    @Override
    public Collection<BeanPropertyDescription> getAllProperties(@NotNull final Class<?> clazz) {
        return this.classProperties.computeIfAbsent(clazz, this::collectAllProperties);
    }
    
    @NotNull
    protected List<BeanPropertyDescription> collectAllProperties(@NotNull final Class<?> clazz) {
        final List<PropertyDescriptor> descriptors = this.getWritableProperties(clazz);
        final List<BeanPropertyDescription> properties = descriptors.stream().map((Function<? super Object, ?>)this::convert).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<BeanPropertyDescription>>)Collectors.toList());
        this.validateProperties(clazz, properties);
        return properties;
    }
    
    @Nullable
    protected BeanPropertyDescription convert(@NotNull final PropertyDescriptor descriptor) {
        if (Boolean.TRUE.equals(descriptor.getValue("transient"))) {
            return null;
        }
        return new BeanPropertyDescriptionImpl(this.getPropertyName(descriptor), this.createTypeInfo(descriptor), descriptor.getReadMethod(), descriptor.getWriteMethod());
    }
    
    protected void validateProperties(@NotNull final Class<?> clazz, @NotNull final Collection<BeanPropertyDescription> properties) {
        final Set<String> names = new HashSet<String>(properties.size());
        properties.forEach(property -> {
            if (property.getName().isEmpty()) {
                new ConfigMeMapperException("Custom name of " + property + " may not be empty");
                throw;
            }
            else if (!names.add(property.getName())) {
                new ConfigMeMapperException(clazz + " has multiple properties with name '" + property.getName() + "'");
                throw;
            }
        });
    }
    
    @NotNull
    protected String getPropertyName(@NotNull final PropertyDescriptor descriptor) {
        if (descriptor.getReadMethod().isAnnotationPresent(ExportName.class)) {
            return descriptor.getReadMethod().getAnnotation(ExportName.class).value();
        }
        if (descriptor.getWriteMethod().isAnnotationPresent(ExportName.class)) {
            return descriptor.getWriteMethod().getAnnotation(ExportName.class).value();
        }
        return descriptor.getName();
    }
    
    @NotNull
    protected TypeInformation createTypeInfo(@NotNull final PropertyDescriptor descriptor) {
        return new TypeInformation(descriptor.getWriteMethod().getGenericParameterTypes()[0]);
    }
    
    @NotNull
    protected List<PropertyDescriptor> getWritableProperties(@NotNull final Class<?> clazz) {
        PropertyDescriptor[] descriptors;
        try {
            descriptors = Introspector.getBeanInfo(clazz).getPropertyDescriptors();
        }
        catch (final IntrospectionException e) {
            throw new IllegalStateException(e);
        }
        final List<PropertyDescriptor> writableProperties = new ArrayList<PropertyDescriptor>(descriptors.length);
        for (final PropertyDescriptor descriptor : descriptors) {
            if (descriptor.getWriteMethod() != null && descriptor.getReadMethod() != null) {
                writableProperties.add(descriptor);
            }
        }
        return this.sortPropertiesList(clazz, writableProperties);
    }
    
    @NotNull
    protected List<PropertyDescriptor> sortPropertiesList(@NotNull final Class<?> clazz, @NotNull final List<PropertyDescriptor> properties) {
        final Map<String, Integer> fieldNameByIndex = this.createFieldNameOrderMap(clazz);
        final int maxIndex = fieldNameByIndex.size();
        properties.sort(Comparator.comparing(property -> {
            final Integer index = fieldNameByIndex.get(property.getName());
            return Integer.valueOf((index == null) ? maxIndex : index);
        }));
        return properties;
    }
    
    @NotNull
    protected Map<String, Integer> createFieldNameOrderMap(@NotNull final Class<?> clazz) {
        final Map<String, Integer> nameByIndex = new HashMap<String, Integer>();
        int i = 0;
        for (final Class currentClass : this.collectClassAndAllParents(clazz)) {
            for (final Field field : currentClass.getDeclaredFields()) {
                nameByIndex.put(field.getName(), i);
                ++i;
            }
        }
        return nameByIndex;
    }
    
    @NotNull
    protected List<Class<?>> collectClassAndAllParents(@NotNull final Class<?> clazz) {
        final List<Class<?>> parents = new ArrayList<Class<?>>();
        for (Class<?> curClass = clazz; curClass != null && curClass != Object.class; curClass = curClass.getSuperclass()) {
            parents.add(curClass);
        }
        Collections.reverse(parents);
        return parents;
    }
}
