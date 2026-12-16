// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPoint2DImpl extends XmlComplexContentImpl implements CTPoint2D
{
    private static final long serialVersionUID = 1L;
    private static final QName X$0;
    private static final QName Y$2;
    
    public CTPoint2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPoint2DImpl.X$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTPoint2DImpl.X$0);
            return target;
        }
    }
    
    @Override
    public void setX(final Object x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPoint2DImpl.X$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPoint2DImpl.X$0);
            }
            target.setObjectValue(x);
        }
    }
    
    @Override
    public void xsetX(final STCoordinate x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTPoint2DImpl.X$0);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTPoint2DImpl.X$0);
            }
            target.set(x);
        }
    }
    
    @Override
    public Object getY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPoint2DImpl.Y$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTPoint2DImpl.Y$2);
            return target;
        }
    }
    
    @Override
    public void setY(final Object y) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPoint2DImpl.Y$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPoint2DImpl.Y$2);
            }
            target.setObjectValue(y);
        }
    }
    
    @Override
    public void xsetY(final STCoordinate y) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTPoint2DImpl.Y$2);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTPoint2DImpl.Y$2);
            }
            target.set(y);
        }
    }
    
    static {
        X$0 = new QName("", "x");
        Y$2 = new QName("", "y");
    }
}
