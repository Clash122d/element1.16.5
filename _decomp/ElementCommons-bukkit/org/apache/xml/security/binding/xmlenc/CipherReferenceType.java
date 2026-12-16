// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmlenc;

import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CipherReferenceType", namespace = "http://www.w3.org/2001/04/xmlenc#", propOrder = { "transforms" })
public class CipherReferenceType
{
    @XmlElement(name = "Transforms", namespace = "http://www.w3.org/2001/04/xmlenc#")
    protected TransformsType transforms;
    @XmlAttribute(name = "URI", required = true)
    @XmlSchemaType(name = "anyURI")
    protected String uri;
    
    public TransformsType getTransforms() {
        return this.transforms;
    }
    
    public void setTransforms(final TransformsType value) {
        this.transforms = value;
    }
    
    public String getURI() {
        return this.uri;
    }
    
    public void setURI(final String value) {
        this.uri = value;
    }
}
