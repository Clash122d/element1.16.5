// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSolidColorFillPropertiesImpl extends XmlComplexContentImpl implements CTSolidColorFillProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName SCRGBCLR$0;
    private static final QName SRGBCLR$2;
    private static final QName HSLCLR$4;
    private static final QName SYSCLR$6;
    private static final QName SCHEMECLR$8;
    private static final QName PRSTCLR$10;
    
    public CTSolidColorFillPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTScRgbColor getScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.SCRGBCLR$0, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.SCRGBCLR$0) != 0;
        }
    }
    
    @Override
    public void setScrgbClr(final CTScRgbColor scrgbClr) {
        this.generatedSetterHelperImpl(scrgbClr, CTSolidColorFillPropertiesImpl.SCRGBCLR$0, 0, (short)1);
    }
    
    @Override
    public CTScRgbColor addNewScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.SCRGBCLR$0);
            return target;
        }
    }
    
    @Override
    public void unsetScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.SCRGBCLR$0, 0);
        }
    }
    
    @Override
    public CTSRgbColor getSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.SRGBCLR$2, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.SRGBCLR$2) != 0;
        }
    }
    
    @Override
    public void setSrgbClr(final CTSRgbColor srgbClr) {
        this.generatedSetterHelperImpl(srgbClr, CTSolidColorFillPropertiesImpl.SRGBCLR$2, 0, (short)1);
    }
    
    @Override
    public CTSRgbColor addNewSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.SRGBCLR$2);
            return target;
        }
    }
    
    @Override
    public void unsetSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.SRGBCLR$2, 0);
        }
    }
    
    @Override
    public CTHslColor getHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.HSLCLR$4, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.HSLCLR$4) != 0;
        }
    }
    
    @Override
    public void setHslClr(final CTHslColor hslClr) {
        this.generatedSetterHelperImpl(hslClr, CTSolidColorFillPropertiesImpl.HSLCLR$4, 0, (short)1);
    }
    
    @Override
    public CTHslColor addNewHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.HSLCLR$4);
            return target;
        }
    }
    
    @Override
    public void unsetHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.HSLCLR$4, 0);
        }
    }
    
    @Override
    public CTSystemColor getSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.SYSCLR$6, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.SYSCLR$6) != 0;
        }
    }
    
    @Override
    public void setSysClr(final CTSystemColor sysClr) {
        this.generatedSetterHelperImpl(sysClr, CTSolidColorFillPropertiesImpl.SYSCLR$6, 0, (short)1);
    }
    
    @Override
    public CTSystemColor addNewSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.SYSCLR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.SYSCLR$6, 0);
        }
    }
    
    @Override
    public CTSchemeColor getSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.SCHEMECLR$8, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.SCHEMECLR$8) != 0;
        }
    }
    
    @Override
    public void setSchemeClr(final CTSchemeColor schemeClr) {
        this.generatedSetterHelperImpl(schemeClr, CTSolidColorFillPropertiesImpl.SCHEMECLR$8, 0, (short)1);
    }
    
    @Override
    public CTSchemeColor addNewSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.SCHEMECLR$8);
            return target;
        }
    }
    
    @Override
    public void unsetSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.SCHEMECLR$8, 0);
        }
    }
    
    @Override
    public CTPresetColor getPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().find_element_user(CTSolidColorFillPropertiesImpl.PRSTCLR$10, 0);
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
            return this.get_store().count_elements(CTSolidColorFillPropertiesImpl.PRSTCLR$10) != 0;
        }
    }
    
    @Override
    public void setPrstClr(final CTPresetColor prstClr) {
        this.generatedSetterHelperImpl(prstClr, CTSolidColorFillPropertiesImpl.PRSTCLR$10, 0, (short)1);
    }
    
    @Override
    public CTPresetColor addNewPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().add_element_user(CTSolidColorFillPropertiesImpl.PRSTCLR$10);
            return target;
        }
    }
    
    @Override
    public void unsetPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSolidColorFillPropertiesImpl.PRSTCLR$10, 0);
        }
    }
    
    static {
        SCRGBCLR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scrgbClr");
        SRGBCLR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srgbClr");
        HSLCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hslClr");
        SYSCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sysClr");
        SCHEMECLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "schemeClr");
        PRSTCLR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstClr");
    }
}
