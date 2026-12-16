// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MapType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "subselect", "cache", "synchronize", "comment", "key", "mapKey", "compositeMapKey", "mapKeyManyToMany", "index", "compositeIndex", "indexManyToMany", "indexManyToAny", "element", "oneToMany", "manyToMany", "compositeElement", "manyToAny", "loader", "sqlInsert", "sqlUpdate", "sqlDelete", "sqlDeleteAll", "filter" })
public class JaxbHbmMapType extends JaxbHbmToolingHintContainer implements Serializable, PluralAttributeInfo, ToolingHintContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String subselect;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCacheType cache;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmSynchronizeType> synchronize;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm", required = true)
    protected JaxbHbmKeyType key;
    @XmlElement(name = "map-key", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmMapKeyBasicType mapKey;
    @XmlElement(name = "composite-map-key", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmMapKeyCompositeType compositeMapKey;
    @XmlElement(name = "map-key-many-to-many", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmMapKeyManyToManyType mapKeyManyToMany;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmIndexType index;
    @XmlElement(name = "composite-index", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCompositeIndexType compositeIndex;
    @XmlElement(name = "index-many-to-many", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmIndexManyToManyType indexManyToMany;
    @XmlElement(name = "index-many-to-any", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmIndexManyToAnyType indexManyToAny;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmBasicCollectionElementType element;
    @XmlElement(name = "one-to-many", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmOneToManyCollectionElementType oneToMany;
    @XmlElement(name = "many-to-many", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmManyToManyCollectionElementType manyToMany;
    @XmlElement(name = "composite-element", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCompositeCollectionElementType compositeElement;
    @XmlElement(name = "many-to-any", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmManyToAnyCollectionElementType manyToAny;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmLoaderType loader;
    @XmlElement(name = "sql-insert", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlInsert;
    @XmlElement(name = "sql-update", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlUpdate;
    @XmlElement(name = "sql-delete", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlDelete;
    @XmlElement(name = "sql-delete-all", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlDeleteAll;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmFilterType> filter;
    @XmlAttribute(name = "embed-xml")
    protected Boolean embedXml;
    @XmlAttribute(name = "fetch")
    protected JaxbHbmFetchStyleWithSubselectEnum fetch;
    @XmlAttribute(name = "lazy")
    protected JaxbHbmLazyWithExtraEnum lazy;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "order-by")
    protected String orderBy;
    @XmlAttribute(name = "outer-join")
    protected JaxbHbmOuterJoinEnum outerJoin;
    @XmlAttribute(name = "sort")
    protected String sort;
    @XmlAttribute(name = "schema")
    protected String schema;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "table")
    protected String table;
    @XmlAttribute(name = "subselect")
    protected String subselectAttribute;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "check")
    protected String check;
    @XmlAttribute(name = "where")
    protected String where;
    @XmlAttribute(name = "cascade")
    protected String cascade;
    @XmlAttribute(name = "batch-size")
    protected Integer batchSize;
    @XmlAttribute(name = "inverse")
    protected Boolean inverse;
    @XmlAttribute(name = "mutable")
    protected Boolean mutable;
    @XmlAttribute(name = "optimistic-lock")
    protected Boolean optimisticLock;
    @XmlAttribute(name = "collection-type")
    protected String collectionType;
    @XmlAttribute(name = "persister")
    protected String persister;
    
    @Override
    public String getSubselect() {
        return this.subselect;
    }
    
    public void setSubselect(final String value) {
        this.subselect = value;
    }
    
    @Override
    public JaxbHbmCacheType getCache() {
        return this.cache;
    }
    
    public void setCache(final JaxbHbmCacheType value) {
        this.cache = value;
    }
    
    @Override
    public List<JaxbHbmSynchronizeType> getSynchronize() {
        if (this.synchronize == null) {
            this.synchronize = new ArrayList<JaxbHbmSynchronizeType>();
        }
        return this.synchronize;
    }
    
    @Override
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    @Override
    public JaxbHbmKeyType getKey() {
        return this.key;
    }
    
    public void setKey(final JaxbHbmKeyType value) {
        this.key = value;
    }
    
    public JaxbHbmMapKeyBasicType getMapKey() {
        return this.mapKey;
    }
    
    public void setMapKey(final JaxbHbmMapKeyBasicType value) {
        this.mapKey = value;
    }
    
    public JaxbHbmMapKeyCompositeType getCompositeMapKey() {
        return this.compositeMapKey;
    }
    
    public void setCompositeMapKey(final JaxbHbmMapKeyCompositeType value) {
        this.compositeMapKey = value;
    }
    
    public JaxbHbmMapKeyManyToManyType getMapKeyManyToMany() {
        return this.mapKeyManyToMany;
    }
    
    public void setMapKeyManyToMany(final JaxbHbmMapKeyManyToManyType value) {
        this.mapKeyManyToMany = value;
    }
    
    public JaxbHbmIndexType getIndex() {
        return this.index;
    }
    
    public void setIndex(final JaxbHbmIndexType value) {
        this.index = value;
    }
    
    public JaxbHbmCompositeIndexType getCompositeIndex() {
        return this.compositeIndex;
    }
    
    public void setCompositeIndex(final JaxbHbmCompositeIndexType value) {
        this.compositeIndex = value;
    }
    
    public JaxbHbmIndexManyToManyType getIndexManyToMany() {
        return this.indexManyToMany;
    }
    
    public void setIndexManyToMany(final JaxbHbmIndexManyToManyType value) {
        this.indexManyToMany = value;
    }
    
    public JaxbHbmIndexManyToAnyType getIndexManyToAny() {
        return this.indexManyToAny;
    }
    
    public void setIndexManyToAny(final JaxbHbmIndexManyToAnyType value) {
        this.indexManyToAny = value;
    }
    
    @Override
    public JaxbHbmBasicCollectionElementType getElement() {
        return this.element;
    }
    
    public void setElement(final JaxbHbmBasicCollectionElementType value) {
        this.element = value;
    }
    
    @Override
    public JaxbHbmOneToManyCollectionElementType getOneToMany() {
        return this.oneToMany;
    }
    
    public void setOneToMany(final JaxbHbmOneToManyCollectionElementType value) {
        this.oneToMany = value;
    }
    
    @Override
    public JaxbHbmManyToManyCollectionElementType getManyToMany() {
        return this.manyToMany;
    }
    
    public void setManyToMany(final JaxbHbmManyToManyCollectionElementType value) {
        this.manyToMany = value;
    }
    
    @Override
    public JaxbHbmCompositeCollectionElementType getCompositeElement() {
        return this.compositeElement;
    }
    
    public void setCompositeElement(final JaxbHbmCompositeCollectionElementType value) {
        this.compositeElement = value;
    }
    
    @Override
    public JaxbHbmManyToAnyCollectionElementType getManyToAny() {
        return this.manyToAny;
    }
    
    public void setManyToAny(final JaxbHbmManyToAnyCollectionElementType value) {
        this.manyToAny = value;
    }
    
    @Override
    public JaxbHbmLoaderType getLoader() {
        return this.loader;
    }
    
    public void setLoader(final JaxbHbmLoaderType value) {
        this.loader = value;
    }
    
    @Override
    public JaxbHbmCustomSqlDmlType getSqlInsert() {
        return this.sqlInsert;
    }
    
    public void setSqlInsert(final JaxbHbmCustomSqlDmlType value) {
        this.sqlInsert = value;
    }
    
    @Override
    public JaxbHbmCustomSqlDmlType getSqlUpdate() {
        return this.sqlUpdate;
    }
    
    public void setSqlUpdate(final JaxbHbmCustomSqlDmlType value) {
        this.sqlUpdate = value;
    }
    
    @Override
    public JaxbHbmCustomSqlDmlType getSqlDelete() {
        return this.sqlDelete;
    }
    
    public void setSqlDelete(final JaxbHbmCustomSqlDmlType value) {
        this.sqlDelete = value;
    }
    
    @Override
    public JaxbHbmCustomSqlDmlType getSqlDeleteAll() {
        return this.sqlDeleteAll;
    }
    
    public void setSqlDeleteAll(final JaxbHbmCustomSqlDmlType value) {
        this.sqlDeleteAll = value;
    }
    
    @Override
    public List<JaxbHbmFilterType> getFilter() {
        if (this.filter == null) {
            this.filter = new ArrayList<JaxbHbmFilterType>();
        }
        return this.filter;
    }
    
    public Boolean isEmbedXml() {
        return this.embedXml;
    }
    
    public void setEmbedXml(final Boolean value) {
        this.embedXml = value;
    }
    
    @Override
    public JaxbHbmFetchStyleWithSubselectEnum getFetch() {
        return this.fetch;
    }
    
    public void setFetch(final JaxbHbmFetchStyleWithSubselectEnum value) {
        this.fetch = value;
    }
    
    @Override
    public JaxbHbmLazyWithExtraEnum getLazy() {
        return this.lazy;
    }
    
    public void setLazy(final JaxbHbmLazyWithExtraEnum value) {
        this.lazy = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    public String getOrderBy() {
        return this.orderBy;
    }
    
    public void setOrderBy(final String value) {
        this.orderBy = value;
    }
    
    @Override
    public JaxbHbmOuterJoinEnum getOuterJoin() {
        return this.outerJoin;
    }
    
    public void setOuterJoin(final JaxbHbmOuterJoinEnum value) {
        this.outerJoin = value;
    }
    
    public String getSort() {
        if (this.sort == null) {
            return "unsorted";
        }
        return this.sort;
    }
    
    public void setSort(final String value) {
        this.sort = value;
    }
    
    @Override
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String value) {
        this.schema = value;
    }
    
    @Override
    public String getCatalog() {
        return this.catalog;
    }
    
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    @Override
    public String getTable() {
        return this.table;
    }
    
    public void setTable(final String value) {
        this.table = value;
    }
    
    @Override
    public String getSubselectAttribute() {
        return this.subselectAttribute;
    }
    
    public void setSubselectAttribute(final String value) {
        this.subselectAttribute = value;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @Override
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    @Override
    public String getCheck() {
        return this.check;
    }
    
    public void setCheck(final String value) {
        this.check = value;
    }
    
    @Override
    public String getWhere() {
        return this.where;
    }
    
    public void setWhere(final String value) {
        this.where = value;
    }
    
    @Override
    public String getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final String value) {
        this.cascade = value;
    }
    
    @Override
    public int getBatchSize() {
        if (this.batchSize == null) {
            return -1;
        }
        return this.batchSize;
    }
    
    public void setBatchSize(final Integer value) {
        this.batchSize = value;
    }
    
    @Override
    public boolean isInverse() {
        return this.inverse != null && this.inverse;
    }
    
    public void setInverse(final Boolean value) {
        this.inverse = value;
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable == null || this.mutable;
    }
    
    public void setMutable(final Boolean value) {
        this.mutable = value;
    }
    
    @Override
    public boolean isOptimisticLock() {
        return this.optimisticLock == null || this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
    }
    
    @Override
    public String getCollectionType() {
        return this.collectionType;
    }
    
    public void setCollectionType(final String value) {
        this.collectionType = value;
    }
    
    @Override
    public String getPersister() {
        return this.persister;
    }
    
    public void setPersister(final String value) {
        this.persister = value;
    }
}
