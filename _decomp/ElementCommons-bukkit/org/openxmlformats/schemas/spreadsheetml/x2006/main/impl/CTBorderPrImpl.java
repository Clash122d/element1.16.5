// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STBorderStyle;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorderPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBorderPrImpl extends XmlComplexContentImpl implements CTBorderPr
{
    private static final long serialVersionUID = 1L;
    private static final QName COLOR$0;
    private static final QName STYLE$2;
    
    public CTBorderPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTColor getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTBorderPrImpl.COLOR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderPrImpl.COLOR$0) != 0;
        }
    }
    
    @Override
    public void setColor(final CTColor color) {
        this.generatedSetterHelperImpl(color, CTBorderPrImpl.COLOR$0, 0, (short)1);
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTBorderPrImpl.COLOR$0);
            return target;
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderPrImpl.COLOR$0, 0);
        }
    }
    
    @Override
    public STBorderStyle.Enum getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderPrImpl.STYLE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBorderPrImpl.STYLE$2);
            }
            if (target == null) {
                return null;
            }
            return (STBorderStyle.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBorderStyle xgetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorderStyle target = null;
            target = (STBorderStyle)this.get_store().find_attribute_user(CTBorderPrImpl.STYLE$2);
            if (target == null) {
                target = (STBorderStyle)this.get_default_attribute_value(CTBorderPrImpl.STYLE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderPrImpl.STYLE$2) != null;
        }
    }
    
    @Override
    public void setStyle(final STBorderStyle.Enum style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderPrImpl.STYLE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderPrImpl.STYLE$2);
            }
            target.setEnumValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final STBorderStyle style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorderStyle target = null;
            target = (STBorderStyle)this.get_store().find_attribute_user(CTBorderPrImpl.STYLE$2);
            if (target == null) {
                target = (STBorderStyle)this.get_store().add_attribute_user(CTBorderPrImpl.STYLE$2);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderPrImpl.STYLE$2);
        }
    }
    
    static {
        COLOR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "color");
        STYLE$2 = new QName("", "style");
    }
}
