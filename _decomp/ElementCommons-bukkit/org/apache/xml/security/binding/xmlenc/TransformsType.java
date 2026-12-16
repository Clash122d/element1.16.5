// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmlenc;

import java.util.ArrayList;
import javax.xml.bind.annotation.XmlElement;
import org.apache.xml.security.binding.xmldsig.TransformType;
import java.util.List;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransformsType", namespace = "http://www.w3.org/2001/04/xmlenc#", propOrder = { "transform" })
public class TransformsType
{
    @XmlElement(name = "Transform", namespace = "http://www.w3.org/2000/09/xmldsig#", required = true)
    protected List<TransformType> transform;
    
    public List<TransformType> getTransform() {
        if (this.transform == null) {
            this.transform = new ArrayList<TransformType>();
        }
        return this.transform;
    }
}
