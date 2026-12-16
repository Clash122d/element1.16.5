// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.configuration;

import java.util.ArrayList;
import javax.xml.bind.annotation.XmlElement;
import java.util.List;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResourceResolversType", namespace = "http://www.xmlsecurity.org/NS/configuration", propOrder = { "resolver" })
public class ResourceResolversType
{
    @XmlElement(name = "Resolver", namespace = "http://www.xmlsecurity.org/NS/configuration")
    protected List<ResolverType> resolver;
    
    public List<ResolverType> getResolver() {
        if (this.resolver == null) {
            this.resolver = new ArrayList<ResolverType>();
        }
        return this.resolver;
    }
}
