// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStringImpl extends XmlComplexContentImpl implements CTString
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTStringImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStringImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTStringImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final String val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStringImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStringImpl.VAL$0);
            }
            target.setStringValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STString val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTStringImpl.VAL$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTStringImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
    }
}
