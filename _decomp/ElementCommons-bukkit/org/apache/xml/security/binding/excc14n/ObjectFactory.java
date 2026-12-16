// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.excc14n;

import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _InclusiveNamespaces_QNAME;
    
    public InclusiveNamespaces createInclusiveNamespaces() {
        return new InclusiveNamespaces();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/10/xml-exc-c14n#", name = "InclusiveNamespaces")
    public JAXBElement<InclusiveNamespaces> createInclusiveNamespaces(final InclusiveNamespaces value) {
        return (JAXBElement<InclusiveNamespaces>)new JAXBElement(ObjectFactory._InclusiveNamespaces_QNAME, (Class)InclusiveNamespaces.class, (Class)null, (Object)value);
    }
    
    static {
        _InclusiveNamespaces_QNAME = new QName("http://www.w3.org/2001/10/xml-exc-c14n#", "InclusiveNamespaces");
    }
}
