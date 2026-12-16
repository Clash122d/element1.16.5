// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STOnOffStyleType;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontReference;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleTextStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleTextStyleImpl extends XmlComplexContentImpl implements CTTableStyleTextStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName FONT$0;
    private static final QName FONTREF$2;
    private static final QName SCRGBCLR$4;
    private static final QName SRGBCLR$6;
    private static final QName HSLCLR$8;
    private static final QName SYSCLR$10;
    private static final QName SCHEMECLR$12;
    private static final QName PRSTCLR$14;
    private static final QName EXTLST$16;
    private static final QName B$18;
    private static final QName I$20;
    
    public CTTableStyleTextStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFontCollection getFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().find_element_user(CTTableStyleTextStyleImpl.FONT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.FONT$0) != 0;
        }
    }
    
    @Override
    public void setFont(final CTFontCollection font) {
        this.generatedSetterHelperImpl(font, CTTableStyleTextStyleImpl.FONT$0, 0, (short)1);
    }
    
    @Override
    public CTFontCollection addNewFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().add_element_user(CTTableStyleTextStyleImpl.FONT$0);
            return target;
        }
    }
    
    @Override
    public void unsetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.FONT$0, 0);
        }
    }
    
    @Override
    public CTFontReference getFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontReference target = null;
            target = (CTFontReference)this.get_store().find_element_user(CTTableStyleTextStyleImpl.FONTREF$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.FONTREF$2) != 0;
        }
    }
    
    @Override
    public void setFontRef(final CTFontReference fontRef) {
        this.generatedSetterHelperImpl(fontRef, CTTableStyleTextStyleImpl.FONTREF$2, 0, (short)1);
    }
    
    @Override
    public CTFontReference addNewFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontReference target = null;
            target = (CTFontReference)this.get_store().add_element_user(CTTableStyleTextStyleImpl.FONTREF$2);
            return target;
        }
    }
    
    @Override
    public void unsetFontRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.FONTREF$2, 0);
        }
    }
    
    @Override
    public CTScRgbColor getScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.SCRGBCLR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.SCRGBCLR$4) != 0;
        }
    }
    
    @Override
    public void setScrgbClr(final CTScRgbColor scrgbClr) {
        this.generatedSetterHelperImpl(scrgbClr, CTTableStyleTextStyleImpl.SCRGBCLR$4, 0, (short)1);
    }
    
    @Override
    public CTScRgbColor addNewScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.SCRGBCLR$4);
            return target;
        }
    }
    
    @Override
    public void unsetScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.SCRGBCLR$4, 0);
        }
    }
    
    @Override
    public CTSRgbColor getSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.SRGBCLR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.SRGBCLR$6) != 0;
        }
    }
    
    @Override
    public void setSrgbClr(final CTSRgbColor srgbClr) {
        this.generatedSetterHelperImpl(srgbClr, CTTableStyleTextStyleImpl.SRGBCLR$6, 0, (short)1);
    }
    
    @Override
    public CTSRgbColor addNewSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.SRGBCLR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.SRGBCLR$6, 0);
        }
    }
    
    @Override
    public CTHslColor getHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.HSLCLR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.HSLCLR$8) != 0;
        }
    }
    
    @Override
    public void setHslClr(final CTHslColor hslClr) {
        this.generatedSetterHelperImpl(hslClr, CTTableStyleTextStyleImpl.HSLCLR$8, 0, (short)1);
    }
    
    @Override
    public CTHslColor addNewHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.HSLCLR$8);
            return target;
        }
    }
    
    @Override
    public void unsetHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.HSLCLR$8, 0);
        }
    }
    
    @Override
    public CTSystemColor getSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.SYSCLR$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.SYSCLR$10) != 0;
        }
    }
    
    @Override
    public void setSysClr(final CTSystemColor sysClr) {
        this.generatedSetterHelperImpl(sysClr, CTTableStyleTextStyleImpl.SYSCLR$10, 0, (short)1);
    }
    
    @Override
    public CTSystemColor addNewSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.SYSCLR$10);
            return target;
        }
    }
    
    @Override
    public void unsetSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.SYSCLR$10, 0);
        }
    }
    
    @Override
    public CTSchemeColor getSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.SCHEMECLR$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.SCHEMECLR$12) != 0;
        }
    }
    
    @Override
    public void setSchemeClr(final CTSchemeColor schemeClr) {
        this.generatedSetterHelperImpl(schemeClr, CTTableStyleTextStyleImpl.SCHEMECLR$12, 0, (short)1);
    }
    
    @Override
    public CTSchemeColor addNewSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.SCHEMECLR$12);
            return target;
        }
    }
    
    @Override
    public void unsetSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.SCHEMECLR$12, 0);
        }
    }
    
    @Override
    public CTPresetColor getPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().find_element_user(CTTableStyleTextStyleImpl.PRSTCLR$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.PRSTCLR$14) != 0;
        }
    }
    
    @Override
    public void setPrstClr(final CTPresetColor prstClr) {
        this.generatedSetterHelperImpl(prstClr, CTTableStyleTextStyleImpl.PRSTCLR$14, 0, (short)1);
    }
    
    @Override
    public CTPresetColor addNewPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().add_element_user(CTTableStyleTextStyleImpl.PRSTCLR$14);
            return target;
        }
    }
    
    @Override
    public void unsetPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.PRSTCLR$14, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableStyleTextStyleImpl.EXTLST$16, 0);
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
            return this.get_store().count_elements(CTTableStyleTextStyleImpl.EXTLST$16) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableStyleTextStyleImpl.EXTLST$16, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableStyleTextStyleImpl.EXTLST$16);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleTextStyleImpl.EXTLST$16, 0);
        }
    }
    
    @Override
    public STOnOffStyleType.Enum getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.B$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableStyleTextStyleImpl.B$18);
            }
            if (target == null) {
                return null;
            }
            return (STOnOffStyleType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STOnOffStyleType xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOffStyleType target = null;
            target = (STOnOffStyleType)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.B$18);
            if (target == null) {
                target = (STOnOffStyleType)this.get_default_attribute_value(CTTableStyleTextStyleImpl.B$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.B$18) != null;
        }
    }
    
    @Override
    public void setB(final STOnOffStyleType.Enum b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.B$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleTextStyleImpl.B$18);
            }
            target.setEnumValue(b);
        }
    }
    
    @Override
    public void xsetB(final STOnOffStyleType b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOffStyleType target = null;
            target = (STOnOffStyleType)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.B$18);
            if (target == null) {
                target = (STOnOffStyleType)this.get_store().add_attribute_user(CTTableStyleTextStyleImpl.B$18);
            }
            target.set(b);
        }
    }
    
    @Override
    public void unsetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleTextStyleImpl.B$18);
        }
    }
    
    @Override
    public STOnOffStyleType.Enum getI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.I$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableStyleTextStyleImpl.I$20);
            }
            if (target == null) {
                return null;
            }
            return (STOnOffStyleType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STOnOffStyleType xgetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOffStyleType target = null;
            target = (STOnOffStyleType)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.I$20);
            if (target == null) {
                target = (STOnOffStyleType)this.get_default_attribute_value(CTTableStyleTextStyleImpl.I$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.I$20) != null;
        }
    }
    
    @Override
    public void setI(final STOnOffStyleType.Enum iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.I$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleTextStyleImpl.I$20);
            }
            target.setEnumValue(iValue);
        }
    }
    
    @Override
    public void xsetI(final STOnOffStyleType iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOffStyleType target = null;
            target = (STOnOffStyleType)this.get_store().find_attribute_user(CTTableStyleTextStyleImpl.I$20);
            if (target == null) {
                target = (STOnOffStyleType)this.get_store().add_attribute_user(CTTableStyleTextStyleImpl.I$20);
            }
            target.set(iValue);
        }
    }
    
    @Override
    public void unsetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleTextStyleImpl.I$20);
        }
    }
    
    static {
        FONT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "font");
        FONTREF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fontRef");
        SCRGBCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scrgbClr");
        SRGBCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srgbClr");
        HSLCLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hslClr");
        SYSCLR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sysClr");
        SCHEMECLR$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "schemeClr");
        PRSTCLR$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstClr");
        EXTLST$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        B$18 = new QName("", "b");
        I$20 = new QName("", "i");
    }
}
