// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositivePercentage;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaModulateFixedEffect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAlphaModulateFixedEffectImpl extends XmlComplexContentImpl implements CTAlphaModulateFixedEffect
{
    private static final long serialVersionUID = 1L;
    private static final QName AMT$0;
    
    public CTAlphaModulateFixedEffectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getAmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTAlphaModulateFixedEffectImpl.AMT$0);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositivePercentage xgetAmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            if (target == null) {
                target = (STPositivePercentage)this.get_default_attribute_value(CTAlphaModulateFixedEffectImpl.AMT$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0) != null;
        }
    }
    
    @Override
    public void setAmt(final Object amt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            }
            target.setObjectValue(amt);
        }
    }
    
    @Override
    public void xsetAmt(final STPositivePercentage amt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            if (target == null) {
                target = (STPositivePercentage)this.get_store().add_attribute_user(CTAlphaModulateFixedEffectImpl.AMT$0);
            }
            target.set(amt);
        }
    }
    
    @Override
    public void unsetAmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAlphaModulateFixedEffectImpl.AMT$0);
        }
    }
    
    static {
        AMT$0 = new QName("", "amt");
    }
}
