// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFitText;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFitTextImpl extends XmlComplexContentImpl implements CTFitText
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName ID$2;
    
    public CTFitTextImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFitTextImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTFitTextImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFitTextImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFitTextImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STTwipsMeasure val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTFitTextImpl.VAL$0);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTFitTextImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public BigInteger getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFitTextImpl.ID$2);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTFitTextImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFitTextImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final BigInteger id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFitTextImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFitTextImpl.ID$2);
            }
            target.setBigIntegerValue(id);
        }
    }
    
    @Override
    public void xsetId(final STDecimalNumber id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTFitTextImpl.ID$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTFitTextImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFitTextImpl.ID$2);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        ID$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
    }
}
