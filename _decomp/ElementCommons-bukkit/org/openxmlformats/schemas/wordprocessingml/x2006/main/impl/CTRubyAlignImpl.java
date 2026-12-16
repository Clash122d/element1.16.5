// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STRubyAlign;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyAlign;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRubyAlignImpl extends XmlComplexContentImpl implements CTRubyAlign
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTRubyAlignImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STRubyAlign.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRubyAlignImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STRubyAlign.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STRubyAlign xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRubyAlign target = null;
            target = (STRubyAlign)this.get_store().find_attribute_user(CTRubyAlignImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STRubyAlign.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRubyAlignImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRubyAlignImpl.VAL$0);
            }
            target.setEnumValue((StringEnumAbstractBase)val);
        }
    }
    
    @Override
    public void xsetVal(final STRubyAlign val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRubyAlign target = null;
            target = (STRubyAlign)this.get_store().find_attribute_user(CTRubyAlignImpl.VAL$0);
            if (target == null) {
                target = (STRubyAlign)this.get_store().add_attribute_user(CTRubyAlignImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
