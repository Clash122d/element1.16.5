// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnEdnRef;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFtnEdnRefImpl extends XmlComplexContentImpl implements CTFtnEdnRef
{
    private static final long serialVersionUID = 1L;
    private static final QName CUSTOMMARKFOLLOWS$0;
    private static final QName ID$2;
    
    public CTFtnEdnRefImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getCustomMarkFollows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetCustomMarkFollows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomMarkFollows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0) != null;
        }
    }
    
    @Override
    public void setCustomMarkFollows(final Object customMarkFollows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            }
            target.setObjectValue(customMarkFollows);
        }
    }
    
    @Override
    public void xsetCustomMarkFollows(final STOnOff customMarkFollows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
            }
            target.set(customMarkFollows);
        }
    }
    
    @Override
    public void unsetCustomMarkFollows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFtnEdnRefImpl.CUSTOMMARKFOLLOWS$0);
        }
    }
    
    @Override
    public BigInteger getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFtnEdnRefImpl.ID$2);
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
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTFtnEdnRefImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setId(final BigInteger id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFtnEdnRefImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFtnEdnRefImpl.ID$2);
            }
            target.setBigIntegerValue(id);
        }
    }
    
    @Override
    public void xsetId(final STDecimalNumber id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTFtnEdnRefImpl.ID$2);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTFtnEdnRefImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    static {
        CUSTOMMARKFOLLOWS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "customMarkFollows");
        ID$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
    }
}
