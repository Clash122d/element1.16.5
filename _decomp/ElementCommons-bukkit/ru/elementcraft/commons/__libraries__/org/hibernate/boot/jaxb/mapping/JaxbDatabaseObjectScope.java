// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "database-object-scope", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "content" })
public class JaxbDatabaseObjectScope implements Serializable
{
    @XmlValue
    protected String content;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "minimumVersion")
    protected String minimumVersion;
    @XmlAttribute(name = "maximumVersion")
    protected String maximumVersion;
    
    public String getContent() {
        return this.content;
    }
    
    public void setContent(final String value) {
        this.content = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getMinimumVersion() {
        return this.minimumVersion;
    }
    
    public void setMinimumVersion(final String value) {
        this.minimumVersion = value;
    }
    
    public String getMaximumVersion() {
        return this.maximumVersion;
    }
    
    public void setMaximumVersion(final String value) {
        this.maximumVersion = value;
    }
}
