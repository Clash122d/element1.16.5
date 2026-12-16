// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import com.microsoft.schemas.office.office.STInsetMode;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTxbxContent;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTTextbox;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextboxImpl extends XmlComplexContentImpl implements CTTextbox
{
    private static final long serialVersionUID = 1L;
    private static final QName TXBXCONTENT$0;
    private static final QName ID$2;
    private static final QName STYLE$4;
    private static final QName INSET$6;
    private static final QName SINGLECLICK$8;
    private static final QName INSETMODE$10;
    
    public CTTextboxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTxbxContent getTxbxContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTxbxContent target = null;
            target = (CTTxbxContent)this.get_store().find_element_user(CTTextboxImpl.TXBXCONTENT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxbxContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextboxImpl.TXBXCONTENT$0) != 0;
        }
    }
    
    @Override
    public void setTxbxContent(final CTTxbxContent txbxContent) {
        this.generatedSetterHelperImpl(txbxContent, CTTextboxImpl.TXBXCONTENT$0, 0, (short)1);
    }
    
    @Override
    public CTTxbxContent addNewTxbxContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTxbxContent target = null;
            target = (CTTxbxContent)this.get_store().add_element_user(CTTextboxImpl.TXBXCONTENT$0);
            return target;
        }
    }
    
    @Override
    public void unsetTxbxContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextboxImpl.TXBXCONTENT$0, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.ID$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextboxImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextboxImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.ID$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextboxImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextboxImpl.ID$2);
        }
    }
    
    @Override
    public String getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.STYLE$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.STYLE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextboxImpl.STYLE$4) != null;
        }
    }
    
    @Override
    public void setStyle(final String style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.STYLE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextboxImpl.STYLE$4);
            }
            target.setStringValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlString style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.STYLE$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextboxImpl.STYLE$4);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextboxImpl.STYLE$4);
        }
    }
    
    @Override
    public String getInset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.INSET$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetInset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.INSET$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetInset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextboxImpl.INSET$6) != null;
        }
    }
    
    @Override
    public void setInset(final String inset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.INSET$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextboxImpl.INSET$6);
            }
            target.setStringValue(inset);
        }
    }
    
    @Override
    public void xsetInset(final XmlString inset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextboxImpl.INSET$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextboxImpl.INSET$6);
            }
            target.set(inset);
        }
    }
    
    @Override
    public void unsetInset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextboxImpl.INSET$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getSingleclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetSingleclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetSingleclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextboxImpl.SINGLECLICK$8) != null;
        }
    }
    
    @Override
    public void setSingleclick(final STTrueFalse.Enum singleclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            }
            target.setEnumValue(singleclick);
        }
    }
    
    @Override
    public void xsetSingleclick(final STTrueFalse singleclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextboxImpl.SINGLECLICK$8);
            }
            target.set(singleclick);
        }
    }
    
    @Override
    public void unsetSingleclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextboxImpl.SINGLECLICK$8);
        }
    }
    
    @Override
    public STInsetMode.Enum getInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.INSETMODE$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextboxImpl.INSETMODE$10);
            }
            if (target == null) {
                return null;
            }
            return (STInsetMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STInsetMode xgetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTTextboxImpl.INSETMODE$10);
            if (target == null) {
                target = (STInsetMode)this.get_default_attribute_value(CTTextboxImpl.INSETMODE$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextboxImpl.INSETMODE$10) != null;
        }
    }
    
    @Override
    public void setInsetmode(final STInsetMode.Enum insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextboxImpl.INSETMODE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextboxImpl.INSETMODE$10);
            }
            target.setEnumValue(insetmode);
        }
    }
    
    @Override
    public void xsetInsetmode(final STInsetMode insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTTextboxImpl.INSETMODE$10);
            if (target == null) {
                target = (STInsetMode)this.get_store().add_attribute_user(CTTextboxImpl.INSETMODE$10);
            }
            target.set(insetmode);
        }
    }
    
    @Override
    public void unsetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextboxImpl.INSETMODE$10);
        }
    }
    
    static {
        TXBXCONTENT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "txbxContent");
        ID$2 = new QName("", "id");
        STYLE$4 = new QName("", "style");
        INSET$6 = new QName("", "inset");
        SINGLECLICK$8 = new QName("urn:schemas-microsoft-com:office:office", "singleclick");
        INSETMODE$10 = new QName("urn:schemas-microsoft-com:office:office", "insetmode");
    }
}
