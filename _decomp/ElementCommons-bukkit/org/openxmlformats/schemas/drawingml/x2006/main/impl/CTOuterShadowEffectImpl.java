// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STRectAlignment;
import org.openxmlformats.schemas.drawingml.x2006.main.STFixedAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOuterShadowEffect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOuterShadowEffectImpl extends XmlComplexContentImpl implements CTOuterShadowEffect
{
    private static final long serialVersionUID = 1L;
    private static final QName SCRGBCLR$0;
    private static final QName SRGBCLR$2;
    private static final QName HSLCLR$4;
    private static final QName SYSCLR$6;
    private static final QName SCHEMECLR$8;
    private static final QName PRSTCLR$10;
    private static final QName BLURRAD$12;
    private static final QName DIST$14;
    private static final QName DIR$16;
    private static final QName SX$18;
    private static final QName SY$20;
    private static final QName KX$22;
    private static final QName KY$24;
    private static final QName ALGN$26;
    private static final QName ROTWITHSHAPE$28;
    
    public CTOuterShadowEffectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTScRgbColor getScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.SCRGBCLR$0, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.SCRGBCLR$0) != 0;
        }
    }
    
    @Override
    public void setScrgbClr(final CTScRgbColor scrgbClr) {
        this.generatedSetterHelperImpl(scrgbClr, CTOuterShadowEffectImpl.SCRGBCLR$0, 0, (short)1);
    }
    
    @Override
    public CTScRgbColor addNewScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.SCRGBCLR$0);
            return target;
        }
    }
    
    @Override
    public void unsetScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.SCRGBCLR$0, 0);
        }
    }
    
    @Override
    public CTSRgbColor getSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.SRGBCLR$2, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.SRGBCLR$2) != 0;
        }
    }
    
    @Override
    public void setSrgbClr(final CTSRgbColor srgbClr) {
        this.generatedSetterHelperImpl(srgbClr, CTOuterShadowEffectImpl.SRGBCLR$2, 0, (short)1);
    }
    
    @Override
    public CTSRgbColor addNewSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.SRGBCLR$2);
            return target;
        }
    }
    
    @Override
    public void unsetSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.SRGBCLR$2, 0);
        }
    }
    
    @Override
    public CTHslColor getHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.HSLCLR$4, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.HSLCLR$4) != 0;
        }
    }
    
    @Override
    public void setHslClr(final CTHslColor hslClr) {
        this.generatedSetterHelperImpl(hslClr, CTOuterShadowEffectImpl.HSLCLR$4, 0, (short)1);
    }
    
    @Override
    public CTHslColor addNewHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.HSLCLR$4);
            return target;
        }
    }
    
    @Override
    public void unsetHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.HSLCLR$4, 0);
        }
    }
    
    @Override
    public CTSystemColor getSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.SYSCLR$6, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.SYSCLR$6) != 0;
        }
    }
    
    @Override
    public void setSysClr(final CTSystemColor sysClr) {
        this.generatedSetterHelperImpl(sysClr, CTOuterShadowEffectImpl.SYSCLR$6, 0, (short)1);
    }
    
    @Override
    public CTSystemColor addNewSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.SYSCLR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.SYSCLR$6, 0);
        }
    }
    
    @Override
    public CTSchemeColor getSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.SCHEMECLR$8, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.SCHEMECLR$8) != 0;
        }
    }
    
    @Override
    public void setSchemeClr(final CTSchemeColor schemeClr) {
        this.generatedSetterHelperImpl(schemeClr, CTOuterShadowEffectImpl.SCHEMECLR$8, 0, (short)1);
    }
    
    @Override
    public CTSchemeColor addNewSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.SCHEMECLR$8);
            return target;
        }
    }
    
    @Override
    public void unsetSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.SCHEMECLR$8, 0);
        }
    }
    
    @Override
    public CTPresetColor getPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().find_element_user(CTOuterShadowEffectImpl.PRSTCLR$10, 0);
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
            return this.get_store().count_elements(CTOuterShadowEffectImpl.PRSTCLR$10) != 0;
        }
    }
    
    @Override
    public void setPrstClr(final CTPresetColor prstClr) {
        this.generatedSetterHelperImpl(prstClr, CTOuterShadowEffectImpl.PRSTCLR$10, 0, (short)1);
    }
    
    @Override
    public CTPresetColor addNewPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().add_element_user(CTOuterShadowEffectImpl.PRSTCLR$10);
            return target;
        }
    }
    
    @Override
    public void unsetPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOuterShadowEffectImpl.PRSTCLR$10, 0);
        }
    }
    
    @Override
    public long getBlurRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.BLURRAD$12);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetBlurRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTOuterShadowEffectImpl.BLURRAD$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlurRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12) != null;
        }
    }
    
    @Override
    public void setBlurRad(final long blurRad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            }
            target.setLongValue(blurRad);
        }
    }
    
    @Override
    public void xsetBlurRad(final STPositiveCoordinate blurRad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.BLURRAD$12);
            }
            target.set(blurRad);
        }
    }
    
    @Override
    public void unsetBlurRad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.BLURRAD$12);
        }
    }
    
    @Override
    public long getDist() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.DIST$14);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetDist() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTOuterShadowEffectImpl.DIST$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDist() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIST$14) != null;
        }
    }
    
    @Override
    public void setDist(final long dist) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            }
            target.setLongValue(dist);
        }
    }
    
    @Override
    public void xsetDist(final STPositiveCoordinate dist) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.DIST$14);
            }
            target.set(dist);
        }
    }
    
    @Override
    public void unsetDist() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.DIST$14);
        }
    }
    
    @Override
    public int getDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.DIR$16);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveFixedAngle xgetDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedAngle target = null;
            target = (STPositiveFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            if (target == null) {
                target = (STPositiveFixedAngle)this.get_default_attribute_value(CTOuterShadowEffectImpl.DIR$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIR$16) != null;
        }
    }
    
    @Override
    public void setDir(final int dir) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            }
            target.setIntValue(dir);
        }
    }
    
    @Override
    public void xsetDir(final STPositiveFixedAngle dir) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveFixedAngle target = null;
            target = (STPositiveFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            if (target == null) {
                target = (STPositiveFixedAngle)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.DIR$16);
            }
            target.set(dir);
        }
    }
    
    @Override
    public void unsetDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.DIR$16);
        }
    }
    
    @Override
    public Object getSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SX$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.SX$18);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SX$18);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTOuterShadowEffectImpl.SX$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SX$18) != null;
        }
    }
    
    @Override
    public void setSx(final Object sx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SX$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.SX$18);
            }
            target.setObjectValue(sx);
        }
    }
    
    @Override
    public void xsetSx(final STPercentage sx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SX$18);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.SX$18);
            }
            target.set(sx);
        }
    }
    
    @Override
    public void unsetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.SX$18);
        }
    }
    
    @Override
    public Object getSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SY$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.SY$20);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SY$20);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTOuterShadowEffectImpl.SY$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SY$20) != null;
        }
    }
    
    @Override
    public void setSy(final Object sy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SY$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.SY$20);
            }
            target.setObjectValue(sy);
        }
    }
    
    @Override
    public void xsetSy(final STPercentage sy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.SY$20);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.SY$20);
            }
            target.set(sy);
        }
    }
    
    @Override
    public void unsetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.SY$20);
        }
    }
    
    @Override
    public int getKx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KX$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.KX$22);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STFixedAngle xgetKx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFixedAngle target = null;
            target = (STFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KX$22);
            if (target == null) {
                target = (STFixedAngle)this.get_default_attribute_value(CTOuterShadowEffectImpl.KX$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KX$22) != null;
        }
    }
    
    @Override
    public void setKx(final int kx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KX$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.KX$22);
            }
            target.setIntValue(kx);
        }
    }
    
    @Override
    public void xsetKx(final STFixedAngle kx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFixedAngle target = null;
            target = (STFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KX$22);
            if (target == null) {
                target = (STFixedAngle)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.KX$22);
            }
            target.set((XmlObject)kx);
        }
    }
    
    @Override
    public void unsetKx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.KX$22);
        }
    }
    
    @Override
    public int getKy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KY$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.KY$24);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STFixedAngle xgetKy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFixedAngle target = null;
            target = (STFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KY$24);
            if (target == null) {
                target = (STFixedAngle)this.get_default_attribute_value(CTOuterShadowEffectImpl.KY$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KY$24) != null;
        }
    }
    
    @Override
    public void setKy(final int ky) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KY$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.KY$24);
            }
            target.setIntValue(ky);
        }
    }
    
    @Override
    public void xsetKy(final STFixedAngle ky) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFixedAngle target = null;
            target = (STFixedAngle)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.KY$24);
            if (target == null) {
                target = (STFixedAngle)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.KY$24);
            }
            target.set((XmlObject)ky);
        }
    }
    
    @Override
    public void unsetKy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.KY$24);
        }
    }
    
    @Override
    public STRectAlignment.Enum getAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.ALGN$26);
            }
            if (target == null) {
                return null;
            }
            return (STRectAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STRectAlignment xgetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRectAlignment target = null;
            target = (STRectAlignment)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            if (target == null) {
                target = (STRectAlignment)this.get_default_attribute_value(CTOuterShadowEffectImpl.ALGN$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ALGN$26) != null;
        }
    }
    
    @Override
    public void setAlgn(final STRectAlignment.Enum algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            }
            target.setEnumValue(algn);
        }
    }
    
    @Override
    public void xsetAlgn(final STRectAlignment algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRectAlignment target = null;
            target = (STRectAlignment)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            if (target == null) {
                target = (STRectAlignment)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.ALGN$26);
            }
            target.set(algn);
        }
    }
    
    @Override
    public void unsetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.ALGN$26);
        }
    }
    
    @Override
    public boolean getRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28) != null;
        }
    }
    
    @Override
    public void setRotWithShape(final boolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            }
            target.setBooleanValue(rotWithShape);
        }
    }
    
    @Override
    public void xsetRotWithShape(final XmlBoolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
            }
            target.set(rotWithShape);
        }
    }
    
    @Override
    public void unsetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOuterShadowEffectImpl.ROTWITHSHAPE$28);
        }
    }
    
    static {
        SCRGBCLR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scrgbClr");
        SRGBCLR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srgbClr");
        HSLCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hslClr");
        SYSCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sysClr");
        SCHEMECLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "schemeClr");
        PRSTCLR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstClr");
        BLURRAD$12 = new QName("", "blurRad");
        DIST$14 = new QName("", "dist");
        DIR$16 = new QName("", "dir");
        SX$18 = new QName("", "sx");
        SY$20 = new QName("", "sy");
        KX$22 = new QName("", "kx");
        KY$24 = new QName("", "ky");
        ALGN$26 = new QName("", "algn");
        ROTWITHSHAPE$28 = new QName("", "rotWithShape");
    }
}
