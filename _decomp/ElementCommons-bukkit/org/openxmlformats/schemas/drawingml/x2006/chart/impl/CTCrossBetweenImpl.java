// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.chart.STCrossBetween;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCrossBetween;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCrossBetweenImpl extends XmlComplexContentImpl implements CTCrossBetween
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTCrossBetweenImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STCrossBetween.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCrossBetweenImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STCrossBetween.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCrossBetween xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCrossBetween target = null;
            target = (STCrossBetween)this.get_store().find_attribute_user(CTCrossBetweenImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STCrossBetween.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCrossBetweenImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCrossBetweenImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STCrossBetween val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCrossBetween target = null;
            target = (STCrossBetween)this.get_store().find_attribute_user(CTCrossBetweenImpl.VAL$0);
            if (target == null) {
                target = (STCrossBetween)this.get_store().add_attribute_user(CTCrossBetweenImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
