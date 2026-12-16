// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STVerticalAlignRun;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVerticalAlignFontPropertyImpl extends XmlComplexContentImpl implements CTVerticalAlignFontProperty
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTVerticalAlignFontPropertyImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STVerticalAlignRun.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STVerticalAlignRun.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STVerticalAlignRun xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalAlignRun target = null;
            target = (STVerticalAlignRun)this.get_store().find_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STVerticalAlignRun.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STVerticalAlignRun val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalAlignRun target = null;
            target = (STVerticalAlignRun)this.get_store().find_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            if (target == null) {
                target = (STVerticalAlignRun)this.get_store().add_attribute_user(CTVerticalAlignFontPropertyImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
