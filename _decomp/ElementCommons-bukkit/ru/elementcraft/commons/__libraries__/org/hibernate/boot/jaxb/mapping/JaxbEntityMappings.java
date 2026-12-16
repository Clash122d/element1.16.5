// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRootElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "description", "persistenceUnitMetadata", "_package", "schema", "catalog", "access", "attributeAccessor", "autoImport", "defaultCascade", "defaultLazy", "javaTypeRegistrations", "jdbcTypeRegistrations", "userTypeRegistrations", "compositeUserTypeRegistrations", "collectionUserTypeRegistrations", "converterRegistrations", "embeddableInstantiatorRegistrations", "filterDefinitions", "fetchProfiles", "sequenceGenerators", "tableGenerators", "genericGenerators", "namedQueries", "namedNativeQueries", "namedProcedureQueries", "sqlResultSetMappings", "mappedSuperclasses", "entities", "embeddables", "converters", "hqlImports", "databaseObjects" })
@XmlRootElement(name = "entity-mappings", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbEntityMappings implements Serializable, BindableMappingDescriptor
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(name = "persistence-unit-metadata", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPersistenceUnitMetadata persistenceUnitMetadata;
    @XmlElement(name = "package", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String _package;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String schema;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String catalog;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter1.class)
    @XmlSchemaType(name = "token")
    protected AccessType access;
    @XmlElement(name = "attribute-accessor", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String attributeAccessor;
    @XmlElement(name = "auto-import", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean autoImport;
    @XmlElement(name = "default-cascade", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String defaultCascade;
    @XmlElement(name = "default-lazy", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean defaultLazy;
    @XmlElement(name = "java-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJavaTypeRegistration> javaTypeRegistrations;
    @XmlElement(name = "jdbc-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJdbcTypeRegistration> jdbcTypeRegistrations;
    @XmlElement(name = "user-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbUserTypeRegistration> userTypeRegistrations;
    @XmlElement(name = "composite-user-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbCompositeUserTypeRegistration> compositeUserTypeRegistrations;
    @XmlElement(name = "collection-user-type", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbCollectionUserTypeRegistration> collectionUserTypeRegistrations;
    @XmlElement(name = "conversion", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConverterRegistration> converterRegistrations;
    @XmlElement(name = "embeddable-instantiator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEmbeddableInstantiatorRegistration> embeddableInstantiatorRegistrations;
    @XmlElement(name = "filter-def", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFilterDef> filterDefinitions;
    @XmlElement(name = "fetch-profile", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFetchProfile> fetchProfiles;
    @XmlElement(name = "sequence-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSequenceGenerator> sequenceGenerators;
    @XmlElement(name = "table-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbTableGenerator> tableGenerators;
    @XmlElement(name = "identifier-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbGenericIdGenerator> genericGenerators;
    @XmlElement(name = "named-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedQuery> namedQueries;
    @XmlElement(name = "named-native-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedNativeQuery> namedNativeQueries;
    @XmlElement(name = "named-stored-procedure-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedStoredProcedureQuery> namedProcedureQueries;
    @XmlElement(name = "sql-result-set-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSqlResultSetMapping> sqlResultSetMappings;
    @XmlElement(name = "mapped-superclass", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbMappedSuperclass> mappedSuperclasses;
    @XmlElement(name = "entity", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEntity> entities;
    @XmlElement(name = "embeddable", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEmbeddable> embeddables;
    @XmlElement(name = "converter", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConverter> converters;
    @XmlElement(name = "import", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbHqlImport> hqlImports;
    @XmlElement(name = "database-object", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbDatabaseObject> databaseObjects;
    @XmlAttribute(name = "version")
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    protected String version;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public JaxbPersistenceUnitMetadata getPersistenceUnitMetadata() {
        return this.persistenceUnitMetadata;
    }
    
    public void setPersistenceUnitMetadata(final JaxbPersistenceUnitMetadata value) {
        this.persistenceUnitMetadata = value;
    }
    
    public String getPackage() {
        return this._package;
    }
    
    public void setPackage(final String value) {
        this._package = value;
    }
    
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String value) {
        this.schema = value;
    }
    
    public String getCatalog() {
        return this.catalog;
    }
    
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    public AccessType getAccess() {
        return this.access;
    }
    
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    public String getAttributeAccessor() {
        return this.attributeAccessor;
    }
    
    public void setAttributeAccessor(final String value) {
        this.attributeAccessor = value;
    }
    
    public Boolean isAutoImport() {
        return this.autoImport;
    }
    
    public void setAutoImport(final Boolean value) {
        this.autoImport = value;
    }
    
    public String getDefaultCascade() {
        return this.defaultCascade;
    }
    
    public void setDefaultCascade(final String value) {
        this.defaultCascade = value;
    }
    
    public Boolean isDefaultLazy() {
        return this.defaultLazy;
    }
    
    public void setDefaultLazy(final Boolean value) {
        this.defaultLazy = value;
    }
    
    public List<JaxbJavaTypeRegistration> getJavaTypeRegistrations() {
        if (this.javaTypeRegistrations == null) {
            this.javaTypeRegistrations = new ArrayList<JaxbJavaTypeRegistration>();
        }
        return this.javaTypeRegistrations;
    }
    
    public List<JaxbJdbcTypeRegistration> getJdbcTypeRegistrations() {
        if (this.jdbcTypeRegistrations == null) {
            this.jdbcTypeRegistrations = new ArrayList<JaxbJdbcTypeRegistration>();
        }
        return this.jdbcTypeRegistrations;
    }
    
    public List<JaxbUserTypeRegistration> getUserTypeRegistrations() {
        if (this.userTypeRegistrations == null) {
            this.userTypeRegistrations = new ArrayList<JaxbUserTypeRegistration>();
        }
        return this.userTypeRegistrations;
    }
    
    public List<JaxbCompositeUserTypeRegistration> getCompositeUserTypeRegistrations() {
        if (this.compositeUserTypeRegistrations == null) {
            this.compositeUserTypeRegistrations = new ArrayList<JaxbCompositeUserTypeRegistration>();
        }
        return this.compositeUserTypeRegistrations;
    }
    
    public List<JaxbCollectionUserTypeRegistration> getCollectionUserTypeRegistrations() {
        if (this.collectionUserTypeRegistrations == null) {
            this.collectionUserTypeRegistrations = new ArrayList<JaxbCollectionUserTypeRegistration>();
        }
        return this.collectionUserTypeRegistrations;
    }
    
    public List<JaxbConverterRegistration> getConverterRegistrations() {
        if (this.converterRegistrations == null) {
            this.converterRegistrations = new ArrayList<JaxbConverterRegistration>();
        }
        return this.converterRegistrations;
    }
    
    public List<JaxbEmbeddableInstantiatorRegistration> getEmbeddableInstantiatorRegistrations() {
        if (this.embeddableInstantiatorRegistrations == null) {
            this.embeddableInstantiatorRegistrations = new ArrayList<JaxbEmbeddableInstantiatorRegistration>();
        }
        return this.embeddableInstantiatorRegistrations;
    }
    
    public List<JaxbFilterDef> getFilterDefinitions() {
        if (this.filterDefinitions == null) {
            this.filterDefinitions = new ArrayList<JaxbFilterDef>();
        }
        return this.filterDefinitions;
    }
    
    public List<JaxbFetchProfile> getFetchProfiles() {
        if (this.fetchProfiles == null) {
            this.fetchProfiles = new ArrayList<JaxbFetchProfile>();
        }
        return this.fetchProfiles;
    }
    
    public List<JaxbSequenceGenerator> getSequenceGenerators() {
        if (this.sequenceGenerators == null) {
            this.sequenceGenerators = new ArrayList<JaxbSequenceGenerator>();
        }
        return this.sequenceGenerators;
    }
    
    public List<JaxbTableGenerator> getTableGenerators() {
        if (this.tableGenerators == null) {
            this.tableGenerators = new ArrayList<JaxbTableGenerator>();
        }
        return this.tableGenerators;
    }
    
    public List<JaxbGenericIdGenerator> getGenericGenerators() {
        if (this.genericGenerators == null) {
            this.genericGenerators = new ArrayList<JaxbGenericIdGenerator>();
        }
        return this.genericGenerators;
    }
    
    public List<JaxbNamedQuery> getNamedQueries() {
        if (this.namedQueries == null) {
            this.namedQueries = new ArrayList<JaxbNamedQuery>();
        }
        return this.namedQueries;
    }
    
    public List<JaxbNamedNativeQuery> getNamedNativeQueries() {
        if (this.namedNativeQueries == null) {
            this.namedNativeQueries = new ArrayList<JaxbNamedNativeQuery>();
        }
        return this.namedNativeQueries;
    }
    
    public List<JaxbNamedStoredProcedureQuery> getNamedProcedureQueries() {
        if (this.namedProcedureQueries == null) {
            this.namedProcedureQueries = new ArrayList<JaxbNamedStoredProcedureQuery>();
        }
        return this.namedProcedureQueries;
    }
    
    public List<JaxbSqlResultSetMapping> getSqlResultSetMappings() {
        if (this.sqlResultSetMappings == null) {
            this.sqlResultSetMappings = new ArrayList<JaxbSqlResultSetMapping>();
        }
        return this.sqlResultSetMappings;
    }
    
    public List<JaxbMappedSuperclass> getMappedSuperclasses() {
        if (this.mappedSuperclasses == null) {
            this.mappedSuperclasses = new ArrayList<JaxbMappedSuperclass>();
        }
        return this.mappedSuperclasses;
    }
    
    public List<JaxbEntity> getEntities() {
        if (this.entities == null) {
            this.entities = new ArrayList<JaxbEntity>();
        }
        return this.entities;
    }
    
    public List<JaxbEmbeddable> getEmbeddables() {
        if (this.embeddables == null) {
            this.embeddables = new ArrayList<JaxbEmbeddable>();
        }
        return this.embeddables;
    }
    
    public List<JaxbConverter> getConverters() {
        if (this.converters == null) {
            this.converters = new ArrayList<JaxbConverter>();
        }
        return this.converters;
    }
    
    public List<JaxbHqlImport> getHqlImports() {
        if (this.hqlImports == null) {
            this.hqlImports = new ArrayList<JaxbHqlImport>();
        }
        return this.hqlImports;
    }
    
    public List<JaxbDatabaseObject> getDatabaseObjects() {
        if (this.databaseObjects == null) {
            this.databaseObjects = new ArrayList<JaxbDatabaseObject>();
        }
        return this.databaseObjects;
    }
    
    public String getVersion() {
        if (this.version == null) {
            return "3.1";
        }
        return this.version;
    }
    
    public void setVersion(final String value) {
        this.version = value;
    }
}
