// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig11;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CurveType", namespace = "http://www.w3.org/2009/xmldsig11#", propOrder = { "a", "b" })
public class CurveType
{
    @XmlElement(name = "A", namespace = "http://www.w3.org/2009/xmldsig11#", required = true)
    protected byte[] a;
    @XmlElement(name = "B", namespace = "http://www.w3.org/2009/xmldsig11#", required = true)
    protected byte[] b;
    
    public byte[] getA() {
        return this.a;
    }
    
    public void setA(final byte[] value) {
        this.a = value;
    }
    
    public byte[] getB() {
        return this.b;
    }
    
    public void setB(final byte[] value) {
        this.b = value;
    }
}
