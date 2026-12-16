// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.JavaMetadataProvider;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQuery;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTableGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSequenceGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityListeners;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.AnnotationReader;
import java.lang.reflect.AnnotatedElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.MetadataProvider;

public class JPAXMLOverriddenMetadataProvider implements MetadataProvider
{
    private static final MetadataProvider STATELESS_BASE_DELEGATE;
    private final ClassLoaderAccess classLoaderAccess;
    private final XMLContext xmlContext;
    private final boolean xmlMappingEnabled;
    private Map<Object, Object> defaults;
    private Map<AnnotatedElement, AnnotationReader> cache;
    
    public JPAXMLOverriddenMetadataProvider(final BootstrapContext bootstrapContext) {
        this(bootstrapContext.getClassLoaderAccess(), bootstrapContext);
    }
    
    public JPAXMLOverriddenMetadataProvider(final ClassLoaderAccess classLoaderAccess, final BootstrapContext bootstrapContext) {
        this.classLoaderAccess = classLoaderAccess;
        this.xmlContext = new XMLContext(classLoaderAccess, bootstrapContext.getClassmateContext());
        this.xmlMappingEnabled = bootstrapContext.getMetadataBuildingOptions().isXmlMappingEnabled();
    }
    
    @Override
    public AnnotationReader getAnnotationReader(final AnnotatedElement annotatedElement) {
        if (this.cache == null) {
            this.cache = new HashMap<AnnotatedElement, AnnotationReader>(50);
        }
        AnnotationReader reader = this.cache.get(annotatedElement);
        if (reader == null) {
            if (this.xmlContext.hasContext()) {
                reader = new JPAXMLOverriddenAnnotationReader(annotatedElement, this.xmlContext, this.classLoaderAccess);
            }
            else {
                reader = JPAXMLOverriddenMetadataProvider.STATELESS_BASE_DELEGATE.getAnnotationReader(annotatedElement);
            }
            this.cache.put(annotatedElement, reader);
        }
        return reader;
    }
    
    @Override
    public void reset() {
        this.cache = null;
    }
    
    @Override
    public Map<Object, Object> getDefaults() {
        if (!this.xmlMappingEnabled) {
            return Collections.emptyMap();
        }
        if (this.defaults == null) {
            this.defaults = new HashMap<Object, Object>();
            final XMLContext.Default xmlDefaults = this.xmlContext.getDefaultWithGlobalCatalogAndSchema();
            this.defaults.put("schema", xmlDefaults.getSchema());
            this.defaults.put("catalog", xmlDefaults.getCatalog());
            this.defaults.put("delimited-identifier", xmlDefaults.getDelimitedIdentifier());
            this.defaults.put("cascade-persist", xmlDefaults.getCascadePersist());
            final List<Class> entityListeners = new ArrayList<Class>();
            for (final String className : this.xmlContext.getDefaultEntityListeners()) {
                try {
                    entityListeners.add(this.classLoaderAccess.classForName(className));
                }
                catch (final ClassLoadingException e) {
                    throw new IllegalStateException("Default entity listener class not found: " + className);
                }
            }
            this.defaults.put(EntityListeners.class, entityListeners);
            for (final JaxbEntityMappings entityMappings : this.xmlContext.getAllDocuments()) {
                final List<JaxbSequenceGenerator> jaxbSequenceGenerators = entityMappings.getSequenceGenerators();
                List<SequenceGenerator> sequenceGenerators = this.defaults.get(SequenceGenerator.class);
                if (sequenceGenerators == null) {
                    sequenceGenerators = new ArrayList<SequenceGenerator>();
                    this.defaults.put(SequenceGenerator.class, sequenceGenerators);
                }
                for (final JaxbSequenceGenerator element : jaxbSequenceGenerators) {
                    sequenceGenerators.add(JPAXMLOverriddenAnnotationReader.buildSequenceGeneratorAnnotation(element));
                }
                final List<JaxbTableGenerator> jaxbTableGenerators = entityMappings.getTableGenerators();
                List<TableGenerator> tableGenerators = this.defaults.get(TableGenerator.class);
                if (tableGenerators == null) {
                    tableGenerators = new ArrayList<TableGenerator>();
                    this.defaults.put(TableGenerator.class, tableGenerators);
                }
                for (final JaxbTableGenerator element2 : jaxbTableGenerators) {
                    tableGenerators.add(JPAXMLOverriddenAnnotationReader.buildTableGeneratorAnnotation(element2, xmlDefaults));
                }
                List<NamedQuery> namedQueries = this.defaults.get(NamedQuery.class);
                if (namedQueries == null) {
                    namedQueries = new ArrayList<NamedQuery>();
                    this.defaults.put(NamedQuery.class, namedQueries);
                }
                final List<NamedQuery> currentNamedQueries = JPAXMLOverriddenAnnotationReader.buildNamedQueries(entityMappings.getNamedQueries(), xmlDefaults, this.classLoaderAccess);
                namedQueries.addAll(currentNamedQueries);
                List<NamedNativeQuery> namedNativeQueries = this.defaults.get(NamedNativeQuery.class);
                if (namedNativeQueries == null) {
                    namedNativeQueries = new ArrayList<NamedNativeQuery>();
                    this.defaults.put(NamedNativeQuery.class, namedNativeQueries);
                }
                final List<NamedNativeQuery> currentNamedNativeQueries = JPAXMLOverriddenAnnotationReader.buildNamedNativeQueries(entityMappings.getNamedNativeQueries(), xmlDefaults, this.classLoaderAccess);
                namedNativeQueries.addAll(currentNamedNativeQueries);
                List<SqlResultSetMapping> sqlResultSetMappings = this.defaults.get(SqlResultSetMapping.class);
                if (sqlResultSetMappings == null) {
                    sqlResultSetMappings = new ArrayList<SqlResultSetMapping>();
                    this.defaults.put(SqlResultSetMapping.class, sqlResultSetMappings);
                }
                final List<SqlResultSetMapping> currentSqlResultSetMappings = JPAXMLOverriddenAnnotationReader.buildSqlResultSetMappings(entityMappings.getSqlResultSetMappings(), xmlDefaults, this.classLoaderAccess);
                sqlResultSetMappings.addAll(currentSqlResultSetMappings);
                List<NamedStoredProcedureQuery> namedStoredProcedureQueries = this.defaults.get(NamedStoredProcedureQuery.class);
                if (namedStoredProcedureQueries == null) {
                    namedStoredProcedureQueries = new ArrayList<NamedStoredProcedureQuery>();
                    this.defaults.put(NamedStoredProcedureQuery.class, namedStoredProcedureQueries);
                }
                final List<NamedStoredProcedureQuery> currentNamedStoredProcedureQueries = JPAXMLOverriddenAnnotationReader.buildNamedStoreProcedureQueries(entityMappings.getNamedProcedureQueries(), xmlDefaults, this.classLoaderAccess);
                namedStoredProcedureQueries.addAll(currentNamedStoredProcedureQueries);
            }
        }
        return this.defaults;
    }
    
    public XMLContext getXMLContext() {
        return this.xmlContext;
    }
    
    static {
        STATELESS_BASE_DELEGATE = new JavaMetadataProvider();
    }
}
