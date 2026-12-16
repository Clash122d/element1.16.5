// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTablePropertiesImpl extends XmlComplexContentImpl implements CTTableProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName NOFILL$0;
    private static final QName SOLIDFILL$2;
    private static final QName GRADFILL$4;
    private static final QName BLIPFILL$6;
    private static final QName PATTFILL$8;
    private static final QName GRPFILL$10;
    private static final QName EFFECTLST$12;
    private static final QName EFFECTDAG$14;
    private static final QName TABLESTYLE$16;
    private static final QName TABLESTYLEID$18;
    private static final QName EXTLST$20;
    private static final QName RTL$22;
    private static final QName FIRSTROW$24;
    private static final QName FIRSTCOL$26;
    private static final QName LASTROW$28;
    private static final QName LASTCOL$30;
    private static final QName BANDROW$32;
    private static final QName BANDCOL$34;
    
    public CTTablePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.NOFILL$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.NOFILL$0) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTTablePropertiesImpl.NOFILL$0, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.NOFILL$0);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.NOFILL$0, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.SOLIDFILL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.SOLIDFILL$2) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTTablePropertiesImpl.SOLIDFILL$2, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.SOLIDFILL$2);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.SOLIDFILL$2, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.GRADFILL$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.GRADFILL$4) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTTablePropertiesImpl.GRADFILL$4, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.GRADFILL$4);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.GRADFILL$4, 0);
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.BLIPFILL$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.BLIPFILL$6) != 0;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTTablePropertiesImpl.BLIPFILL$6, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.BLIPFILL$6);
            return target;
        }
    }
    
    @Override
    public void unsetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.BLIPFILL$6, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.PATTFILL$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.PATTFILL$8) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTTablePropertiesImpl.PATTFILL$8, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.PATTFILL$8);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.PATTFILL$8, 0);
        }
    }
    
    @Override
    public CTGroupFillProperties getGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTTablePropertiesImpl.GRPFILL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.GRPFILL$10) != 0;
        }
    }
    
    @Override
    public void setGrpFill(final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTTablePropertiesImpl.GRPFILL$10, 0, (short)1);
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTTablePropertiesImpl.GRPFILL$10);
            return target;
        }
    }
    
    @Override
    public void unsetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.GRPFILL$10, 0);
        }
    }
    
    @Override
    public CTEffectList getEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().find_element_user(CTTablePropertiesImpl.EFFECTLST$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.EFFECTLST$12) != 0;
        }
    }
    
    @Override
    public void setEffectLst(final CTEffectList effectLst) {
        this.generatedSetterHelperImpl(effectLst, CTTablePropertiesImpl.EFFECTLST$12, 0, (short)1);
    }
    
    @Override
    public CTEffectList addNewEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().add_element_user(CTTablePropertiesImpl.EFFECTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.EFFECTLST$12, 0);
        }
    }
    
    @Override
    public CTEffectContainer getEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTTablePropertiesImpl.EFFECTDAG$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.EFFECTDAG$14) != 0;
        }
    }
    
    @Override
    public void setEffectDag(final CTEffectContainer effectDag) {
        this.generatedSetterHelperImpl(effectDag, CTTablePropertiesImpl.EFFECTDAG$14, 0, (short)1);
    }
    
    @Override
    public CTEffectContainer addNewEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTTablePropertiesImpl.EFFECTDAG$14);
            return target;
        }
    }
    
    @Override
    public void unsetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.EFFECTDAG$14, 0);
        }
    }
    
    @Override
    public CTTableStyle getTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().find_element_user(CTTablePropertiesImpl.TABLESTYLE$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.TABLESTYLE$16) != 0;
        }
    }
    
    @Override
    public void setTableStyle(final CTTableStyle tableStyle) {
        this.generatedSetterHelperImpl(tableStyle, CTTablePropertiesImpl.TABLESTYLE$16, 0, (short)1);
    }
    
    @Override
    public CTTableStyle addNewTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().add_element_user(CTTablePropertiesImpl.TABLESTYLE$16);
            return target;
        }
    }
    
    @Override
    public void unsetTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.TABLESTYLE$16, 0);
        }
    }
    
    @Override
    public String getTableStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTTablePropertiesImpl.TABLESTYLEID$18, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetTableStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTTablePropertiesImpl.TABLESTYLEID$18, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetTableStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePropertiesImpl.TABLESTYLEID$18) != 0;
        }
    }
    
    @Override
    public void setTableStyleId(final String tableStyleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTTablePropertiesImpl.TABLESTYLEID$18, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTTablePropertiesImpl.TABLESTYLEID$18);
            }
            target.setStringValue(tableStyleId);
        }
    }
    
    @Override
    public void xsetTableStyleId(final STGuid tableStyleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_element_user(CTTablePropertiesImpl.TABLESTYLEID$18, 0);
            if (target == null) {
                target = (STGuid)this.get_store().add_element_user(CTTablePropertiesImpl.TABLESTYLEID$18);
            }
            target.set(tableStyleId);
        }
    }
    
    @Override
    public void unsetTableStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.TABLESTYLEID$18, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTablePropertiesImpl.EXTLST$20, 0);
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
            return this.get_store().count_elements(CTTablePropertiesImpl.EXTLST$20) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTablePropertiesImpl.EXTLST$20, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTablePropertiesImpl.EXTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePropertiesImpl.EXTLST$20, 0);
        }
    }
    
    @Override
    public boolean getRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.RTL$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.RTL$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.RTL$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.RTL$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.RTL$22) != null;
        }
    }
    
    @Override
    public void setRtl(final boolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.RTL$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.RTL$22);
            }
            target.setBooleanValue(rtl);
        }
    }
    
    @Override
    public void xsetRtl(final XmlBoolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.RTL$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.RTL$22);
            }
            target.set(rtl);
        }
    }
    
    @Override
    public void unsetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.RTL$22);
        }
    }
    
    @Override
    public boolean getFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.FIRSTROW$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.FIRSTROW$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTROW$24) != null;
        }
    }
    
    @Override
    public void setFirstRow(final boolean firstRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            }
            target.setBooleanValue(firstRow);
        }
    }
    
    @Override
    public void xsetFirstRow(final XmlBoolean firstRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.FIRSTROW$24);
            }
            target.set(firstRow);
        }
    }
    
    @Override
    public void unsetFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.FIRSTROW$24);
        }
    }
    
    @Override
    public boolean getFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.FIRSTCOL$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.FIRSTCOL$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26) != null;
        }
    }
    
    @Override
    public void setFirstCol(final boolean firstCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            }
            target.setBooleanValue(firstCol);
        }
    }
    
    @Override
    public void xsetFirstCol(final XmlBoolean firstCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.FIRSTCOL$26);
            }
            target.set(firstCol);
        }
    }
    
    @Override
    public void unsetFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.FIRSTCOL$26);
        }
    }
    
    @Override
    public boolean getLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.LASTROW$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.LASTROW$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTROW$28) != null;
        }
    }
    
    @Override
    public void setLastRow(final boolean lastRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            }
            target.setBooleanValue(lastRow);
        }
    }
    
    @Override
    public void xsetLastRow(final XmlBoolean lastRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.LASTROW$28);
            }
            target.set(lastRow);
        }
    }
    
    @Override
    public void unsetLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.LASTROW$28);
        }
    }
    
    @Override
    public boolean getLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.LASTCOL$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.LASTCOL$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTCOL$30) != null;
        }
    }
    
    @Override
    public void setLastCol(final boolean lastCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            }
            target.setBooleanValue(lastCol);
        }
    }
    
    @Override
    public void xsetLastCol(final XmlBoolean lastCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.LASTCOL$30);
            }
            target.set(lastCol);
        }
    }
    
    @Override
    public void unsetLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.LASTCOL$30);
        }
    }
    
    @Override
    public boolean getBandRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.BANDROW$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBandRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.BANDROW$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBandRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDROW$32) != null;
        }
    }
    
    @Override
    public void setBandRow(final boolean bandRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            }
            target.setBooleanValue(bandRow);
        }
    }
    
    @Override
    public void xsetBandRow(final XmlBoolean bandRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.BANDROW$32);
            }
            target.set(bandRow);
        }
    }
    
    @Override
    public void unsetBandRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.BANDROW$32);
        }
    }
    
    @Override
    public boolean getBandCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTablePropertiesImpl.BANDCOL$34);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBandCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTablePropertiesImpl.BANDCOL$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBandCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDCOL$34) != null;
        }
    }
    
    @Override
    public void setBandCol(final boolean bandCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            }
            target.setBooleanValue(bandCol);
        }
    }
    
    @Override
    public void xsetBandCol(final XmlBoolean bandCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTablePropertiesImpl.BANDCOL$34);
            }
            target.set(bandCol);
        }
    }
    
    @Override
    public void unsetBandCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePropertiesImpl.BANDCOL$34);
        }
    }
    
    static {
        NOFILL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        BLIPFILL$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blipFill");
        PATTFILL$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        GRPFILL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpFill");
        EFFECTLST$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectLst");
        EFFECTDAG$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectDag");
        TABLESTYLE$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tableStyle");
        TABLESTYLEID$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tableStyleId");
        EXTLST$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        RTL$22 = new QName("", "rtl");
        FIRSTROW$24 = new QName("", "firstRow");
        FIRSTCOL$26 = new QName("", "firstCol");
        LASTROW$28 = new QName("", "lastRow");
        LASTCOL$30 = new QName("", "lastCol");
        BANDROW$32 = new QName("", "bandRow");
        BANDCOL$34 = new QName("", "bandCol");
    }
}
