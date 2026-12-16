// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAdjPoint2DImpl extends XmlComplexContentImpl implements CTAdjPoint2D
{
    private static final long serialVersionUID = 1L;
    private static final QName X$0;
    private static final QName Y$2;
    
    public CTAdjPoint2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAdjPoint2DImpl.X$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTAdjPoint2DImpl.X$0);
            return target;
        }
    }
    
    @Override
    public void setX(final Object x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAdjPoint2DImpl.X$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAdjPoint2DImpl.X$0);
            }
            target.setObjectValue(x);
        }
    }
    
    @Override
    public void xsetX(final STAdjCoordinate x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTAdjPoint2DImpl.X$0);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTAdjPoint2DImpl.X$0);
            }
            target.set(x);
        }
    }
    
    @Override
    public Object getY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAdjPoint2DImpl.Y$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTAdjPoint2DImpl.Y$2);
            return target;
        }
    }
    
    @Override
    public void setY(final Object y) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAdjPoint2DImpl.Y$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAdjPoint2DImpl.Y$2);
            }
            target.setObjectValue(y);
        }
    }
    
    @Override
    public void xsetY(final STAdjCoordinate y) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTAdjPoint2DImpl.Y$2);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTAdjPoint2DImpl.Y$2);
            }
            target.set(y);
        }
    }
    
    static {
        X$0 = new QName("", "x");
        Y$2 = new QName("", "y");
    }
}
