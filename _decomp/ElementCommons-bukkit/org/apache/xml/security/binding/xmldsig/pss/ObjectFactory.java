// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig.pss;

import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    public RSAPSSParams createRSAPSSParams() {
        return new RSAPSSParams();
    }
    
    public RSAPSSParamsType createRSAPSSParamsType() {
        return new RSAPSSParamsType();
    }
    
    public MaskGenerationFunctionType createMaskGenerationFunctionType() {
        return new MaskGenerationFunctionType();
    }
}
