// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXmlDataType;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlColumnPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTXmlColumnPrImpl extends XmlComplexContentImpl implements CTXmlColumnPr
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName MAPID$2;
    private static final QName XPATH$4;
    private static final QName DENORMALIZED$6;
    private static final QName XMLDATATYPE$8;
    
    public CTXmlColumnPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTXmlColumnPrImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTXmlColumnPrImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTXmlColumnPrImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTXmlColumnPrImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTXmlColumnPrImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public long getMapId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMapId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            return target;
        }
    }
    
    @Override
    public void setMapId(final long mapId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            }
            target.setLongValue(mapId);
        }
    }
    
    @Override
    public void xsetMapId(final XmlUnsignedInt mapId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTXmlColumnPrImpl.MAPID$2);
            }
            target.set(mapId);
        }
    }
    
    @Override
    public String getXpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetXpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            return target;
        }
    }
    
    @Override
    public void setXpath(final String xpath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            }
            target.setStringValue(xpath);
        }
    }
    
    @Override
    public void xsetXpath(final STXstring xpath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTXmlColumnPrImpl.XPATH$4);
            }
            target.set(xpath);
        }
    }
    
    @Override
    public boolean getDenormalized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTXmlColumnPrImpl.DENORMALIZED$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDenormalized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTXmlColumnPrImpl.DENORMALIZED$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDenormalized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6) != null;
        }
    }
    
    @Override
    public void setDenormalized(final boolean denormalized) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            }
            target.setBooleanValue(denormalized);
        }
    }
    
    @Override
    public void xsetDenormalized(final XmlBoolean denormalized) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTXmlColumnPrImpl.DENORMALIZED$6);
            }
            target.set(denormalized);
        }
    }
    
    @Override
    public void unsetDenormalized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXmlColumnPrImpl.DENORMALIZED$6);
        }
    }
    
    @Override
    public String getXmlDataType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXmlDataType xgetXmlDataType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXmlDataType target = null;
            target = (STXmlDataType)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            return target;
        }
    }
    
    @Override
    public void setXmlDataType(final String xmlDataType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            }
            target.setStringValue(xmlDataType);
        }
    }
    
    @Override
    public void xsetXmlDataType(final STXmlDataType xmlDataType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXmlDataType target = null;
            target = (STXmlDataType)this.get_store().find_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            if (target == null) {
                target = (STXmlDataType)this.get_store().add_attribute_user(CTXmlColumnPrImpl.XMLDATATYPE$8);
            }
            target.set(xmlDataType);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        MAPID$2 = new QName("", "mapId");
        XPATH$4 = new QName("", "xpath");
        DENORMALIZED$6 = new QName("", "denormalized");
        XMLDATATYPE$8 = new QName("", "xmlDataType");
    }
}
