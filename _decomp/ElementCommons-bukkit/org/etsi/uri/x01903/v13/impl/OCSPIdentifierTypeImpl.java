// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlDateTime;
import org.apache.xmlbeans.SimpleValue;
import java.util.Calendar;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.ResponderIDType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.OCSPIdentifierType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class OCSPIdentifierTypeImpl extends XmlComplexContentImpl implements OCSPIdentifierType
{
    private static final long serialVersionUID = 1L;
    private static final QName RESPONDERID$0;
    private static final QName PRODUCEDAT$2;
    private static final QName URI$4;
    
    public OCSPIdentifierTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public ResponderIDType getResponderID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ResponderIDType target = null;
            target = (ResponderIDType)this.get_store().find_element_user(OCSPIdentifierTypeImpl.RESPONDERID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setResponderID(final ResponderIDType responderID) {
        this.generatedSetterHelperImpl(responderID, OCSPIdentifierTypeImpl.RESPONDERID$0, 0, (short)1);
    }
    
    @Override
    public ResponderIDType addNewResponderID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ResponderIDType target = null;
            target = (ResponderIDType)this.get_store().add_element_user(OCSPIdentifierTypeImpl.RESPONDERID$0);
            return target;
        }
    }
    
    @Override
    public Calendar getProducedAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2, 0);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetProducedAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2, 0);
            return target;
        }
    }
    
    @Override
    public void setProducedAt(final Calendar producedAt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2);
            }
            target.setCalendarValue(producedAt);
        }
    }
    
    @Override
    public void xsetProducedAt(final XmlDateTime producedAt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2, 0);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_element_user(OCSPIdentifierTypeImpl.PRODUCEDAT$2);
            }
            target.set(producedAt);
        }
    }
    
    @Override
    public String getURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(OCSPIdentifierTypeImpl.URI$4) != null;
        }
    }
    
    @Override
    public void setURI(final String uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            }
            target.setStringValue(uri);
        }
    }
    
    @Override
    public void xsetURI(final XmlAnyURI uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(OCSPIdentifierTypeImpl.URI$4);
            }
            target.set(uri);
        }
    }
    
    @Override
    public void unsetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(OCSPIdentifierTypeImpl.URI$4);
        }
    }
    
    static {
        RESPONDERID$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ResponderID");
        PRODUCEDAT$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ProducedAt");
        URI$4 = new QName("", "URI");
    }
}
