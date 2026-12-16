// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STShd;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShdImpl extends XmlComplexContentImpl implements CTShd
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName COLOR$2;
    private static final QName THEMECOLOR$4;
    private static final QName THEMETINT$6;
    private static final QName THEMESHADE$8;
    private static final QName FILL$10;
    private static final QName THEMEFILL$12;
    private static final QName THEMEFILLTINT$14;
    private static final QName THEMEFILLSHADE$16;
    
    public CTShdImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STShd.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STShd.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STShd xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShd target = null;
            target = (STShd)this.get_store().find_attribute_user(CTShdImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STShd.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STShd val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShd target = null;
            target = (STShd)this.get_store().find_attribute_user(CTShdImpl.VAL$0);
            if (target == null) {
                target = (STShd)this.get_store().add_attribute_user(CTShdImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public Object getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.COLOR$2);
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
            target = (STHexColor)this.get_store().find_attribute_user(CTShdImpl.COLOR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.COLOR$2) != null;
        }
    }
    
    @Override
    public void setColor(final Object color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.COLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.COLOR$2);
            }
            target.setObjectValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STHexColor color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTShdImpl.COLOR$2);
            if (target == null) {
                target = (STHexColor)this.get_store().add_attribute_user(CTShdImpl.COLOR$2);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.COLOR$2);
        }
    }
    
    @Override
    public STThemeColor.Enum getThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMECOLOR$4);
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
            target = (STThemeColor)this.get_store().find_attribute_user(CTShdImpl.THEMECOLOR$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMECOLOR$4) != null;
        }
    }
    
    @Override
    public void setThemeColor(final STThemeColor.Enum themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMECOLOR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMECOLOR$4);
            }
            target.setEnumValue(themeColor);
        }
    }
    
    @Override
    public void xsetThemeColor(final STThemeColor themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTShdImpl.THEMECOLOR$4);
            if (target == null) {
                target = (STThemeColor)this.get_store().add_attribute_user(CTShdImpl.THEMECOLOR$4);
            }
            target.set(themeColor);
        }
    }
    
    @Override
    public void unsetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMECOLOR$4);
        }
    }
    
    @Override
    public byte[] getThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMETINT$6);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMETINT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMETINT$6) != null;
        }
    }
    
    @Override
    public void setThemeTint(final byte[] themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMETINT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMETINT$6);
            }
            target.setByteArrayValue(themeTint);
        }
    }
    
    @Override
    public void xsetThemeTint(final STUcharHexNumber themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMETINT$6);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTShdImpl.THEMETINT$6);
            }
            target.set((XmlObject)themeTint);
        }
    }
    
    @Override
    public void unsetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMETINT$6);
        }
    }
    
    @Override
    public byte[] getThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMESHADE$8);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMESHADE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMESHADE$8) != null;
        }
    }
    
    @Override
    public void setThemeShade(final byte[] themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMESHADE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMESHADE$8);
            }
            target.setByteArrayValue(themeShade);
        }
    }
    
    @Override
    public void xsetThemeShade(final STUcharHexNumber themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMESHADE$8);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTShdImpl.THEMESHADE$8);
            }
            target.set((XmlObject)themeShade);
        }
    }
    
    @Override
    public void unsetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMESHADE$8);
        }
    }
    
    @Override
    public Object getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.FILL$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STHexColor xgetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTShdImpl.FILL$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.FILL$10) != null;
        }
    }
    
    @Override
    public void setFill(final Object fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.FILL$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.FILL$10);
            }
            target.setObjectValue(fill);
        }
    }
    
    @Override
    public void xsetFill(final STHexColor fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTShdImpl.FILL$10);
            if (target == null) {
                target = (STHexColor)this.get_store().add_attribute_user(CTShdImpl.FILL$10);
            }
            target.set(fill);
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.FILL$10);
        }
    }
    
    @Override
    public STThemeColor.Enum getThemeFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILL$12);
            if (target == null) {
                return null;
            }
            return (STThemeColor.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STThemeColor xgetThemeFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTShdImpl.THEMEFILL$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMEFILL$12) != null;
        }
    }
    
    @Override
    public void setThemeFill(final STThemeColor.Enum themeFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILL$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMEFILL$12);
            }
            target.setEnumValue(themeFill);
        }
    }
    
    @Override
    public void xsetThemeFill(final STThemeColor themeFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTShdImpl.THEMEFILL$12);
            if (target == null) {
                target = (STThemeColor)this.get_store().add_attribute_user(CTShdImpl.THEMEFILL$12);
            }
            target.set(themeFill);
        }
    }
    
    @Override
    public void unsetThemeFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMEFILL$12);
        }
    }
    
    @Override
    public byte[] getThemeFillTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUcharHexNumber xgetThemeFillTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeFillTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMEFILLTINT$14) != null;
        }
    }
    
    @Override
    public void setThemeFillTint(final byte[] themeFillTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            }
            target.setByteArrayValue(themeFillTint);
        }
    }
    
    @Override
    public void xsetThemeFillTint(final STUcharHexNumber themeFillTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTShdImpl.THEMEFILLTINT$14);
            }
            target.set((XmlObject)themeFillTint);
        }
    }
    
    @Override
    public void unsetThemeFillTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMEFILLTINT$14);
        }
    }
    
    @Override
    public byte[] getThemeFillShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUcharHexNumber xgetThemeFillShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeFillShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShdImpl.THEMEFILLSHADE$16) != null;
        }
    }
    
    @Override
    public void setThemeFillShade(final byte[] themeFillShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            }
            target.setByteArrayValue(themeFillShade);
        }
    }
    
    @Override
    public void xsetThemeFillShade(final STUcharHexNumber themeFillShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTShdImpl.THEMEFILLSHADE$16);
            }
            target.set((XmlObject)themeFillShade);
        }
    }
    
    @Override
    public void unsetThemeFillShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShdImpl.THEMEFILLSHADE$16);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        COLOR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
        THEMECOLOR$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeColor");
        THEMETINT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeTint");
        THEMESHADE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeShade");
        FILL$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fill");
        THEMEFILL$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeFill");
        THEMEFILLTINT$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeFillTint");
        THEMEFILLSHADE$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeFillShade");
    }
}
