// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfvoType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCfvoImpl extends XmlComplexContentImpl implements CTCfvo
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName TYPE$2;
    private static final QName VAL$4;
    private static final QName GTE$6;
    
    public CTCfvoImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCfvoImpl.EXTLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCfvoImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCfvoImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCfvoImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCfvoImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public STCfvoType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.TYPE$2);
            if (target == null) {
                return null;
            }
            return (STCfvoType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCfvoType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCfvoType target = null;
            target = (STCfvoType)this.get_store().find_attribute_user(CTCfvoImpl.TYPE$2);
            return target;
        }
    }
    
    @Override
    public void setType(final STCfvoType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfvoImpl.TYPE$2);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STCfvoType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCfvoType target = null;
            target = (STCfvoType)this.get_store().find_attribute_user(CTCfvoImpl.TYPE$2);
            if (target == null) {
                target = (STCfvoType)this.get_store().add_attribute_user(CTCfvoImpl.TYPE$2);
            }
            target.set(type);
        }
    }
    
    @Override
    public String getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.VAL$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCfvoImpl.VAL$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfvoImpl.VAL$4) != null;
        }
    }
    
    @Override
    public void setVal(final String val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.VAL$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfvoImpl.VAL$4);
            }
            target.setStringValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STXstring val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTCfvoImpl.VAL$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTCfvoImpl.VAL$4);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfvoImpl.VAL$4);
        }
    }
    
    @Override
    public boolean getGte() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.GTE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCfvoImpl.GTE$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetGte() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfvoImpl.GTE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCfvoImpl.GTE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGte() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCfvoImpl.GTE$6) != null;
        }
    }
    
    @Override
    public void setGte(final boolean gte) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCfvoImpl.GTE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCfvoImpl.GTE$6);
            }
            target.setBooleanValue(gte);
        }
    }
    
    @Override
    public void xsetGte(final XmlBoolean gte) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCfvoImpl.GTE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCfvoImpl.GTE$6);
            }
            target.set(gte);
        }
    }
    
    @Override
    public void unsetGte() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCfvoImpl.GTE$6);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        TYPE$2 = new QName("", "type");
        VAL$4 = new QName("", "val");
        GTE$6 = new QName("", "gte");
    }
}
