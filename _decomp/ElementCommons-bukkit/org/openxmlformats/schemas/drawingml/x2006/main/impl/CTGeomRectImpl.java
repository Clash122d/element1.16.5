// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomRect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGeomRectImpl extends XmlComplexContentImpl implements CTGeomRect
{
    private static final long serialVersionUID = 1L;
    private static final QName L$0;
    private static final QName T$2;
    private static final QName R$4;
    private static final QName B$6;
    
    public CTGeomRectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.L$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.L$0);
            return target;
        }
    }
    
    @Override
    public void setL(final Object l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.L$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomRectImpl.L$0);
            }
            target.setObjectValue(l);
        }
    }
    
    @Override
    public void xsetL(final STAdjCoordinate l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.L$0);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTGeomRectImpl.L$0);
            }
            target.set(l);
        }
    }
    
    @Override
    public Object getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.T$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.T$2);
            return target;
        }
    }
    
    @Override
    public void setT(final Object t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.T$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomRectImpl.T$2);
            }
            target.setObjectValue(t);
        }
    }
    
    @Override
    public void xsetT(final STAdjCoordinate t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.T$2);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTGeomRectImpl.T$2);
            }
            target.set(t);
        }
    }
    
    @Override
    public Object getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.R$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.R$4);
            return target;
        }
    }
    
    @Override
    public void setR(final Object r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.R$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomRectImpl.R$4);
            }
            target.setObjectValue(r);
        }
    }
    
    @Override
    public void xsetR(final STAdjCoordinate r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.R$4);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTGeomRectImpl.R$4);
            }
            target.set(r);
        }
    }
    
    @Override
    public Object getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.B$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.B$6);
            return target;
        }
    }
    
    @Override
    public void setB(final Object b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGeomRectImpl.B$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGeomRectImpl.B$6);
            }
            target.setObjectValue(b);
        }
    }
    
    @Override
    public void xsetB(final STAdjCoordinate b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTGeomRectImpl.B$6);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTGeomRectImpl.B$6);
            }
            target.set(b);
        }
    }
    
    static {
        L$0 = new QName("", "l");
        T$2 = new QName("", "t");
        R$4 = new QName("", "r");
        B$6 = new QName("", "b");
    }
}
