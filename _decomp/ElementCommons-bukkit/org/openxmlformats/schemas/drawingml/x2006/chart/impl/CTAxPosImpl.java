// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.chart.STAxPos;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxPos;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAxPosImpl extends XmlComplexContentImpl implements CTAxPos
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTAxPosImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STAxPos.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAxPosImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STAxPos.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STAxPos xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxPos target = null;
            target = (STAxPos)this.get_store().find_attribute_user(CTAxPosImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STAxPos.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAxPosImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAxPosImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STAxPos val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAxPos target = null;
            target = (STAxPos)this.get_store().find_attribute_user(CTAxPosImpl.VAL$0);
            if (target == null) {
                target = (STAxPos)this.get_store().add_attribute_user(CTAxPosImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
