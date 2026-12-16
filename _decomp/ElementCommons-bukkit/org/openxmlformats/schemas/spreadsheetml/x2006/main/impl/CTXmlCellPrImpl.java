// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlCellPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTXmlCellPrImpl extends XmlComplexContentImpl implements CTXmlCellPr
{
    private static final long serialVersionUID = 1L;
    private static final QName XMLPR$0;
    private static final QName EXTLST$2;
    private static final QName ID$4;
    private static final QName UNIQUENAME$6;
    
    public CTXmlCellPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTXmlPr getXmlPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlPr target = null;
            target = (CTXmlPr)this.get_store().find_element_user(CTXmlCellPrImpl.XMLPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setXmlPr(final CTXmlPr xmlPr) {
        this.generatedSetterHelperImpl(xmlPr, CTXmlCellPrImpl.XMLPR$0, 0, (short)1);
    }
    
    @Override
    public CTXmlPr addNewXmlPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlPr target = null;
            target = (CTXmlPr)this.get_store().add_element_user(CTXmlCellPrImpl.XMLPR$0);
            return target;
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTXmlCellPrImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTXmlCellPrImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTXmlCellPrImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTXmlCellPrImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTXmlCellPrImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlCellPrImpl.ID$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTXmlCellPrImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlCellPrImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlCellPrImpl.ID$4);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTXmlCellPrImpl.ID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTXmlCellPrImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6) != null;
        }
    }
    
    @Override
    public void setUniqueName(final String uniqueName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            }
            target.setStringValue(uniqueName);
        }
    }
    
    @Override
    public void xsetUniqueName(final STXstring uniqueName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTXmlCellPrImpl.UNIQUENAME$6);
            }
            target.set(uniqueName);
        }
    }
    
    @Override
    public void unsetUniqueName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXmlCellPrImpl.UNIQUENAME$6);
        }
    }
    
    static {
        XMLPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "xmlPr");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        ID$4 = new QName("", "id");
        UNIQUENAME$6 = new QName("", "uniqueName");
    }
}
