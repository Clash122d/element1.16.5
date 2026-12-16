// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBackground;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBackgroundImpl extends XmlComplexContentImpl implements CTBackground
{
    private static final long serialVersionUID = 1L;
    private static final QName DRAWING$0;
    private static final QName COLOR$2;
    private static final QName THEMECOLOR$4;
    private static final QName THEMETINT$6;
    private static final QName THEMESHADE$8;
    
    public CTBackgroundImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDrawing getDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTBackgroundImpl.DRAWING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundImpl.DRAWING$0) != 0;
        }
    }
    
    @Override
    public void setDrawing(final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTBackgroundImpl.DRAWING$0, 0, (short)1);
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTBackgroundImpl.DRAWING$0);
            return target;
        }
    }
    
    @Override
    public void unsetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundImpl.DRAWING$0, 0);
        }
    }
    
    @Override
    public Object getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.COLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBackgroundImpl.COLOR$2);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STHexColor xgetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTBackgroundImpl.COLOR$2);
            if (target == null) {
                target = (STHexColor)this.get_default_attribute_value(CTBackgroundImpl.COLOR$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundImpl.COLOR$2) != null;
        }
    }
    
    @Override
    public void setColor(final Object color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.COLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundImpl.COLOR$2);
            }
            target.setObjectValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STHexColor color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTBackgroundImpl.COLOR$2);
            if (target == null) {
                target = (STHexColor)this.get_store().add_attribute_user(CTBackgroundImpl.COLOR$2);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundImpl.COLOR$2);
        }
    }
    
    @Override
    public STThemeColor.Enum getThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            if (target == null) {
                return null;
            }
            return (STThemeColor.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STThemeColor xgetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundImpl.THEMECOLOR$4) != null;
        }
    }
    
    @Override
    public void setThemeColor(final STThemeColor.Enum themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            }
            target.setEnumValue(themeColor);
        }
    }
    
    @Override
    public void xsetThemeColor(final STThemeColor themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            if (target == null) {
                target = (STThemeColor)this.get_store().add_attribute_user(CTBackgroundImpl.THEMECOLOR$4);
            }
            target.set(themeColor);
        }
    }
    
    @Override
    public void unsetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundImpl.THEMECOLOR$4);
        }
    }
    
    @Override
    public byte[] getThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMETINT$6);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUcharHexNumber xgetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBackgroundImpl.THEMETINT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundImpl.THEMETINT$6) != null;
        }
    }
    
    @Override
    public void setThemeTint(final byte[] themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMETINT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundImpl.THEMETINT$6);
            }
            target.setByteArrayValue(themeTint);
        }
    }
    
    @Override
    public void xsetThemeTint(final STUcharHexNumber themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBackgroundImpl.THEMETINT$6);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTBackgroundImpl.THEMETINT$6);
            }
            target.set((XmlObject)themeTint);
        }
    }
    
    @Override
    public void unsetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundImpl.THEMETINT$6);
        }
    }
    
    @Override
    public byte[] getThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUcharHexNumber xgetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundImpl.THEMESHADE$8) != null;
        }
    }
    
    @Override
    public void setThemeShade(final byte[] themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            }
            target.setByteArrayValue(themeShade);
        }
    }
    
    @Override
    public void xsetThemeShade(final STUcharHexNumber themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTBackgroundImpl.THEMESHADE$8);
            }
            target.set((XmlObject)themeShade);
        }
    }
    
    @Override
    public void unsetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundImpl.THEMESHADE$8);
        }
    }
    
    static {
        DRAWING$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawing");
        COLOR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
        THEMECOLOR$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeColor");
        THEMETINT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeTint");
        THEMESHADE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeShade");
    }
}
