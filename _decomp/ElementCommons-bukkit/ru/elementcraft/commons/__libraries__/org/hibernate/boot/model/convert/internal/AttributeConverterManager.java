// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal;

import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.AutoApplicableConverterDescriptor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.util.Collections;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.RegisteredConversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterAutoApplyHandler;

public class AttributeConverterManager implements ConverterAutoApplyHandler
{
    private static final Logger log;
    private Map<Class<?>, ConverterDescriptor> attributeConverterDescriptorsByClass;
    private Map<Class<?>, RegisteredConversion> registeredConversionsByDomainType;
    private static final StringHelper.Renderer<ConverterDescriptor> RENDERER;
    
    public RegisteredConversion findRegisteredConversion(final Class<?> domainType) {
        if (this.registeredConversionsByDomainType == null) {
            return null;
        }
        return this.registeredConversionsByDomainType.get(domainType);
    }
    
    public void addConverter(final ConverterDescriptor descriptor) {
        if (AttributeConverterManager.log.isTraceEnabled()) {
            AttributeConverterManager.log.tracef("Starting AttributeConverterManager#addConverter : `%s`", descriptor.getAttributeConverterClass().getName());
        }
        if (this.registeredConversionsByDomainType != null) {
            final Class<?> domainType = descriptor.getDomainValueResolvedType().getErasedType();
            final RegisteredConversion registeredConversion = this.registeredConversionsByDomainType.get(domainType);
            if (registeredConversion != null) {
                if (AttributeConverterManager.log.isDebugEnabled()) {
                    AttributeConverterManager.log.debugf("Skipping registration of discovered AttributeConverter `%s` for auto-apply", descriptor.getAttributeConverterClass().getName());
                }
                return;
            }
        }
        if (this.attributeConverterDescriptorsByClass == null) {
            this.attributeConverterDescriptorsByClass = new ConcurrentHashMap<Class<?>, ConverterDescriptor>();
        }
        final Object old = this.attributeConverterDescriptorsByClass.put(descriptor.getAttributeConverterClass(), descriptor);
        if (old != null) {
            throw new HibernateException(String.format(Locale.ENGLISH, "AttributeConverter class [%s] registered multiple times", descriptor.getAttributeConverterClass()));
        }
    }
    
    public void addRegistration(final RegisteredConversion conversion, final BootstrapContext context) {
        if (this.registeredConversionsByDomainType == null) {
            this.registeredConversionsByDomainType = new ConcurrentHashMap<Class<?>, RegisteredConversion>();
        }
        Class<?> domainType;
        if (conversion.getExplicitDomainType().equals(Void.TYPE)) {
            final List<ResolvedType> converterParamTypes = ConverterHelper.resolveConverterClassParamTypes(conversion.getConverterType(), context.getClassmateContext());
            domainType = converterParamTypes.get(0).getErasedType();
        }
        else {
            domainType = conversion.getExplicitDomainType();
        }
        final RegisteredConversion existingRegistration = this.registeredConversionsByDomainType.get(domainType);
        if (existingRegistration != null) {
            if (!conversion.equals(existingRegistration)) {
                throw new AnnotationException("Conflicting '@ConverterRegistration' descriptors for attribute converter '" + conversion.getConverterType().getName());
            }
            if (AttributeConverterManager.log.isDebugEnabled()) {
                AttributeConverterManager.log.debugf("Skipping duplicate '@ConverterRegistration' for '%s'", conversion.getConverterType().getName());
            }
        }
        if (this.attributeConverterDescriptorsByClass != null) {
            final ConverterDescriptor removed = this.attributeConverterDescriptorsByClass.remove(conversion.getConverterType());
            if (removed != null && AttributeConverterManager.log.isDebugEnabled()) {
                AttributeConverterManager.log.debugf("Removed potentially auto-applicable converter `%s` due to @ConverterRegistration", removed.getAttributeConverterClass().getName());
            }
        }
        this.registeredConversionsByDomainType.put(domainType, conversion);
    }
    
    private Collection<ConverterDescriptor> converterDescriptors() {
        if (this.attributeConverterDescriptorsByClass == null) {
            return (Collection<ConverterDescriptor>)Collections.emptyList();
        }
        return this.attributeConverterDescriptorsByClass.values();
    }
    
    @Override
    public ConverterDescriptor findAutoApplyConverterForAttribute(final XProperty property, final MetadataBuildingContext context) {
        return this.locateMatchingConverter(property, ConversionSite.ATTRIBUTE, autoApplyDescriptor -> autoApplyDescriptor.getAutoAppliedConverterDescriptorForAttribute(property, context), context);
    }
    
    private ConverterDescriptor locateMatchingConverter(final XProperty xProperty, final ConversionSite conversionSite, final Function<AutoApplicableConverterDescriptor, ConverterDescriptor> matcher, final MetadataBuildingContext context) {
        if (this.registeredConversionsByDomainType != null) {
            final ResolvedType resolveAttributeType = ConverterHelper.resolveAttributeType(xProperty, context);
            final RegisteredConversion registrationForDomainType = this.registeredConversionsByDomainType.get(resolveAttributeType.getErasedType());
            if (registrationForDomainType != null) {
                return registrationForDomainType.isAutoApply() ? registrationForDomainType.getConverterDescriptor() : null;
            }
        }
        final List<ConverterDescriptor> matches = new ArrayList<ConverterDescriptor>();
        ConverterDescriptor match = null;
        for (final ConverterDescriptor descriptor : this.converterDescriptors()) {
            if (AttributeConverterManager.log.isDebugEnabled()) {
                AttributeConverterManager.log.debugf("Checking auto-apply AttributeConverter [%s] (domain-type=%s) for match against %s : %s.%s (type=%s)", descriptor.getAttributeConverterClass().getName(), descriptor.getDomainValueResolvedType().getSignature(), conversionSite.getSiteDescriptor(), xProperty.getDeclaringClass().getName(), xProperty.getName(), xProperty.getType().getName());
            }
            match = matcher.apply(descriptor.getAutoApplyDescriptor());
            if (match != null) {
                matches.add(descriptor);
            }
        }
        if (matches.isEmpty()) {
            return null;
        }
        if (matches.size() == 1) {
            return matches.get(0);
        }
        final List<ConverterDescriptor> filtered = matches.stream().filter(match -> !match.overrideable()).collect((Collector<? super Object, ?, List<ConverterDescriptor>>)Collectors.toList());
        if (filtered.size() == 1) {
            return filtered.get(0);
        }
        throw new HibernateException(String.format(Locale.ROOT, "Multiple auto-apply converters matched %s [%s.%s] : %s", conversionSite.getSiteDescriptor(), xProperty.getDeclaringClass().getName(), xProperty.getName(), StringHelper.join(matches, AttributeConverterManager.RENDERER)));
    }
    
    @Override
    public ConverterDescriptor findAutoApplyConverterForCollectionElement(final XProperty property, final MetadataBuildingContext context) {
        return this.locateMatchingConverter(property, ConversionSite.COLLECTION_ELEMENT, autoApplyDescriptor -> autoApplyDescriptor.getAutoAppliedConverterDescriptorForCollectionElement(property, context), context);
    }
    
    @Override
    public ConverterDescriptor findAutoApplyConverterForMapKey(final XProperty property, final MetadataBuildingContext context) {
        return this.locateMatchingConverter(property, ConversionSite.MAP_KEY, autoApplyDescriptor -> autoApplyDescriptor.getAutoAppliedConverterDescriptorForMapKey(property, context), context);
    }
    
    static {
        log = Logger.getLogger(AttributeConverterManager.class);
        RENDERER = (value -> value.getAttributeConverterClass().getName());
    }
    
    enum ConversionSite
    {
        ATTRIBUTE("basic attribute"), 
        COLLECTION_ELEMENT("collection attribute's element"), 
        MAP_KEY("map attribute's key");
        
        private final String siteDescriptor;
        
        private ConversionSite(final String siteDescriptor) {
            this.siteDescriptor = siteDescriptor;
        }
        
        public String getSiteDescriptor() {
            return this.siteDescriptor;
        }
    }
}
