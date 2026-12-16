// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xop;

import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _Include_QNAME;
    
    public Include createInclude() {
        return new Include();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2004/08/xop/include", name = "Include")
    public JAXBElement<Include> createInclude(final Include value) {
        return (JAXBElement<Include>)new JAXBElement(ObjectFactory._Include_QNAME, (Class)Include.class, (Class)null, (Object)value);
    }
    
    static {
        _Include_QNAME = new QName("http://www.w3.org/2004/08/xop/include", "Include");
    }
}
