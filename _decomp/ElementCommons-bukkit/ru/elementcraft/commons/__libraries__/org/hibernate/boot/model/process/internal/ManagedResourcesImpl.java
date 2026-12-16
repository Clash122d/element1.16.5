// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Collections;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.HashMap;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MetadataSources;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.ManagedResources;

public class ManagedResourcesImpl implements ManagedResources
{
    private final Map<Class<? extends AttributeConverter>, ConverterDescriptor> attributeConverterDescriptorMap;
    private final Set<Class<?>> annotatedClassReferences;
    private final Set<String> annotatedClassNames;
    private final Set<String> annotatedPackageNames;
    private final List<Binding<BindableMappingDescriptor>> mappingFileBindings;
    private Map<String, Class<?>> extraQueryImports;
    
    public static ManagedResourcesImpl baseline(final MetadataSources sources, final BootstrapContext bootstrapContext) {
        final ManagedResourcesImpl impl = new ManagedResourcesImpl();
        final Collection<ConverterDescriptor> attributeConverters = bootstrapContext.getAttributeConverters();
        final ManagedResourcesImpl obj = impl;
        Objects.requireNonNull(obj);
        attributeConverters.forEach(obj::addAttributeConverterDefinition);
        impl.annotatedClassReferences.addAll(sources.getAnnotatedClasses());
        impl.annotatedClassNames.addAll(sources.getAnnotatedClassNames());
        impl.annotatedPackageNames.addAll(sources.getAnnotatedPackages());
        impl.mappingFileBindings.addAll(sources.getXmlBindings());
        impl.extraQueryImports = sources.getExtraQueryImports();
        return impl;
    }
    
    public ManagedResourcesImpl() {
        this.attributeConverterDescriptorMap = new HashMap<Class<? extends AttributeConverter>, ConverterDescriptor>();
        this.annotatedClassReferences = new LinkedHashSet<Class<?>>();
        this.annotatedClassNames = new LinkedHashSet<String>();
        this.annotatedPackageNames = new LinkedHashSet<String>();
        this.mappingFileBindings = new ArrayList<Binding<BindableMappingDescriptor>>();
    }
    
    @Override
    public Collection<ConverterDescriptor> getAttributeConverterDescriptors() {
        return Collections.unmodifiableCollection((Collection<? extends ConverterDescriptor>)this.attributeConverterDescriptorMap.values());
    }
    
    @Override
    public Collection<Class<?>> getAnnotatedClassReferences() {
        return (Collection<Class<?>>)Collections.unmodifiableSet((Set<?>)this.annotatedClassReferences);
    }
    
    @Override
    public Collection<String> getAnnotatedClassNames() {
        return (Collection<String>)Collections.unmodifiableSet((Set<?>)this.annotatedClassNames);
    }
    
    @Override
    public Collection<String> getAnnotatedPackageNames() {
        return (Collection<String>)Collections.unmodifiableSet((Set<?>)this.annotatedPackageNames);
    }
    
    @Override
    public Collection<Binding<BindableMappingDescriptor>> getXmlMappingBindings() {
        return (Collection<Binding<BindableMappingDescriptor>>)Collections.unmodifiableList((List<?>)this.mappingFileBindings);
    }
    
    @Override
    public Map<String, Class<?>> getExtraQueryImports() {
        return this.extraQueryImports;
    }
    
    @Internal
    public void addAttributeConverterDefinition(final ConverterDescriptor descriptor) {
        this.attributeConverterDescriptorMap.put(descriptor.getAttributeConverterClass(), descriptor);
    }
    
    @Internal
    public void addAnnotatedClassReference(final Class<?> annotatedClassReference) {
        this.annotatedClassReferences.add(annotatedClassReference);
    }
    
    @Internal
    public void addAnnotatedClassName(final String annotatedClassName) {
        this.annotatedClassNames.add(annotatedClassName);
    }
    
    @Internal
    public void addAnnotatedPackageName(final String annotatedPackageName) {
        this.annotatedPackageNames.add(annotatedPackageName);
    }
    
    @Internal
    public void addXmlBinding(final Binding<BindableMappingDescriptor> binding) {
        this.mappingFileBindings.add(binding);
    }
}
