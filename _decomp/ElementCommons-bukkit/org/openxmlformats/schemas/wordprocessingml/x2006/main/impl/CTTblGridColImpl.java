// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblGridCol;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblGridColImpl extends XmlComplexContentImpl implements CTTblGridCol
{
    private static final long serialVersionUID = 1L;
    private static final QName W$0;
    
    public CTTblGridColImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblGridColImpl.W$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTTblGridColImpl.W$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTblGridColImpl.W$0) != null;
        }
    }
    
    @Override
    public void setW(final Object w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTblGridColImpl.W$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTblGridColImpl.W$0);
            }
            target.setObjectValue(w);
        }
    }
    
    @Override
    public void xsetW(final STTwipsMeasure w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTTblGridColImpl.W$0);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTTblGridColImpl.W$0);
            }
            target.set(w);
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTblGridColImpl.W$0);
        }
    }
    
    static {
        W$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
    }
}
