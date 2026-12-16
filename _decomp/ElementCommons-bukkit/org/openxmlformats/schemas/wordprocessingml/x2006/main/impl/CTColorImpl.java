// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorImpl extends XmlComplexContentImpl implements CTColor
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName THEMECOLOR$2;
    private static final QName THEMETINT$4;
    private static final QName THEMESHADE$6;
    
    public CTColorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STHexColor xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTColorImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final Object val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.VAL$0);
            }
            target.setObjectValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STHexColor val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTColorImpl.VAL$0);
            if (target == null) {
                target = (STHexColor)this.get_store().add_attribute_user(CTColorImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public STThemeColor.Enum getThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMECOLOR$2);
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
            target = (STThemeColor)this.get_store().find_attribute_user(CTColorImpl.THEMECOLOR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.THEMECOLOR$2) != null;
        }
    }
    
    @Override
    public void setThemeColor(final STThemeColor.Enum themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMECOLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.THEMECOLOR$2);
            }
            target.setEnumValue(themeColor);
        }
    }
    
    @Override
    public void xsetThemeColor(final STThemeColor themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTColorImpl.THEMECOLOR$2);
            if (target == null) {
                target = (STThemeColor)this.get_store().add_attribute_user(CTColorImpl.THEMECOLOR$2);
            }
            target.set(themeColor);
        }
    }
    
    @Override
    public void unsetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.THEMECOLOR$2);
        }
    }
    
    @Override
    public byte[] getThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMETINT$4);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTColorImpl.THEMETINT$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.THEMETINT$4) != null;
        }
    }
    
    @Override
    public void setThemeTint(final byte[] themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMETINT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.THEMETINT$4);
            }
            target.setByteArrayValue(themeTint);
        }
    }
    
    @Override
    public void xsetThemeTint(final STUcharHexNumber themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTColorImpl.THEMETINT$4);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTColorImpl.THEMETINT$4);
            }
            target.set((XmlObject)themeTint);
        }
    }
    
    @Override
    public void unsetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.THEMETINT$4);
        }
    }
    
    @Override
    public byte[] getThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMESHADE$6);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTColorImpl.THEMESHADE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.THEMESHADE$6) != null;
        }
    }
    
    @Override
    public void setThemeShade(final byte[] themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEMESHADE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.THEMESHADE$6);
            }
            target.setByteArrayValue(themeShade);
        }
    }
    
    @Override
    public void xsetThemeShade(final STUcharHexNumber themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTColorImpl.THEMESHADE$6);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTColorImpl.THEMESHADE$6);
            }
            target.set((XmlObject)themeShade);
        }
    }
    
    @Override
    public void unsetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.THEMESHADE$6);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        THEMECOLOR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeColor");
        THEMETINT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeTint");
        THEMESHADE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeShade");
    }
}
