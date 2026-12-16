// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STFldCharType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChangeNumbering;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFData;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFldChar;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFldCharImpl extends XmlComplexContentImpl implements CTFldChar
{
    private static final long serialVersionUID = 1L;
    private static final QName FLDDATA$0;
    private static final QName FFDATA$2;
    private static final QName NUMBERINGCHANGE$4;
    private static final QName FLDCHARTYPE$6;
    private static final QName FLDLOCK$8;
    private static final QName DIRTY$10;
    
    public CTFldCharImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTText getFldData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().find_element_user(CTFldCharImpl.FLDDATA$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFldData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFldCharImpl.FLDDATA$0) != 0;
        }
    }
    
    @Override
    public void setFldData(final CTText fldData) {
        this.generatedSetterHelperImpl(fldData, CTFldCharImpl.FLDDATA$0, 0, (short)1);
    }
    
    @Override
    public CTText addNewFldData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().add_element_user(CTFldCharImpl.FLDDATA$0);
            return target;
        }
    }
    
    @Override
    public void unsetFldData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFldCharImpl.FLDDATA$0, 0);
        }
    }
    
    @Override
    public CTFFData getFfData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFData target = null;
            target = (CTFFData)this.get_store().find_element_user(CTFldCharImpl.FFDATA$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFfData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFldCharImpl.FFDATA$2) != 0;
        }
    }
    
    @Override
    public void setFfData(final CTFFData ffData) {
        this.generatedSetterHelperImpl(ffData, CTFldCharImpl.FFDATA$2, 0, (short)1);
    }
    
    @Override
    public CTFFData addNewFfData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFFData target = null;
            target = (CTFFData)this.get_store().add_element_user(CTFldCharImpl.FFDATA$2);
            return target;
        }
    }
    
    @Override
    public void unsetFfData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFldCharImpl.FFDATA$2, 0);
        }
    }
    
    @Override
    public CTTrackChangeNumbering getNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangeNumbering target = null;
            target = (CTTrackChangeNumbering)this.get_store().find_element_user(CTFldCharImpl.NUMBERINGCHANGE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFldCharImpl.NUMBERINGCHANGE$4) != 0;
        }
    }
    
    @Override
    public void setNumberingChange(final CTTrackChangeNumbering numberingChange) {
        this.generatedSetterHelperImpl((XmlObject)numberingChange, CTFldCharImpl.NUMBERINGCHANGE$4, 0, (short)1);
    }
    
    @Override
    public CTTrackChangeNumbering addNewNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangeNumbering target = null;
            target = (CTTrackChangeNumbering)this.get_store().add_element_user(CTFldCharImpl.NUMBERINGCHANGE$4);
            return target;
        }
    }
    
    @Override
    public void unsetNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFldCharImpl.NUMBERINGCHANGE$4, 0);
        }
    }
    
    @Override
    public STFldCharType.Enum getFldCharType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            if (target == null) {
                return null;
            }
            return (STFldCharType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFldCharType xgetFldCharType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFldCharType target = null;
            target = (STFldCharType)this.get_store().find_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            return target;
        }
    }
    
    @Override
    public void setFldCharType(final STFldCharType.Enum fldCharType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            }
            target.setEnumValue(fldCharType);
        }
    }
    
    @Override
    public void xsetFldCharType(final STFldCharType fldCharType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFldCharType target = null;
            target = (STFldCharType)this.get_store().find_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            if (target == null) {
                target = (STFldCharType)this.get_store().add_attribute_user(CTFldCharImpl.FLDCHARTYPE$6);
            }
            target.set(fldCharType);
        }
    }
    
    @Override
    public Object getFldLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.FLDLOCK$8);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetFldLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFldCharImpl.FLDLOCK$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetFldLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFldCharImpl.FLDLOCK$8) != null;
        }
    }
    
    @Override
    public void setFldLock(final Object fldLock) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.FLDLOCK$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFldCharImpl.FLDLOCK$8);
            }
            target.setObjectValue(fldLock);
        }
    }
    
    @Override
    public void xsetFldLock(final STOnOff fldLock) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFldCharImpl.FLDLOCK$8);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTFldCharImpl.FLDLOCK$8);
            }
            target.set(fldLock);
        }
    }
    
    @Override
    public void unsetFldLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFldCharImpl.FLDLOCK$8);
        }
    }
    
    @Override
    public Object getDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.DIRTY$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFldCharImpl.DIRTY$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFldCharImpl.DIRTY$10) != null;
        }
    }
    
    @Override
    public void setDirty(final Object dirty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFldCharImpl.DIRTY$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFldCharImpl.DIRTY$10);
            }
            target.setObjectValue(dirty);
        }
    }
    
    @Override
    public void xsetDirty(final STOnOff dirty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTFldCharImpl.DIRTY$10);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTFldCharImpl.DIRTY$10);
            }
            target.set(dirty);
        }
    }
    
    @Override
    public void unsetDirty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFldCharImpl.DIRTY$10);
        }
    }
    
    static {
        FLDDATA$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldData");
        FFDATA$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ffData");
        NUMBERINGCHANGE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numberingChange");
        FLDCHARTYPE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldCharType");
        FLDLOCK$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldLock");
        DIRTY$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dirty");
    }
}
