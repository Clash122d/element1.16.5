// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRelativeRectImpl extends XmlComplexContentImpl implements CTRelativeRect
{
    private static final long serialVersionUID = 1L;
    private static final QName L$0;
    private static final QName T$2;
    private static final QName R$4;
    private static final QName B$6;
    
    public CTRelativeRectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.L$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRelativeRectImpl.L$0);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.L$0);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTRelativeRectImpl.L$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRelativeRectImpl.L$0) != null;
        }
    }
    
    @Override
    public void setL(final Object l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.L$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRelativeRectImpl.L$0);
            }
            target.setObjectValue(l);
        }
    }
    
    @Override
    public void xsetL(final STPercentage l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.L$0);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTRelativeRectImpl.L$0);
            }
            target.set(l);
        }
    }
    
    @Override
    public void unsetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRelativeRectImpl.L$0);
        }
    }
    
    @Override
    public Object getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.T$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRelativeRectImpl.T$2);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.T$2);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTRelativeRectImpl.T$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRelativeRectImpl.T$2) != null;
        }
    }
    
    @Override
    public void setT(final Object t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.T$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRelativeRectImpl.T$2);
            }
            target.setObjectValue(t);
        }
    }
    
    @Override
    public void xsetT(final STPercentage t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.T$2);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTRelativeRectImpl.T$2);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRelativeRectImpl.T$2);
        }
    }
    
    @Override
    public Object getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.R$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRelativeRectImpl.R$4);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.R$4);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTRelativeRectImpl.R$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRelativeRectImpl.R$4) != null;
        }
    }
    
    @Override
    public void setR(final Object r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.R$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRelativeRectImpl.R$4);
            }
            target.setObjectValue(r);
        }
    }
    
    @Override
    public void xsetR(final STPercentage r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.R$4);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTRelativeRectImpl.R$4);
            }
            target.set(r);
        }
    }
    
    @Override
    public void unsetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRelativeRectImpl.R$4);
        }
    }
    
    @Override
    public Object getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.B$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRelativeRectImpl.B$6);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.B$6);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTRelativeRectImpl.B$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRelativeRectImpl.B$6) != null;
        }
    }
    
    @Override
    public void setB(final Object b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelativeRectImpl.B$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRelativeRectImpl.B$6);
            }
            target.setObjectValue(b);
        }
    }
    
    @Override
    public void xsetB(final STPercentage b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTRelativeRectImpl.B$6);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTRelativeRectImpl.B$6);
            }
            target.set(b);
        }
    }
    
    @Override
    public void unsetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRelativeRectImpl.B$6);
        }
    }
    
    static {
        L$0 = new QName("", "l");
        T$2 = new QName("", "t");
        R$4 = new QName("", "r");
        B$6 = new QName("", "b");
    }
}
