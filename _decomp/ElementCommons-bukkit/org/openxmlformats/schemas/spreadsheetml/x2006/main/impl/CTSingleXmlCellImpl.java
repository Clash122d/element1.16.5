// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlCellPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCell;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSingleXmlCellImpl extends XmlComplexContentImpl implements CTSingleXmlCell
{
    private static final long serialVersionUID = 1L;
    private static final QName XMLCELLPR$0;
    private static final QName EXTLST$2;
    private static final QName ID$4;
    private static final QName R$6;
    private static final QName CONNECTIONID$8;
    
    public CTSingleXmlCellImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTXmlCellPr getXmlCellPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlCellPr target = null;
            target = (CTXmlCellPr)this.get_store().find_element_user(CTSingleXmlCellImpl.XMLCELLPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setXmlCellPr(final CTXmlCellPr xmlCellPr) {
        this.generatedSetterHelperImpl(xmlCellPr, CTSingleXmlCellImpl.XMLCELLPR$0, 0, (short)1);
    }
    
    @Override
    public CTXmlCellPr addNewXmlCellPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXmlCellPr target = null;
            target = (CTXmlCellPr)this.get_store().add_element_user(CTSingleXmlCellImpl.XMLCELLPR$0);
            return target;
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSingleXmlCellImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTSingleXmlCellImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSingleXmlCellImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSingleXmlCellImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSingleXmlCellImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.ID$4);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSingleXmlCellImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSingleXmlCellImpl.ID$4);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSingleXmlCellImpl.ID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSingleXmlCellImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.R$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSingleXmlCellImpl.R$6);
            return target;
        }
    }
    
    @Override
    public void setR(final String r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.R$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSingleXmlCellImpl.R$6);
            }
            target.setStringValue(r);
        }
    }
    
    @Override
    public void xsetR(final STCellRef r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSingleXmlCellImpl.R$6);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTSingleXmlCellImpl.R$6);
            }
            target.set(r);
        }
    }
    
    @Override
    public long getConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            return target;
        }
    }
    
    @Override
    public void setConnectionId(final long connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            }
            target.setLongValue(connectionId);
        }
    }
    
    @Override
    public void xsetConnectionId(final XmlUnsignedInt connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSingleXmlCellImpl.CONNECTIONID$8);
            }
            target.set(connectionId);
        }
    }
    
    static {
        XMLCELLPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "xmlCellPr");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        ID$4 = new QName("", "id");
        R$6 = new QName("", "r");
        CONNECTIONID$8 = new QName("", "connectionId");
    }
}
