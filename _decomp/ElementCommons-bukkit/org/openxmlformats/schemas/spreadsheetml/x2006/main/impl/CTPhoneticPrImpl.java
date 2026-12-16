// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPhoneticAlignment;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPhoneticType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPhoneticPrImpl extends XmlComplexContentImpl implements CTPhoneticPr
{
    private static final long serialVersionUID = 1L;
    private static final QName FONTID$0;
    private static final QName TYPE$2;
    private static final QName ALIGNMENT$4;
    
    public CTPhoneticPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.FONTID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STFontId xgetFontId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontId target = null;
            target = (STFontId)this.get_store().find_attribute_user(CTPhoneticPrImpl.FONTID$0);
            return target;
        }
    }
    
    @Override
    public void setFontId(final long fontId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.FONTID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPhoneticPrImpl.FONTID$0);
            }
            target.setLongValue(fontId);
        }
    }
    
    @Override
    public void xsetFontId(final STFontId fontId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFontId target = null;
            target = (STFontId)this.get_store().find_attribute_user(CTPhoneticPrImpl.FONTID$0);
            if (target == null) {
                target = (STFontId)this.get_store().add_attribute_user(CTPhoneticPrImpl.FONTID$0);
            }
            target.set(fontId);
        }
    }
    
    @Override
    public STPhoneticType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPhoneticPrImpl.TYPE$2);
            }
            if (target == null) {
                return null;
            }
            return (STPhoneticType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPhoneticType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPhoneticType target = null;
            target = (STPhoneticType)this.get_store().find_attribute_user(CTPhoneticPrImpl.TYPE$2);
            if (target == null) {
                target = (STPhoneticType)this.get_default_attribute_value(CTPhoneticPrImpl.TYPE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPhoneticPrImpl.TYPE$2) != null;
        }
    }
    
    @Override
    public void setType(final STPhoneticType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPhoneticPrImpl.TYPE$2);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STPhoneticType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPhoneticType target = null;
            target = (STPhoneticType)this.get_store().find_attribute_user(CTPhoneticPrImpl.TYPE$2);
            if (target == null) {
                target = (STPhoneticType)this.get_store().add_attribute_user(CTPhoneticPrImpl.TYPE$2);
            }
            target.set((XmlObject)type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPhoneticPrImpl.TYPE$2);
        }
    }
    
    @Override
    public STPhoneticAlignment.Enum getAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPhoneticPrImpl.ALIGNMENT$4);
            }
            if (target == null) {
                return null;
            }
            return (STPhoneticAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPhoneticAlignment xgetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPhoneticAlignment target = null;
            target = (STPhoneticAlignment)this.get_store().find_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            if (target == null) {
                target = (STPhoneticAlignment)this.get_default_attribute_value(CTPhoneticPrImpl.ALIGNMENT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4) != null;
        }
    }
    
    @Override
    public void setAlignment(final STPhoneticAlignment.Enum alignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            }
            target.setEnumValue((StringEnumAbstractBase)alignment);
        }
    }
    
    @Override
    public void xsetAlignment(final STPhoneticAlignment alignment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPhoneticAlignment target = null;
            target = (STPhoneticAlignment)this.get_store().find_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            if (target == null) {
                target = (STPhoneticAlignment)this.get_store().add_attribute_user(CTPhoneticPrImpl.ALIGNMENT$4);
            }
            target.set((XmlObject)alignment);
        }
    }
    
    @Override
    public void unsetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPhoneticPrImpl.ALIGNMENT$4);
        }
    }
    
    static {
        FONTID$0 = new QName("", "fontId");
        TYPE$2 = new QName("", "type");
        ALIGNMENT$4 = new QName("", "alignment");
    }
}
