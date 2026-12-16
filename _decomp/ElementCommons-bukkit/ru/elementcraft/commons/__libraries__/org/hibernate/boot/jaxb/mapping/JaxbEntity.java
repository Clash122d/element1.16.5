// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PolymorphismType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "entity", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "table", "tableExpression", "secondaryTable", "synchronize", "primaryKeyJoinColumn", "primaryKeyForeignKey", "rowid", "where", "loader", "sqlInsert", "sqlUpdate", "sqlDelete", "dynamicInsert", "dynamicUpdate", "selectBeforeUpdate", "caching", "batchSize", "lazy", "mutable", "optimisticLock", "idClass", "inheritance", "proxy", "polymorphism", "discriminatorValue", "discriminatorColumn", "discriminatorFormula", "sequenceGenerator", "tableGenerator", "identifierGenerator", "namedQuery", "namedNativeQuery", "namedStoredProcedureQuery", "sqlResultSetMapping", "excludeDefaultListeners", "excludeSuperclassListeners", "entityListeners", "prePersist", "postPersist", "preRemove", "postRemove", "preUpdate", "postUpdate", "postLoad", "attributeOverride", "associationOverride", "convert", "namedEntityGraph", "_extends", "filter", "fetchProfile", "tenantId", "attributes" })
public class JaxbEntity implements Serializable, EntityOrMappedSuperclass
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbTable table;
    @XmlElement(name = "table-expression", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String tableExpression;
    @XmlElement(name = "secondary-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSecondaryTable> secondaryTable;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSynchronizedTable> synchronize;
    @XmlElement(name = "primary-key-join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbPrimaryKeyJoinColumn> primaryKeyJoinColumn;
    @XmlElement(name = "primary-key-foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey primaryKeyForeignKey;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String rowid;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String where;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCustomLoader loader;
    @XmlElement(name = "sql-insert", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCustomSql sqlInsert;
    @XmlElement(name = "sql-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCustomSql sqlUpdate;
    @XmlElement(name = "sql-delete", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCustomSql sqlDelete;
    @XmlElement(name = "dynamic-insert", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean dynamicInsert;
    @XmlElement(name = "dynamic-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean dynamicUpdate;
    @XmlElement(name = "select-before-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean selectBeforeUpdate;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCaching caching;
    @XmlElement(name = "batch-size", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Integer batchSize;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean lazy;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean mutable;
    @XmlElement(name = "optimistic-lock", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class, defaultValue = "version")
    @XmlJavaTypeAdapter(Adapter4.class)
    @XmlSchemaType(name = "token")
    protected OptimisticLockStyle optimisticLock;
    @XmlElement(name = "id-class", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbIdClass idClass;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbInheritance inheritance;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String proxy;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class, defaultValue = "implicit")
    @XmlJavaTypeAdapter(Adapter3.class)
    @XmlSchemaType(name = "token")
    protected PolymorphismType polymorphism;
    @XmlElement(name = "discriminator-value", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String discriminatorValue;
    @XmlElement(name = "discriminator-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbDiscriminatorColumn discriminatorColumn;
    @XmlElement(name = "discriminator-formula", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String discriminatorFormula;
    @XmlElement(name = "sequence-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbSequenceGenerator sequenceGenerator;
    @XmlElement(name = "table-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbTableGenerator tableGenerator;
    @XmlElement(name = "identifier-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbGenericIdGenerator> identifierGenerator;
    @XmlElement(name = "named-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedQuery> namedQuery;
    @XmlElement(name = "named-native-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedNativeQuery> namedNativeQuery;
    @XmlElement(name = "named-stored-procedure-query", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedStoredProcedureQuery> namedStoredProcedureQuery;
    @XmlElement(name = "sql-result-set-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSqlResultSetMapping> sqlResultSetMapping;
    @XmlElement(name = "exclude-default-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType excludeDefaultListeners;
    @XmlElement(name = "exclude-superclass-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType excludeSuperclassListeners;
    @XmlElement(name = "entity-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEntityListeners entityListeners;
    @XmlElement(name = "pre-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPrePersist prePersist;
    @XmlElement(name = "post-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostPersist postPersist;
    @XmlElement(name = "pre-remove", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPreRemove preRemove;
    @XmlElement(name = "post-remove", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostRemove postRemove;
    @XmlElement(name = "pre-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPreUpdate preUpdate;
    @XmlElement(name = "post-update", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostUpdate postUpdate;
    @XmlElement(name = "post-load", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbPostLoad postLoad;
    @XmlElement(name = "attribute-override", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbAttributeOverride> attributeOverride;
    @XmlElement(name = "association-override", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbAssociationOverride> associationOverride;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConvert> convert;
    @XmlElement(name = "named-entity-graph", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbNamedEntityGraph> namedEntityGraph;
    @XmlElement(name = "extends", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String _extends;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbHbmFilter> filter;
    @XmlElement(name = "fetch-profile", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbFetchProfile> fetchProfile;
    @XmlElement(name = "tenant-id", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbTenantId tenantId;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbAttributes attributes;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    @XmlAttribute(name = "cacheable")
    protected Boolean cacheable;
    @XmlAttribute(name = "metadata-complete")
    protected Boolean metadataComplete;
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public JaxbTable getTable() {
        return this.table;
    }
    
    public void setTable(final JaxbTable value) {
        this.table = value;
    }
    
    public String getTableExpression() {
        return this.tableExpression;
    }
    
    public void setTableExpression(final String value) {
        this.tableExpression = value;
    }
    
    public List<JaxbSecondaryTable> getSecondaryTable() {
        if (this.secondaryTable == null) {
            this.secondaryTable = new ArrayList<JaxbSecondaryTable>();
        }
        return this.secondaryTable;
    }
    
    public List<JaxbSynchronizedTable> getSynchronize() {
        if (this.synchronize == null) {
            this.synchronize = new ArrayList<JaxbSynchronizedTable>();
        }
        return this.synchronize;
    }
    
    public List<JaxbPrimaryKeyJoinColumn> getPrimaryKeyJoinColumn() {
        if (this.primaryKeyJoinColumn == null) {
            this.primaryKeyJoinColumn = new ArrayList<JaxbPrimaryKeyJoinColumn>();
        }
        return this.primaryKeyJoinColumn;
    }
    
    public JaxbForeignKey getPrimaryKeyForeignKey() {
        return this.primaryKeyForeignKey;
    }
    
    public void setPrimaryKeyForeignKey(final JaxbForeignKey value) {
        this.primaryKeyForeignKey = value;
    }
    
    public String getRowid() {
        return this.rowid;
    }
    
    public void setRowid(final String value) {
        this.rowid = value;
    }
    
    public String getWhere() {
        return this.where;
    }
    
    public void setWhere(final String value) {
        this.where = value;
    }
    
    public JaxbCustomLoader getLoader() {
        return this.loader;
    }
    
    public void setLoader(final JaxbCustomLoader value) {
        this.loader = value;
    }
    
    public JaxbCustomSql getSqlInsert() {
        return this.sqlInsert;
    }
    
    public void setSqlInsert(final JaxbCustomSql value) {
        this.sqlInsert = value;
    }
    
    public JaxbCustomSql getSqlUpdate() {
        return this.sqlUpdate;
    }
    
    public void setSqlUpdate(final JaxbCustomSql value) {
        this.sqlUpdate = value;
    }
    
    public JaxbCustomSql getSqlDelete() {
        return this.sqlDelete;
    }
    
    public void setSqlDelete(final JaxbCustomSql value) {
        this.sqlDelete = value;
    }
    
    public Boolean isDynamicInsert() {
        return this.dynamicInsert;
    }
    
    public void setDynamicInsert(final Boolean value) {
        this.dynamicInsert = value;
    }
    
    public Boolean isDynamicUpdate() {
        return this.dynamicUpdate;
    }
    
    public void setDynamicUpdate(final Boolean value) {
        this.dynamicUpdate = value;
    }
    
    public Boolean isSelectBeforeUpdate() {
        return this.selectBeforeUpdate;
    }
    
    public void setSelectBeforeUpdate(final Boolean value) {
        this.selectBeforeUpdate = value;
    }
    
    public JaxbCaching getCaching() {
        return this.caching;
    }
    
    public void setCaching(final JaxbCaching value) {
        this.caching = value;
    }
    
    public Integer getBatchSize() {
        return this.batchSize;
    }
    
    public void setBatchSize(final Integer value) {
        this.batchSize = value;
    }
    
    public Boolean isLazy() {
        return this.lazy;
    }
    
    public void setLazy(final Boolean value) {
        this.lazy = value;
    }
    
    public Boolean isMutable() {
        return this.mutable;
    }
    
    public void setMutable(final Boolean value) {
        this.mutable = value;
    }
    
    public OptimisticLockStyle getOptimisticLock() {
        return this.optimisticLock;
    }
    
    public void setOptimisticLock(final OptimisticLockStyle value) {
        this.optimisticLock = value;
    }
    
    @Override
    public JaxbIdClass getIdClass() {
        return this.idClass;
    }
    
    @Override
    public void setIdClass(final JaxbIdClass value) {
        this.idClass = value;
    }
    
    public JaxbInheritance getInheritance() {
        return this.inheritance;
    }
    
    public void setInheritance(final JaxbInheritance value) {
        this.inheritance = value;
    }
    
    public String getProxy() {
        return this.proxy;
    }
    
    public void setProxy(final String value) {
        this.proxy = value;
    }
    
    public PolymorphismType getPolymorphism() {
        return this.polymorphism;
    }
    
    public void setPolymorphism(final PolymorphismType value) {
        this.polymorphism = value;
    }
    
    public String getDiscriminatorValue() {
        return this.discriminatorValue;
    }
    
    public void setDiscriminatorValue(final String value) {
        this.discriminatorValue = value;
    }
    
    public JaxbDiscriminatorColumn getDiscriminatorColumn() {
        return this.discriminatorColumn;
    }
    
    public void setDiscriminatorColumn(final JaxbDiscriminatorColumn value) {
        this.discriminatorColumn = value;
    }
    
    public String getDiscriminatorFormula() {
        return this.discriminatorFormula;
    }
    
    public void setDiscriminatorFormula(final String value) {
        this.discriminatorFormula = value;
    }
    
    public JaxbSequenceGenerator getSequenceGenerator() {
        return this.sequenceGenerator;
    }
    
    public void setSequenceGenerator(final JaxbSequenceGenerator value) {
        this.sequenceGenerator = value;
    }
    
    public JaxbTableGenerator getTableGenerator() {
        return this.tableGenerator;
    }
    
    public void setTableGenerator(final JaxbTableGenerator value) {
        this.tableGenerator = value;
    }
    
    public List<JaxbGenericIdGenerator> getIdentifierGenerator() {
        if (this.identifierGenerator == null) {
            this.identifierGenerator = new ArrayList<JaxbGenericIdGenerator>();
        }
        return this.identifierGenerator;
    }
    
    public List<JaxbNamedQuery> getNamedQuery() {
        if (this.namedQuery == null) {
            this.namedQuery = new ArrayList<JaxbNamedQuery>();
        }
        return this.namedQuery;
    }
    
    public List<JaxbNamedNativeQuery> getNamedNativeQuery() {
        if (this.namedNativeQuery == null) {
            this.namedNativeQuery = new ArrayList<JaxbNamedNativeQuery>();
        }
        return this.namedNativeQuery;
    }
    
    public List<JaxbNamedStoredProcedureQuery> getNamedStoredProcedureQuery() {
        if (this.namedStoredProcedureQuery == null) {
            this.namedStoredProcedureQuery = new ArrayList<JaxbNamedStoredProcedureQuery>();
        }
        return this.namedStoredProcedureQuery;
    }
    
    public List<JaxbSqlResultSetMapping> getSqlResultSetMapping() {
        if (this.sqlResultSetMapping == null) {
            this.sqlResultSetMapping = new ArrayList<JaxbSqlResultSetMapping>();
        }
        return this.sqlResultSetMapping;
    }
    
    @Override
    public JaxbEmptyType getExcludeDefaultListeners() {
        return this.excludeDefaultListeners;
    }
    
    @Override
    public void setExcludeDefaultListeners(final JaxbEmptyType value) {
        this.excludeDefaultListeners = value;
    }
    
    @Override
    public JaxbEmptyType getExcludeSuperclassListeners() {
        return this.excludeSuperclassListeners;
    }
    
    @Override
    public void setExcludeSuperclassListeners(final JaxbEmptyType value) {
        this.excludeSuperclassListeners = value;
    }
    
    @Override
    public JaxbEntityListeners getEntityListeners() {
        return this.entityListeners;
    }
    
    @Override
    public void setEntityListeners(final JaxbEntityListeners value) {
        this.entityListeners = value;
    }
    
    @Override
    public JaxbPrePersist getPrePersist() {
        return this.prePersist;
    }
    
    @Override
    public void setPrePersist(final JaxbPrePersist value) {
        this.prePersist = value;
    }
    
    @Override
    public JaxbPostPersist getPostPersist() {
        return this.postPersist;
    }
    
    @Override
    public void setPostPersist(final JaxbPostPersist value) {
        this.postPersist = value;
    }
    
    @Override
    public JaxbPreRemove getPreRemove() {
        return this.preRemove;
    }
    
    @Override
    public void setPreRemove(final JaxbPreRemove value) {
        this.preRemove = value;
    }
    
    @Override
    public JaxbPostRemove getPostRemove() {
        return this.postRemove;
    }
    
    @Override
    public void setPostRemove(final JaxbPostRemove value) {
        this.postRemove = value;
    }
    
    @Override
    public JaxbPreUpdate getPreUpdate() {
        return this.preUpdate;
    }
    
    @Override
    public void setPreUpdate(final JaxbPreUpdate value) {
        this.preUpdate = value;
    }
    
    @Override
    public JaxbPostUpdate getPostUpdate() {
        return this.postUpdate;
    }
    
    @Override
    public void setPostUpdate(final JaxbPostUpdate value) {
        this.postUpdate = value;
    }
    
    @Override
    public JaxbPostLoad getPostLoad() {
        return this.postLoad;
    }
    
    @Override
    public void setPostLoad(final JaxbPostLoad value) {
        this.postLoad = value;
    }
    
    public List<JaxbAttributeOverride> getAttributeOverride() {
        if (this.attributeOverride == null) {
            this.attributeOverride = new ArrayList<JaxbAttributeOverride>();
        }
        return this.attributeOverride;
    }
    
    public List<JaxbAssociationOverride> getAssociationOverride() {
        if (this.associationOverride == null) {
            this.associationOverride = new ArrayList<JaxbAssociationOverride>();
        }
        return this.associationOverride;
    }
    
    public List<JaxbConvert> getConvert() {
        if (this.convert == null) {
            this.convert = new ArrayList<JaxbConvert>();
        }
        return this.convert;
    }
    
    public List<JaxbNamedEntityGraph> getNamedEntityGraph() {
        if (this.namedEntityGraph == null) {
            this.namedEntityGraph = new ArrayList<JaxbNamedEntityGraph>();
        }
        return this.namedEntityGraph;
    }
    
    public String getExtends() {
        return this._extends;
    }
    
    public void setExtends(final String value) {
        this._extends = value;
    }
    
    public List<JaxbHbmFilter> getFilter() {
        if (this.filter == null) {
            this.filter = new ArrayList<JaxbHbmFilter>();
        }
        return this.filter;
    }
    
    public List<JaxbFetchProfile> getFetchProfile() {
        if (this.fetchProfile == null) {
            this.fetchProfile = new ArrayList<JaxbFetchProfile>();
        }
        return this.fetchProfile;
    }
    
    public JaxbTenantId getTenantId() {
        return this.tenantId;
    }
    
    public void setTenantId(final JaxbTenantId value) {
        this.tenantId = value;
    }
    
    @Override
    public JaxbAttributes getAttributes() {
        return this.attributes;
    }
    
    @Override
    public void setAttributes(final JaxbAttributes value) {
        this.attributes = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @Override
    public String getClazz() {
        return this.clazz;
    }
    
    @Override
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    @Override
    public AccessType getAccess() {
        return this.access;
    }
    
    @Override
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    public String getAttributeAccessor() {
        return this.attributeAccessor;
    }
    
    public void setAttributeAccessor(final String value) {
        this.attributeAccessor = value;
    }
    
    public Boolean isCacheable() {
        return this.cacheable;
    }
    
    public void setCacheable(final Boolean value) {
        this.cacheable = value;
    }
    
    @Override
    public Boolean isMetadataComplete() {
        return this.metadataComplete;
    }
    
    @Override
    public void setMetadataComplete(final Boolean value) {
        this.metadataComplete = value;
    }
}
