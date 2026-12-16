// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextTabAlignType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStop;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextTabStopImpl extends XmlComplexContentImpl implements CTTextTabStop
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName ALGN$2;
    
    public CTTextTabStopImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextTabStopImpl.POS$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextTabStopImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextTabStopImpl.POS$0) != null;
        }
    }
    
    @Override
    public void setPos(final Object pos) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextTabStopImpl.POS$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextTabStopImpl.POS$0);
            }
            target.setObjectValue(pos);
        }
    }
    
    @Override
    public void xsetPos(final STCoordinate32 pos) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextTabStopImpl.POS$0);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextTabStopImpl.POS$0);
            }
            target.set(pos);
        }
    }
    
    @Override
    public void unsetPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextTabStopImpl.POS$0);
        }
    }
    
    @Override
    public STTextTabAlignType.Enum getAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextTabStopImpl.ALGN$2);
            if (target == null) {
                return null;
            }
            return (STTextTabAlignType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextTabAlignType xgetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextTabAlignType target = null;
            target = (STTextTabAlignType)this.get_store().find_attribute_user(CTTextTabStopImpl.ALGN$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextTabStopImpl.ALGN$2) != null;
        }
    }
    
    @Override
    public void setAlgn(final STTextTabAlignType.Enum algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextTabStopImpl.ALGN$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextTabStopImpl.ALGN$2);
            }
            target.setEnumValue(algn);
        }
    }
    
    @Override
    public void xsetAlgn(final STTextTabAlignType algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextTabAlignType target = null;
            target = (STTextTabAlignType)this.get_store().find_attribute_user(CTTextTabStopImpl.ALGN$2);
            if (target == null) {
                target = (STTextTabAlignType)this.get_store().add_attribute_user(CTTextTabStopImpl.ALGN$2);
            }
            target.set(algn);
        }
    }
    
    @Override
    public void unsetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextTabStopImpl.ALGN$2);
        }
    }
    
    static {
        POS$0 = new QName("", "pos");
        ALGN$2 = new QName("", "algn");
    }
}
