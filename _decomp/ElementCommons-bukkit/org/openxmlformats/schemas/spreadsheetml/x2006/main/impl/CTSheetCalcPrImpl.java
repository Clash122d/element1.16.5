// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetCalcPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetCalcPrImpl extends XmlComplexContentImpl implements CTSheetCalcPr
{
    private static final long serialVersionUID = 1L;
    private static final QName FULLCALCONLOAD$0;
    
    public CTSheetCalcPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0) != null;
        }
    }
    
    @Override
    public void setFullCalcOnLoad(final boolean fullCalcOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            }
            target.setBooleanValue(fullCalcOnLoad);
        }
    }
    
    @Override
    public void xsetFullCalcOnLoad(final XmlBoolean fullCalcOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
            }
            target.set(fullCalcOnLoad);
        }
    }
    
    @Override
    public void unsetFullCalcOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetCalcPrImpl.FULLCALCONLOAD$0);
        }
    }
    
    static {
        FULLCALCONLOAD$0 = new QName("", "fullCalcOnLoad");
    }
}
