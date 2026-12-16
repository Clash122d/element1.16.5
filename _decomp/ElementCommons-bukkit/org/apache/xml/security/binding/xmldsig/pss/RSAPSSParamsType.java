// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig.pss;

import javax.xml.bind.annotation.XmlElement;
import org.apache.xml.security.binding.xmldsig.DigestMethodType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RSAPSSParamsType", namespace = "http://www.w3.org/2007/05/xmldsig-more#", propOrder = { "digestMethod", "maskGenerationFunction", "saltLength", "trailerField" })
@XmlSeeAlso({ RSAPSSParams.class })
public class RSAPSSParamsType
{
    @XmlElement(name = "DigestMethod", namespace = "http://www.w3.org/2000/09/xmldsig#")
    protected DigestMethodType digestMethod;
    @XmlElement(name = "MaskGenerationFunction", namespace = "http://www.w3.org/2007/05/xmldsig-more#")
    protected MaskGenerationFunctionType maskGenerationFunction;
    @XmlElement(name = "SaltLength", namespace = "http://www.w3.org/2007/05/xmldsig-more#")
    protected Integer saltLength;
    @XmlElement(name = "TrailerField", namespace = "http://www.w3.org/2007/05/xmldsig-more#")
    protected Integer trailerField;
    
    public DigestMethodType getDigestMethod() {
        return this.digestMethod;
    }
    
    public void setDigestMethod(final DigestMethodType value) {
        this.digestMethod = value;
    }
    
    public MaskGenerationFunctionType getMaskGenerationFunction() {
        return this.maskGenerationFunction;
    }
    
    public void setMaskGenerationFunction(final MaskGenerationFunctionType value) {
        this.maskGenerationFunction = value;
    }
    
    public Integer getSaltLength() {
        return this.saltLength;
    }
    
    public void setSaltLength(final Integer value) {
        this.saltLength = value;
    }
    
    public Integer getTrailerField() {
        return this.trailerField;
    }
    
    public void setTrailerField(final Integer value) {
        this.trailerField = value;
    }
}
