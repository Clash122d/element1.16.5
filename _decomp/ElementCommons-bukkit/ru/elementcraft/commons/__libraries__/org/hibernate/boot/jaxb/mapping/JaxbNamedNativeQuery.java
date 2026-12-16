// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "named-native-query", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "query", "hint", "synchronizations", "comment", "timeout", "flushMode", "cacheable", "cacheMode", "cacheRegion", "fetchSize", "readOnly", "queryParam" })
public class JaxbNamedNativeQuery implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected String query;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbQueryHint> hint;
    @XmlElement(name = "synchronize", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbSynchronizedTable> synchronizations;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Integer timeout;
    @XmlElement(name = "flush-mode", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter19.class)
    @XmlSchemaType(name = "token")
    protected FlushMode flushMode;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean cacheable;
    @XmlElement(name = "cache-mode", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter16.class)
    @XmlSchemaType(name = "token")
    protected CacheMode cacheMode;
    @XmlElement(name = "cache-region", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String cacheRegion;
    @XmlElement(name = "fetch-size", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Integer fetchSize;
    @XmlElement(name = "read-only", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean readOnly;
    @XmlElement(name = "query-param", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbQueryParamType> queryParam;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "result-class")
    protected String resultClass;
    @XmlAttribute(name = "result-set-mapping")
    protected String resultSetMapping;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public String getQuery() {
        return this.query;
    }
    
    public void setQuery(final String value) {
        this.query = value;
    }
    
    public List<JaxbQueryHint> getHint() {
        if (this.hint == null) {
            this.hint = new ArrayList<JaxbQueryHint>();
        }
        return this.hint;
    }
    
    public List<JaxbSynchronizedTable> getSynchronizations() {
        if (this.synchronizations == null) {
            this.synchronizations = new ArrayList<JaxbSynchronizedTable>();
        }
        return this.synchronizations;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    public Integer getTimeout() {
        return this.timeout;
    }
    
    public void setTimeout(final Integer value) {
        this.timeout = value;
    }
    
    public FlushMode getFlushMode() {
        return this.flushMode;
    }
    
    public void setFlushMode(final FlushMode value) {
        this.flushMode = value;
    }
    
    public Boolean isCacheable() {
        return this.cacheable;
    }
    
    public void setCacheable(final Boolean value) {
        this.cacheable = value;
    }
    
    public CacheMode getCacheMode() {
        return this.cacheMode;
    }
    
    public void setCacheMode(final CacheMode value) {
        this.cacheMode = value;
    }
    
    public String getCacheRegion() {
        return this.cacheRegion;
    }
    
    public void setCacheRegion(final String value) {
        this.cacheRegion = value;
    }
    
    public Integer getFetchSize() {
        return this.fetchSize;
    }
    
    public void setFetchSize(final Integer value) {
        this.fetchSize = value;
    }
    
    public Boolean isReadOnly() {
        return this.readOnly;
    }
    
    public void setReadOnly(final Boolean value) {
        this.readOnly = value;
    }
    
    public List<JaxbQueryParamType> getQueryParam() {
        if (this.queryParam == null) {
            this.queryParam = new ArrayList<JaxbQueryParamType>();
        }
        return this.queryParam;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getResultClass() {
        return this.resultClass;
    }
    
    public void setResultClass(final String value) {
        this.resultClass = value;
    }
    
    public String getResultSetMapping() {
        return this.resultSetMapping;
    }
    
    public void setResultSetMapping(final String value) {
        this.resultSetMapping = value;
    }
}
