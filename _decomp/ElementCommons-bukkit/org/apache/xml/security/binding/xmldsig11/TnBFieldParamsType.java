// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig11;

import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlElement;
import java.math.BigInteger;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TnBFieldParamsType", namespace = "http://www.w3.org/2009/xmldsig11#", propOrder = { "k" })
public class TnBFieldParamsType extends CharTwoFieldParamsType
{
    @XmlElement(name = "K", namespace = "http://www.w3.org/2009/xmldsig11#", required = true)
    @XmlSchemaType(name = "positiveInteger")
    protected BigInteger k;
    
    public BigInteger getK() {
        return this.k;
    }
    
    public void setK(final BigInteger value) {
        this.k = value;
    }
}
