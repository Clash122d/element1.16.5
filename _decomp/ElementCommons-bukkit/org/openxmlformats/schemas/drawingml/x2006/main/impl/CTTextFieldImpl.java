// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextField;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextFieldImpl extends XmlComplexContentImpl implements CTTextField
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    private static final QName PPR$2;
    private static final QName T$4;
    private static final QName ID$6;
    private static final QName TYPE$8;
    
    public CTTextFieldImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextCharacterProperties getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().find_element_user(CTTextFieldImpl.RPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextFieldImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTTextCharacterProperties rPr) {
        this.generatedSetterHelperImpl(rPr, CTTextFieldImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextCharacterProperties addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().add_element_user(CTTextFieldImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextFieldImpl.RPR$0, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextFieldImpl.PPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextFieldImpl.PPR$2) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTTextParagraphProperties pPr) {
        this.generatedSetterHelperImpl(pPr, CTTextFieldImpl.PPR$2, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextFieldImpl.PPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextFieldImpl.PPR$2, 0);
        }
    }
    
    @Override
    public String getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTTextFieldImpl.T$4, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTTextFieldImpl.T$4, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextFieldImpl.T$4) != 0;
        }
    }
    
    @Override
    public void setT(final String t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTTextFieldImpl.T$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTTextFieldImpl.T$4);
            }
            target.setStringValue(t);
        }
    }
    
    @Override
    public void xsetT(final XmlString t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTTextFieldImpl.T$4, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTTextFieldImpl.T$4);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextFieldImpl.T$4, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFieldImpl.ID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTextFieldImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFieldImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFieldImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STGuid id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTextFieldImpl.ID$6);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTTextFieldImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFieldImpl.TYPE$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextFieldImpl.TYPE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextFieldImpl.TYPE$8) != null;
        }
    }
    
    @Override
    public void setType(final String type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFieldImpl.TYPE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFieldImpl.TYPE$8);
            }
            target.setStringValue(type);
        }
    }
    
    @Override
    public void xsetType(final XmlString type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextFieldImpl.TYPE$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextFieldImpl.TYPE$8);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextFieldImpl.TYPE$8);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "rPr");
        PPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pPr");
        T$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "t");
        ID$6 = new QName("", "id");
        TYPE$8 = new QName("", "type");
    }
}
