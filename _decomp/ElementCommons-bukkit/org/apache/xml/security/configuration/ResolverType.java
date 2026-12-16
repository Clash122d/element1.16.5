// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.configuration;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlValue;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResolverType", namespace = "http://www.xmlsecurity.org/NS/configuration", propOrder = { "value" })
public class ResolverType
{
    @XmlValue
    protected String value;
    @XmlAttribute(name = "JAVACLASS", required = true)
    protected String javaclass;
    @XmlAttribute(name = "DESCRIPTION", required = true)
    protected String description;
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
    
    public String getJAVACLASS() {
        return this.javaclass;
    }
    
    public void setJAVACLASS(final String value) {
        this.javaclass = value;
    }
    
    public String getDESCRIPTION() {
        return this.description;
    }
    
    public void setDESCRIPTION(final String value) {
        this.description = value;
    }
}
