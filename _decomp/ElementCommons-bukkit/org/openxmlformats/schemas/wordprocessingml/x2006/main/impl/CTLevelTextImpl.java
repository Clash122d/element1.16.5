// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLevelText;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLevelTextImpl extends XmlComplexContentImpl implements CTLevelText
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName NULL$2;
    
    public CTLevelTextImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLevelTextImpl.VAL$0);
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
            target = (STString)this.get_store().find_attribute_user(CTLevelTextImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLevelTextImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final String val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLevelTextImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLevelTextImpl.VAL$0);
            }
            target.setStringValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STString val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTLevelTextImpl.VAL$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTLevelTextImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLevelTextImpl.VAL$0);
        }
    }
    
    @Override
    public Object getNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLevelTextImpl.NULL$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLevelTextImpl.NULL$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLevelTextImpl.NULL$2) != null;
        }
    }
    
    @Override
    public void setNull(final Object xnull) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLevelTextImpl.NULL$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLevelTextImpl.NULL$2);
            }
            target.setObjectValue(xnull);
        }
    }
    
    @Override
    public void xsetNull(final STOnOff xnull) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLevelTextImpl.NULL$2);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLevelTextImpl.NULL$2);
            }
            target.set(xnull);
        }
    }
    
    @Override
    public void unsetNull() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLevelTextImpl.NULL$2);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        NULL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "null");
    }
}
