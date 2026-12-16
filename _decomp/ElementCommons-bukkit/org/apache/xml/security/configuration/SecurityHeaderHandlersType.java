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
@XmlType(name = "SecurityHeaderHandlersType", namespace = "http://www.xmlsecurity.org/NS/configuration", propOrder = { "handler" })
public class SecurityHeaderHandlersType
{
    @XmlElement(name = "Handler", namespace = "http://www.xmlsecurity.org/NS/configuration")
    protected List<HandlerType> handler;
    
    public List<HandlerType> getHandler() {
        if (this.handler == null) {
            this.handler = new ArrayList<HandlerType>();
        }
        return this.handler;
    }
}
