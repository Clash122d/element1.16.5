// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STPresetLineDashVal;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetLineDashProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPresetLineDashPropertiesImpl extends XmlComplexContentImpl implements CTPresetLineDashProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTPresetLineDashPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STPresetLineDashVal.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STPresetLineDashVal.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPresetLineDashVal xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPresetLineDashVal target = null;
            target = (STPresetLineDashVal)this.get_store().find_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final STPresetLineDashVal.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STPresetLineDashVal val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPresetLineDashVal target = null;
            target = (STPresetLineDashVal)this.get_store().find_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            if (target == null) {
                target = (STPresetLineDashVal)this.get_store().add_attribute_user(CTPresetLineDashPropertiesImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresetLineDashPropertiesImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
