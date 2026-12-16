// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STPresetMaterialType;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBevel;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShape3DImpl extends XmlComplexContentImpl implements CTShape3D
{
    private static final long serialVersionUID = 1L;
    private static final QName BEVELT$0;
    private static final QName BEVELB$2;
    private static final QName EXTRUSIONCLR$4;
    private static final QName CONTOURCLR$6;
    private static final QName EXTLST$8;
    private static final QName Z$10;
    private static final QName EXTRUSIONH$12;
    private static final QName CONTOURW$14;
    private static final QName PRSTMATERIAL$16;
    
    public CTShape3DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBevel getBevelT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBevel target = null;
            target = (CTBevel)this.get_store().find_element_user(CTShape3DImpl.BEVELT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBevelT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShape3DImpl.BEVELT$0) != 0;
        }
    }
    
    @Override
    public void setBevelT(final CTBevel bevelT) {
        this.generatedSetterHelperImpl((XmlObject)bevelT, CTShape3DImpl.BEVELT$0, 0, (short)1);
    }
    
    @Override
    public CTBevel addNewBevelT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBevel target = null;
            target = (CTBevel)this.get_store().add_element_user(CTShape3DImpl.BEVELT$0);
            return target;
        }
    }
    
    @Override
    public void unsetBevelT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShape3DImpl.BEVELT$0, 0);
        }
    }
    
    @Override
    public CTBevel getBevelB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBevel target = null;
            target = (CTBevel)this.get_store().find_element_user(CTShape3DImpl.BEVELB$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBevelB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShape3DImpl.BEVELB$2) != 0;
        }
    }
    
    @Override
    public void setBevelB(final CTBevel bevelB) {
        this.generatedSetterHelperImpl((XmlObject)bevelB, CTShape3DImpl.BEVELB$2, 0, (short)1);
    }
    
    @Override
    public CTBevel addNewBevelB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBevel target = null;
            target = (CTBevel)this.get_store().add_element_user(CTShape3DImpl.BEVELB$2);
            return target;
        }
    }
    
    @Override
    public void unsetBevelB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShape3DImpl.BEVELB$2, 0);
        }
    }
    
    @Override
    public CTColor getExtrusionClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTShape3DImpl.EXTRUSIONCLR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtrusionClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShape3DImpl.EXTRUSIONCLR$4) != 0;
        }
    }
    
    @Override
    public void setExtrusionClr(final CTColor extrusionClr) {
        this.generatedSetterHelperImpl(extrusionClr, CTShape3DImpl.EXTRUSIONCLR$4, 0, (short)1);
    }
    
    @Override
    public CTColor addNewExtrusionClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTShape3DImpl.EXTRUSIONCLR$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtrusionClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShape3DImpl.EXTRUSIONCLR$4, 0);
        }
    }
    
    @Override
    public CTColor getContourClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTShape3DImpl.CONTOURCLR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContourClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShape3DImpl.CONTOURCLR$6) != 0;
        }
    }
    
    @Override
    public void setContourClr(final CTColor contourClr) {
        this.generatedSetterHelperImpl(contourClr, CTShape3DImpl.CONTOURCLR$6, 0, (short)1);
    }
    
    @Override
    public CTColor addNewContourClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTShape3DImpl.CONTOURCLR$6);
            return target;
        }
    }
    
    @Override
    public void unsetContourClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShape3DImpl.CONTOURCLR$6, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTShape3DImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTShape3DImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTShape3DImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTShape3DImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShape3DImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public Object getZ() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.Z$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShape3DImpl.Z$10);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetZ() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.Z$10);
            if (target == null) {
                target = (STCoordinate)this.get_default_attribute_value(CTShape3DImpl.Z$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZ() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShape3DImpl.Z$10) != null;
        }
    }
    
    @Override
    public void setZ(final Object z) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.Z$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShape3DImpl.Z$10);
            }
            target.setObjectValue(z);
        }
    }
    
    @Override
    public void xsetZ(final STCoordinate z) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.Z$10);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTShape3DImpl.Z$10);
            }
            target.set(z);
        }
    }
    
    @Override
    public void unsetZ() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShape3DImpl.Z$10);
        }
    }
    
    @Override
    public long getExtrusionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShape3DImpl.EXTRUSIONH$12);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetExtrusionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTShape3DImpl.EXTRUSIONH$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtrusionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShape3DImpl.EXTRUSIONH$12) != null;
        }
    }
    
    @Override
    public void setExtrusionH(final long extrusionH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            }
            target.setLongValue(extrusionH);
        }
    }
    
    @Override
    public void xsetExtrusionH(final STPositiveCoordinate extrusionH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTShape3DImpl.EXTRUSIONH$12);
            }
            target.set(extrusionH);
        }
    }
    
    @Override
    public void unsetExtrusionH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShape3DImpl.EXTRUSIONH$12);
        }
    }
    
    @Override
    public long getContourW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.CONTOURW$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShape3DImpl.CONTOURW$14);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetContourW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.CONTOURW$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTShape3DImpl.CONTOURW$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContourW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShape3DImpl.CONTOURW$14) != null;
        }
    }
    
    @Override
    public void setContourW(final long contourW) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.CONTOURW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShape3DImpl.CONTOURW$14);
            }
            target.setLongValue(contourW);
        }
    }
    
    @Override
    public void xsetContourW(final STPositiveCoordinate contourW) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTShape3DImpl.CONTOURW$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTShape3DImpl.CONTOURW$14);
            }
            target.set(contourW);
        }
    }
    
    @Override
    public void unsetContourW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShape3DImpl.CONTOURW$14);
        }
    }
    
    @Override
    public STPresetMaterialType.Enum getPrstMaterial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShape3DImpl.PRSTMATERIAL$16);
            }
            if (target == null) {
                return null;
            }
            return (STPresetMaterialType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPresetMaterialType xgetPrstMaterial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPresetMaterialType target = null;
            target = (STPresetMaterialType)this.get_store().find_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            if (target == null) {
                target = (STPresetMaterialType)this.get_default_attribute_value(CTShape3DImpl.PRSTMATERIAL$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstMaterial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShape3DImpl.PRSTMATERIAL$16) != null;
        }
    }
    
    @Override
    public void setPrstMaterial(final STPresetMaterialType.Enum prstMaterial) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            }
            target.setEnumValue((StringEnumAbstractBase)prstMaterial);
        }
    }
    
    @Override
    public void xsetPrstMaterial(final STPresetMaterialType prstMaterial) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPresetMaterialType target = null;
            target = (STPresetMaterialType)this.get_store().find_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            if (target == null) {
                target = (STPresetMaterialType)this.get_store().add_attribute_user(CTShape3DImpl.PRSTMATERIAL$16);
            }
            target.set((XmlObject)prstMaterial);
        }
    }
    
    @Override
    public void unsetPrstMaterial() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShape3DImpl.PRSTMATERIAL$16);
        }
    }
    
    static {
        BEVELT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bevelT");
        BEVELB$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bevelB");
        EXTRUSIONCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extrusionClr");
        CONTOURCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "contourClr");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        Z$10 = new QName("", "z");
        EXTRUSIONH$12 = new QName("", "extrusionH");
        CONTOURW$14 = new QName("", "contourW");
        PRSTMATERIAL$16 = new QName("", "prstMaterial");
    }
}
