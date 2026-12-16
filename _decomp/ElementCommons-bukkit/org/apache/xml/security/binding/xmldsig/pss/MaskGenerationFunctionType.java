// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig.pss;

import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import org.apache.xml.security.binding.xmldsig.DigestMethodType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MaskGenerationFunctionType", namespace = "http://www.w3.org/2007/05/xmldsig-more#", propOrder = { "digestMethod" })
public class MaskGenerationFunctionType
{
    @XmlElement(name = "DigestMethod", namespace = "http://www.w3.org/2000/09/xmldsig#")
    protected DigestMethodType digestMethod;
    @XmlAttribute(name = "Algorithm")
    @XmlSchemaType(name = "anyURI")
    protected String algorithm;
    
    public DigestMethodType getDigestMethod() {
        return this.digestMethod;
    }
    
    public void setDigestMethod(final DigestMethodType value) {
        this.digestMethod = value;
    }
    
    public String getAlgorithm() {
        if (this.algorithm == null) {
            return "http://www.w3.org/2007/05/xmldsig-more#MGF1";
        }
        return this.algorithm;
    }
    
    public void setAlgorithm(final String value) {
        this.algorithm = value;
    }
}
