// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTControlList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomerDataList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGroupShape;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTBackground;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommonSlideDataImpl extends XmlComplexContentImpl implements CTCommonSlideData
{
    private static final long serialVersionUID = 1L;
    private static final QName BG$0;
    private static final QName SPTREE$2;
    private static final QName CUSTDATALST$4;
    private static final QName CONTROLS$6;
    private static final QName EXTLST$8;
    private static final QName NAME$10;
    
    public CTCommonSlideDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBackground getBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackground target = null;
            target = (CTBackground)this.get_store().find_element_user(CTCommonSlideDataImpl.BG$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommonSlideDataImpl.BG$0) != 0;
        }
    }
    
    @Override
    public void setBg(final CTBackground bg) {
        this.generatedSetterHelperImpl(bg, CTCommonSlideDataImpl.BG$0, 0, (short)1);
    }
    
    @Override
    public CTBackground addNewBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackground target = null;
            target = (CTBackground)this.get_store().add_element_user(CTCommonSlideDataImpl.BG$0);
            return target;
        }
    }
    
    @Override
    public void unsetBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommonSlideDataImpl.BG$0, 0);
        }
    }
    
    @Override
    public CTGroupShape getSpTree() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().find_element_user(CTCommonSlideDataImpl.SPTREE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpTree(final CTGroupShape spTree) {
        this.generatedSetterHelperImpl(spTree, CTCommonSlideDataImpl.SPTREE$2, 0, (short)1);
    }
    
    @Override
    public CTGroupShape addNewSpTree() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().add_element_user(CTCommonSlideDataImpl.SPTREE$2);
            return target;
        }
    }
    
    @Override
    public CTCustomerDataList getCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().find_element_user(CTCommonSlideDataImpl.CUSTDATALST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommonSlideDataImpl.CUSTDATALST$4) != 0;
        }
    }
    
    @Override
    public void setCustDataLst(final CTCustomerDataList custDataLst) {
        this.generatedSetterHelperImpl(custDataLst, CTCommonSlideDataImpl.CUSTDATALST$4, 0, (short)1);
    }
    
    @Override
    public CTCustomerDataList addNewCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().add_element_user(CTCommonSlideDataImpl.CUSTDATALST$4);
            return target;
        }
    }
    
    @Override
    public void unsetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommonSlideDataImpl.CUSTDATALST$4, 0);
        }
    }
    
    @Override
    public CTControlList getControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControlList target = null;
            target = (CTControlList)this.get_store().find_element_user(CTCommonSlideDataImpl.CONTROLS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommonSlideDataImpl.CONTROLS$6) != 0;
        }
    }
    
    @Override
    public void setControls(final CTControlList controls) {
        this.generatedSetterHelperImpl((XmlObject)controls, CTCommonSlideDataImpl.CONTROLS$6, 0, (short)1);
    }
    
    @Override
    public CTControlList addNewControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControlList target = null;
            target = (CTControlList)this.get_store().add_element_user(CTCommonSlideDataImpl.CONTROLS$6);
            return target;
        }
    }
    
    @Override
    public void unsetControls() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommonSlideDataImpl.CONTROLS$6, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCommonSlideDataImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTCommonSlideDataImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTCommonSlideDataImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCommonSlideDataImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommonSlideDataImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommonSlideDataImpl.NAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCommonSlideDataImpl.NAME$10);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTCommonSlideDataImpl.NAME$10);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTCommonSlideDataImpl.NAME$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCommonSlideDataImpl.NAME$10) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommonSlideDataImpl.NAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommonSlideDataImpl.NAME$10);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTCommonSlideDataImpl.NAME$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTCommonSlideDataImpl.NAME$10);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCommonSlideDataImpl.NAME$10);
        }
    }
    
    static {
        BG$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bg");
        SPTREE$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "spTree");
        CUSTDATALST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "custDataLst");
        CONTROLS$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "controls");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        NAME$10 = new QName("", "name");
    }
}
