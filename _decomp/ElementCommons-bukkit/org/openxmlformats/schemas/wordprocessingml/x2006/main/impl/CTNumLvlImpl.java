// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumLvl;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumLvlImpl extends XmlComplexContentImpl implements CTNumLvl
{
    private static final long serialVersionUID = 1L;
    private static final QName STARTOVERRIDE$0;
    private static final QName LVL$2;
    private static final QName ILVL$4;
    
    public CTNumLvlImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDecimalNumber getStartOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTNumLvlImpl.STARTOVERRIDE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStartOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumLvlImpl.STARTOVERRIDE$0) != 0;
        }
    }
    
    @Override
    public void setStartOverride(final CTDecimalNumber startOverride) {
        this.generatedSetterHelperImpl(startOverride, CTNumLvlImpl.STARTOVERRIDE$0, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewStartOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTNumLvlImpl.STARTOVERRIDE$0);
            return target;
        }
    }
    
    @Override
    public void unsetStartOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumLvlImpl.STARTOVERRIDE$0, 0);
        }
    }
    
    @Override
    public CTLvl getLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvl target = null;
            target = (CTLvl)this.get_store().find_element_user(CTNumLvlImpl.LVL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumLvlImpl.LVL$2) != 0;
        }
    }
    
    @Override
    public void setLvl(final CTLvl lvl) {
        this.generatedSetterHelperImpl(lvl, CTNumLvlImpl.LVL$2, 0, (short)1);
    }
    
    @Override
    public CTLvl addNewLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvl target = null;
            target = (CTLvl)this.get_store().add_element_user(CTNumLvlImpl.LVL$2);
            return target;
        }
    }
    
    @Override
    public void unsetLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumLvlImpl.LVL$2, 0);
        }
    }
    
    @Override
    public BigInteger getIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumLvlImpl.ILVL$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTNumLvlImpl.ILVL$4);
            return target;
        }
    }
    
    @Override
    public void setIlvl(final BigInteger ilvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumLvlImpl.ILVL$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumLvlImpl.ILVL$4);
            }
            target.setBigIntegerValue(ilvl);
        }
    }
    
    @Override
    public void xsetIlvl(final STDecimalNumber ilvl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTNumLvlImpl.ILVL$4);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTNumLvlImpl.ILVL$4);
            }
            target.set(ilvl);
        }
    }
    
    static {
        STARTOVERRIDE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "startOverride");
        LVL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvl");
        ILVL$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ilvl");
    }
}
