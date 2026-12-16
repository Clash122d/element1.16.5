// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedAngle;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLinearShadeProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLinearShadePropertiesImpl extends XmlComplexContentImpl implements CTLinearShadeProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName ANG$0;
    private static final QName SCALED$2;
    
    public CTLinearShadePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveFixedAngle xgetAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedAngle target = null;
            target = (STPositiveFixedAngle)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.ANG$0) != null;
        }
    }
    
    @Override
    public void setAng(final int ang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            }
            target.setIntValue(ang);
        }
    }
    
    @Override
    public void xsetAng(final STPositiveFixedAngle ang) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedAngle target = null;
            target = (STPositiveFixedAngle)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            if (target == null) {
                target = (STPositiveFixedAngle)this.get_store().add_attribute_user(CTLinearShadePropertiesImpl.ANG$0);
            }
            target.set(ang);
        }
    }
    
    @Override
    public void unsetAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinearShadePropertiesImpl.ANG$0);
        }
    }
    
    @Override
    public boolean getScaled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetScaled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetScaled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.SCALED$2) != null;
        }
    }
    
    @Override
    public void setScaled(final boolean scaled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            }
            target.setBooleanValue(scaled);
        }
    }
    
    @Override
    public void xsetScaled(final XmlBoolean scaled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTLinearShadePropertiesImpl.SCALED$2);
            }
            target.set(scaled);
        }
    }
    
    @Override
    public void unsetScaled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinearShadePropertiesImpl.SCALED$2);
        }
    }
    
    static {
        ANG$0 = new QName("", "ang");
        SCALED$2 = new QName("", "scaled");
    }
}
