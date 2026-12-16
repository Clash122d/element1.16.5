// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STEdGrp;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPermStart;

public class CTPermStartImpl extends CTPermImpl implements CTPermStart
{
    private static final long serialVersionUID = 1L;
    private static final QName EDGRP$0;
    private static final QName ED$2;
    private static final QName COLFIRST$4;
    private static final QName COLLAST$6;
    
    public CTPermStartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STEdGrp.Enum getEdGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.EDGRP$0);
            if (target == null) {
                return null;
            }
            return (STEdGrp.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STEdGrp xgetEdGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEdGrp target = null;
            target = (STEdGrp)this.get_store().find_attribute_user(CTPermStartImpl.EDGRP$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetEdGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPermStartImpl.EDGRP$0) != null;
        }
    }
    
    @Override
    public void setEdGrp(final STEdGrp.Enum edGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.EDGRP$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermStartImpl.EDGRP$0);
            }
            target.setEnumValue((StringEnumAbstractBase)edGrp);
        }
    }
    
    @Override
    public void xsetEdGrp(final STEdGrp edGrp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEdGrp target = null;
            target = (STEdGrp)this.get_store().find_attribute_user(CTPermStartImpl.EDGRP$0);
            if (target == null) {
                target = (STEdGrp)this.get_store().add_attribute_user(CTPermStartImpl.EDGRP$0);
            }
            target.set((XmlObject)edGrp);
        }
    }
    
    @Override
    public void unsetEdGrp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPermStartImpl.EDGRP$0);
        }
    }
    
    @Override
    public String getEd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.ED$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetEd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTPermStartImpl.ED$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetEd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPermStartImpl.ED$2) != null;
        }
    }
    
    @Override
    public void setEd(final String ed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.ED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermStartImpl.ED$2);
            }
            target.setStringValue(ed);
        }
    }
    
    @Override
    public void xsetEd(final STString ed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTPermStartImpl.ED$2);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTPermStartImpl.ED$2);
            }
            target.set(ed);
        }
    }
    
    @Override
    public void unsetEd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPermStartImpl.ED$2);
        }
    }
    
    @Override
    public BigInteger getColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.COLFIRST$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTPermStartImpl.COLFIRST$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPermStartImpl.COLFIRST$4) != null;
        }
    }
    
    @Override
    public void setColFirst(final BigInteger colFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.COLFIRST$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermStartImpl.COLFIRST$4);
            }
            target.setBigIntegerValue(colFirst);
        }
    }
    
    @Override
    public void xsetColFirst(final STDecimalNumber colFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTPermStartImpl.COLFIRST$4);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTPermStartImpl.COLFIRST$4);
            }
            target.set(colFirst);
        }
    }
    
    @Override
    public void unsetColFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPermStartImpl.COLFIRST$4);
        }
    }
    
    @Override
    public BigInteger getColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.COLLAST$6);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTPermStartImpl.COLLAST$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPermStartImpl.COLLAST$6) != null;
        }
    }
    
    @Override
    public void setColLast(final BigInteger colLast) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermStartImpl.COLLAST$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermStartImpl.COLLAST$6);
            }
            target.setBigIntegerValue(colLast);
        }
    }
    
    @Override
    public void xsetColLast(final STDecimalNumber colLast) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTPermStartImpl.COLLAST$6);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTPermStartImpl.COLLAST$6);
            }
            target.set(colLast);
        }
    }
    
    @Override
    public void unsetColLast() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPermStartImpl.COLLAST$6);
        }
    }
    
    static {
        EDGRP$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "edGrp");
        ED$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ed");
        COLFIRST$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "colFirst");
        COLLAST$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "colLast");
    }
}
