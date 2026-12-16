// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTF;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFImpl extends XmlComplexContentImpl implements CTF
{
    private static final long serialVersionUID = 1L;
    private static final QName EQN$0;
    
    public CTFImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getEqn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFImpl.EQN$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetEqn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFImpl.EQN$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetEqn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFImpl.EQN$0) != null;
        }
    }
    
    @Override
    public void setEqn(final String eqn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFImpl.EQN$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFImpl.EQN$0);
            }
            target.setStringValue(eqn);
        }
    }
    
    @Override
    public void xsetEqn(final XmlString eqn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFImpl.EQN$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFImpl.EQN$0);
            }
            target.set(eqn);
        }
    }
    
    @Override
    public void unsetEqn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFImpl.EQN$0);
        }
    }
    
    static {
        EQN$0 = new QName("", "eqn");
    }
}
