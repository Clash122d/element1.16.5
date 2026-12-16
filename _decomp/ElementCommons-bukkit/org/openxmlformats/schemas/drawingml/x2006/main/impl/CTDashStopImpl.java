// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositivePercentage;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDashStop;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDashStopImpl extends XmlComplexContentImpl implements CTDashStop
{
    private static final long serialVersionUID = 1L;
    private static final QName D$0;
    private static final QName SP$2;
    
    public CTDashStopImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDashStopImpl.D$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositivePercentage xgetD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTDashStopImpl.D$0);
            return target;
        }
    }
    
    @Override
    public void setD(final Object d) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDashStopImpl.D$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDashStopImpl.D$0);
            }
            target.setObjectValue(d);
        }
    }
    
    @Override
    public void xsetD(final STPositivePercentage d) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTDashStopImpl.D$0);
            if (target == null) {
                target = (STPositivePercentage)this.get_store().add_attribute_user(CTDashStopImpl.D$0);
            }
            target.set(d);
        }
    }
    
    @Override
    public Object getSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDashStopImpl.SP$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPositivePercentage xgetSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTDashStopImpl.SP$2);
            return target;
        }
    }
    
    @Override
    public void setSp(final Object sp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDashStopImpl.SP$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDashStopImpl.SP$2);
            }
            target.setObjectValue(sp);
        }
    }
    
    @Override
    public void xsetSp(final STPositivePercentage sp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositivePercentage target = null;
            target = (STPositivePercentage)this.get_store().find_attribute_user(CTDashStopImpl.SP$2);
            if (target == null) {
                target = (STPositivePercentage)this.get_store().add_attribute_user(CTDashStopImpl.SP$2);
            }
            target.set(sp);
        }
    }
    
    static {
        D$0 = new QName("", "d");
        SP$2 = new QName("", "sp");
    }
}
