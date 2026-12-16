// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectDataImpl extends XmlComplexContentImpl implements CTGraphicalObjectData
{
    private static final long serialVersionUID = 1L;
    private static final QName URI$0;
    
    public CTGraphicalObjectDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getUri() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetUri() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            return target;
        }
    }
    
    @Override
    public void setUri(final String uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            }
            target.setStringValue(uri);
        }
    }
    
    @Override
    public void xsetUri(final XmlToken uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            if (target == null) {
                target = (XmlToken)this.get_store().add_attribute_user(CTGraphicalObjectDataImpl.URI$0);
            }
            target.set(uri);
        }
    }
    
    static {
        URI$0 = new QName("", "uri");
    }
}
