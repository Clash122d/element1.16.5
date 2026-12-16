// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STDrawingElementId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConnectionImpl extends XmlComplexContentImpl implements CTConnection
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName IDX$2;
    
    public CTConnectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionImpl.ID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDrawingElementId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTConnectionImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConnectionImpl.ID$0);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final STDrawingElementId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTConnectionImpl.ID$0);
            if (target == null) {
                target = (STDrawingElementId)this.get_store().add_attribute_user(CTConnectionImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public long getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionImpl.IDX$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTConnectionImpl.IDX$2);
            return target;
        }
    }
    
    @Override
    public void setIdx(final long idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConnectionImpl.IDX$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConnectionImpl.IDX$2);
            }
            target.setLongValue(idx);
        }
    }
    
    @Override
    public void xsetIdx(final XmlUnsignedInt idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTConnectionImpl.IDX$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTConnectionImpl.IDX$2);
            }
            target.set(idx);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        IDX$2 = new QName("", "idx");
    }
}
