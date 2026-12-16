// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MappingReferenceType", namespace = "http://www.hibernate.org/xsd/orm/cfg")
public class JaxbCfgMappingReferenceType
{
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "file")
    protected String file;
    @XmlAttribute(name = "jar")
    protected String jar;
    @XmlAttribute(name = "package")
    protected String _package;
    @XmlAttribute(name = "resource")
    protected String resource;
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getFile() {
        return this.file;
    }
    
    public void setFile(final String value) {
        this.file = value;
    }
    
    public String getJar() {
        return this.jar;
    }
    
    public void setJar(final String value) {
        this.jar = value;
    }
    
    public String getPackage() {
        return this._package;
    }
    
    public void setPackage(final String value) {
        this._package = value;
    }
    
    public String getResource() {
        return this.resource;
    }
    
    public void setResource(final String value) {
        this.resource = value;
    }
}
