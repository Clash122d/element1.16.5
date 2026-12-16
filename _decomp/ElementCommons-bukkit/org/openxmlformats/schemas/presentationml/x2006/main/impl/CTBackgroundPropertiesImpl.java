// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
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
import org.openxmlformats.schemas.presentationml.x2006.main.CTBackgroundProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBackgroundPropertiesImpl extends XmlComplexContentImpl implements CTBackgroundProperties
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
    private static final QName EXTLST$16;
    private static final QName SHADETOTITLE$18;
    
    public CTBackgroundPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.NOFILL$0, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.NOFILL$0) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTBackgroundPropertiesImpl.NOFILL$0, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.NOFILL$0);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.NOFILL$0, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.SOLIDFILL$2, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.SOLIDFILL$2) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTBackgroundPropertiesImpl.SOLIDFILL$2, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.SOLIDFILL$2);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.SOLIDFILL$2, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.GRADFILL$4, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.GRADFILL$4) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTBackgroundPropertiesImpl.GRADFILL$4, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.GRADFILL$4);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.GRADFILL$4, 0);
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.BLIPFILL$6, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.BLIPFILL$6) != 0;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTBackgroundPropertiesImpl.BLIPFILL$6, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.BLIPFILL$6);
            return target;
        }
    }
    
    @Override
    public void unsetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.BLIPFILL$6, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.PATTFILL$8, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.PATTFILL$8) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTBackgroundPropertiesImpl.PATTFILL$8, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.PATTFILL$8);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.PATTFILL$8, 0);
        }
    }
    
    @Override
    public CTGroupFillProperties getGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTBackgroundPropertiesImpl.GRPFILL$10, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.GRPFILL$10) != 0;
        }
    }
    
    @Override
    public void setGrpFill(final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTBackgroundPropertiesImpl.GRPFILL$10, 0, (short)1);
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTBackgroundPropertiesImpl.GRPFILL$10);
            return target;
        }
    }
    
    @Override
    public void unsetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.GRPFILL$10, 0);
        }
    }
    
    @Override
    public CTEffectList getEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().find_element_user(CTBackgroundPropertiesImpl.EFFECTLST$12, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.EFFECTLST$12) != 0;
        }
    }
    
    @Override
    public void setEffectLst(final CTEffectList effectLst) {
        this.generatedSetterHelperImpl(effectLst, CTBackgroundPropertiesImpl.EFFECTLST$12, 0, (short)1);
    }
    
    @Override
    public CTEffectList addNewEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().add_element_user(CTBackgroundPropertiesImpl.EFFECTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.EFFECTLST$12, 0);
        }
    }
    
    @Override
    public CTEffectContainer getEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTBackgroundPropertiesImpl.EFFECTDAG$14, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.EFFECTDAG$14) != 0;
        }
    }
    
    @Override
    public void setEffectDag(final CTEffectContainer effectDag) {
        this.generatedSetterHelperImpl(effectDag, CTBackgroundPropertiesImpl.EFFECTDAG$14, 0, (short)1);
    }
    
    @Override
    public CTEffectContainer addNewEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTBackgroundPropertiesImpl.EFFECTDAG$14);
            return target;
        }
    }
    
    @Override
    public void unsetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.EFFECTDAG$14, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTBackgroundPropertiesImpl.EXTLST$16, 0);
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
            return this.get_store().count_elements(CTBackgroundPropertiesImpl.EXTLST$16) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBackgroundPropertiesImpl.EXTLST$16, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTBackgroundPropertiesImpl.EXTLST$16);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundPropertiesImpl.EXTLST$16, 0);
        }
    }
    
    @Override
    public boolean getShadeToTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShadeToTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShadeToTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18) != null;
        }
    }
    
    @Override
    public void setShadeToTitle(final boolean shadeToTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            }
            target.setBooleanValue(shadeToTitle);
        }
    }
    
    @Override
    public void xsetShadeToTitle(final XmlBoolean shadeToTitle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
            }
            target.set(shadeToTitle);
        }
    }
    
    @Override
    public void unsetShadeToTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBackgroundPropertiesImpl.SHADETOTITLE$18);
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
        EXTLST$16 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SHADETOTITLE$18 = new QName("", "shadeToTitle");
    }
}
