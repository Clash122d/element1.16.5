// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STPointMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STEighthPointMeasure;
import java.math.BigInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBorder;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBorderImpl extends XmlComplexContentImpl implements CTBorder
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName COLOR$2;
    private static final QName THEMECOLOR$4;
    private static final QName THEMETINT$6;
    private static final QName THEMESHADE$8;
    private static final QName SZ$10;
    private static final QName SPACE$12;
    private static final QName SHADOW$14;
    private static final QName FRAME$16;
    
    public CTBorderImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STBorder.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STBorder.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBorder xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorder target = null;
            target = (STBorder)this.get_store().find_attribute_user(CTBorderImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STBorder.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STBorder val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBorder target = null;
            target = (STBorder)this.get_store().find_attribute_user(CTBorderImpl.VAL$0);
            if (target == null) {
                target = (STBorder)this.get_store().add_attribute_user(CTBorderImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public Object getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.COLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBorderImpl.COLOR$2);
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
            target = (STHexColor)this.get_store().find_attribute_user(CTBorderImpl.COLOR$2);
            if (target == null) {
                target = (STHexColor)this.get_default_attribute_value(CTBorderImpl.COLOR$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.COLOR$2) != null;
        }
    }
    
    @Override
    public void setColor(final Object color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.COLOR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.COLOR$2);
            }
            target.setObjectValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STHexColor color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColor target = null;
            target = (STHexColor)this.get_store().find_attribute_user(CTBorderImpl.COLOR$2);
            if (target == null) {
                target = (STHexColor)this.get_store().add_attribute_user(CTBorderImpl.COLOR$2);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.COLOR$2);
        }
    }
    
    @Override
    public STThemeColor.Enum getThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMECOLOR$4);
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
            target = (STThemeColor)this.get_store().find_attribute_user(CTBorderImpl.THEMECOLOR$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.THEMECOLOR$4) != null;
        }
    }
    
    @Override
    public void setThemeColor(final STThemeColor.Enum themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMECOLOR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.THEMECOLOR$4);
            }
            target.setEnumValue(themeColor);
        }
    }
    
    @Override
    public void xsetThemeColor(final STThemeColor themeColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STThemeColor target = null;
            target = (STThemeColor)this.get_store().find_attribute_user(CTBorderImpl.THEMECOLOR$4);
            if (target == null) {
                target = (STThemeColor)this.get_store().add_attribute_user(CTBorderImpl.THEMECOLOR$4);
            }
            target.set(themeColor);
        }
    }
    
    @Override
    public void unsetThemeColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.THEMECOLOR$4);
        }
    }
    
    @Override
    public byte[] getThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMETINT$6);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBorderImpl.THEMETINT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.THEMETINT$6) != null;
        }
    }
    
    @Override
    public void setThemeTint(final byte[] themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMETINT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.THEMETINT$6);
            }
            target.setByteArrayValue(themeTint);
        }
    }
    
    @Override
    public void xsetThemeTint(final STUcharHexNumber themeTint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBorderImpl.THEMETINT$6);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTBorderImpl.THEMETINT$6);
            }
            target.set((XmlObject)themeTint);
        }
    }
    
    @Override
    public void unsetThemeTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.THEMETINT$6);
        }
    }
    
    @Override
    public byte[] getThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMESHADE$8);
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
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBorderImpl.THEMESHADE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.THEMESHADE$8) != null;
        }
    }
    
    @Override
    public void setThemeShade(final byte[] themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.THEMESHADE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.THEMESHADE$8);
            }
            target.setByteArrayValue(themeShade);
        }
    }
    
    @Override
    public void xsetThemeShade(final STUcharHexNumber themeShade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUcharHexNumber target = null;
            target = (STUcharHexNumber)this.get_store().find_attribute_user(CTBorderImpl.THEMESHADE$8);
            if (target == null) {
                target = (STUcharHexNumber)this.get_store().add_attribute_user(CTBorderImpl.THEMESHADE$8);
            }
            target.set((XmlObject)themeShade);
        }
    }
    
    @Override
    public void unsetThemeShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.THEMESHADE$8);
        }
    }
    
    @Override
    public BigInteger getSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SZ$10);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STEighthPointMeasure xgetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEighthPointMeasure target = null;
            target = (STEighthPointMeasure)this.get_store().find_attribute_user(CTBorderImpl.SZ$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.SZ$10) != null;
        }
    }
    
    @Override
    public void setSz(final BigInteger sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SZ$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.SZ$10);
            }
            target.setBigIntegerValue(sz);
        }
    }
    
    @Override
    public void xsetSz(final STEighthPointMeasure sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEighthPointMeasure target = null;
            target = (STEighthPointMeasure)this.get_store().find_attribute_user(CTBorderImpl.SZ$10);
            if (target == null) {
                target = (STEighthPointMeasure)this.get_store().add_attribute_user(CTBorderImpl.SZ$10);
            }
            target.set(sz);
        }
    }
    
    @Override
    public void unsetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.SZ$10);
        }
    }
    
    @Override
    public BigInteger getSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SPACE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBorderImpl.SPACE$12);
            }
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STPointMeasure xgetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPointMeasure target = null;
            target = (STPointMeasure)this.get_store().find_attribute_user(CTBorderImpl.SPACE$12);
            if (target == null) {
                target = (STPointMeasure)this.get_default_attribute_value(CTBorderImpl.SPACE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.SPACE$12) != null;
        }
    }
    
    @Override
    public void setSpace(final BigInteger space) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SPACE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.SPACE$12);
            }
            target.setBigIntegerValue(space);
        }
    }
    
    @Override
    public void xsetSpace(final STPointMeasure space) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPointMeasure target = null;
            target = (STPointMeasure)this.get_store().find_attribute_user(CTBorderImpl.SPACE$12);
            if (target == null) {
                target = (STPointMeasure)this.get_store().add_attribute_user(CTBorderImpl.SPACE$12);
            }
            target.set(space);
        }
    }
    
    @Override
    public void unsetSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.SPACE$12);
        }
    }
    
    @Override
    public Object getShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SHADOW$14);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTBorderImpl.SHADOW$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.SHADOW$14) != null;
        }
    }
    
    @Override
    public void setShadow(final Object shadow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.SHADOW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.SHADOW$14);
            }
            target.setObjectValue(shadow);
        }
    }
    
    @Override
    public void xsetShadow(final STOnOff shadow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTBorderImpl.SHADOW$14);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTBorderImpl.SHADOW$14);
            }
            target.set(shadow);
        }
    }
    
    @Override
    public void unsetShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.SHADOW$14);
        }
    }
    
    @Override
    public Object getFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.FRAME$16);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTBorderImpl.FRAME$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.FRAME$16) != null;
        }
    }
    
    @Override
    public void setFrame(final Object frame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.FRAME$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.FRAME$16);
            }
            target.setObjectValue(frame);
        }
    }
    
    @Override
    public void xsetFrame(final STOnOff frame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTBorderImpl.FRAME$16);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTBorderImpl.FRAME$16);
            }
            target.set(frame);
        }
    }
    
    @Override
    public void unsetFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.FRAME$16);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        COLOR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
        THEMECOLOR$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeColor");
        THEMETINT$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeTint");
        THEMESHADE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "themeShade");
        SZ$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sz");
        SPACE$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "space");
        SHADOW$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shadow");
        FRAME$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "frame");
    }
}
