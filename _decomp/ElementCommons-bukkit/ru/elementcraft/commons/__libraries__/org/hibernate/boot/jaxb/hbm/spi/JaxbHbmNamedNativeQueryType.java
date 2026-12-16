// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlMixed;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRef;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRefs;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NamedNativeQueryType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "content" })
public class JaxbHbmNamedNativeQueryType implements Serializable
{
    @XmlElementRefs({ @XmlElementRef(name = "query-param", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false), @XmlElementRef(name = "return-scalar", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false), @XmlElementRef(name = "return", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false), @XmlElementRef(name = "return-join", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false), @XmlElementRef(name = "load-collection", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false), @XmlElementRef(name = "synchronize", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JAXBElement.class, required = false) })
    @XmlMixed
    protected List<Serializable> content;
    @XmlAttribute(name = "cache-mode")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected CacheMode cacheMode;
    @XmlAttribute(name = "cache-region")
    protected String cacheRegion;
    @XmlAttribute(name = "cacheable")
    protected Boolean cacheable;
    @XmlAttribute(name = "comment")
    protected String comment;
    @XmlAttribute(name = "fetch-size")
    protected Integer fetchSize;
    @XmlAttribute(name = "flush-mode")
    @XmlJavaTypeAdapter(Adapter5.class)
    protected FlushMode flushMode;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "read-only")
    protected Boolean readOnly;
    @XmlAttribute(name = "timeout")
    protected Integer timeout;
    @XmlAttribute(name = "callable")
    protected Boolean callable;
    @XmlAttribute(name = "resultset-ref")
    protected String resultsetRef;
    
    public List<Serializable> getContent() {
        if (this.content == null) {
            this.content = new ArrayList<Serializable>();
        }
        return this.content;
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
    
    public boolean isCacheable() {
        return this.cacheable != null && this.cacheable;
    }
    
    public void setCacheable(final Boolean value) {
        this.cacheable = value;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    public Integer getFetchSize() {
        return this.fetchSize;
    }
    
    public void setFetchSize(final Integer value) {
        this.fetchSize = value;
    }
    
    public FlushMode getFlushMode() {
        return this.flushMode;
    }
    
    public void setFlushMode(final FlushMode value) {
        this.flushMode = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public boolean isReadOnly() {
        return this.readOnly != null && this.readOnly;
    }
    
    public void setReadOnly(final Boolean value) {
        this.readOnly = value;
    }
    
    public Integer getTimeout() {
        return this.timeout;
    }
    
    public void setTimeout(final Integer value) {
        this.timeout = value;
    }
    
    public boolean isCallable() {
        return this.callable != null && this.callable;
    }
    
    public void setCallable(final Boolean value) {
        this.callable = value;
    }
    
    public String getResultsetRef() {
        return this.resultsetRef;
    }
    
    public void setResultsetRef(final String value) {
        this.resultsetRef = value;
    }
}
