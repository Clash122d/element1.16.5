// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMarkup;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMarkupImpl extends XmlComplexContentImpl implements CTMarkup
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    
    public CTMarkupImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public BigInteger getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMarkupImpl.ID$0);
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
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTMarkupImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setId(final BigInteger id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMarkupImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMarkupImpl.ID$0);
            }
            target.setBigIntegerValue(id);
        }
    }
    
    @Override
    public void xsetId(final STDecimalNumber id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTMarkupImpl.ID$0);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTMarkupImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    static {
        ID$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
    }
}
