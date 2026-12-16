// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCustomGeometry2D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapePropertiesImpl extends XmlComplexContentImpl implements CTShapeProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName XFRM$0;
    private static final QName CUSTGEOM$2;
    private static final QName PRSTGEOM$4;
    private static final QName NOFILL$6;
    private static final QName SOLIDFILL$8;
    private static final QName GRADFILL$10;
    private static final QName BLIPFILL$12;
    private static final QName PATTFILL$14;
    private static final QName GRPFILL$16;
    private static final QName LN$18;
    private static final QName EFFECTLST$20;
    private static final QName EFFECTDAG$22;
    private static final QName SCENE3D$24;
    private static final QName SP3D$26;
    private static final QName EXTLST$28;
    private static final QName BWMODE$30;
    
    public CTShapePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTransform2D getXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransform2D target = null;
            target = (CTTransform2D)this.get_store().find_element_user(CTShapePropertiesImpl.XFRM$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.XFRM$0) != 0;
        }
    }
    
    @Override
    public void setXfrm(final CTTransform2D xfrm) {
        this.generatedSetterHelperImpl(xfrm, CTShapePropertiesImpl.XFRM$0, 0, (short)1);
    }
    
    @Override
    public CTTransform2D addNewXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransform2D target = null;
            target = (CTTransform2D)this.get_store().add_element_user(CTShapePropertiesImpl.XFRM$0);
            return target;
        }
    }
    
    @Override
    public void unsetXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.XFRM$0, 0);
        }
    }
    
    @Override
    public CTCustomGeometry2D getCustGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomGeometry2D target = null;
            target = (CTCustomGeometry2D)this.get_store().find_element_user(CTShapePropertiesImpl.CUSTGEOM$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.CUSTGEOM$2) != 0;
        }
    }
    
    @Override
    public void setCustGeom(final CTCustomGeometry2D custGeom) {
        this.generatedSetterHelperImpl(custGeom, CTShapePropertiesImpl.CUSTGEOM$2, 0, (short)1);
    }
    
    @Override
    public CTCustomGeometry2D addNewCustGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomGeometry2D target = null;
            target = (CTCustomGeometry2D)this.get_store().add_element_user(CTShapePropertiesImpl.CUSTGEOM$2);
            return target;
        }
    }
    
    @Override
    public void unsetCustGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.CUSTGEOM$2, 0);
        }
    }
    
    @Override
    public CTPresetGeometry2D getPrstGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetGeometry2D target = null;
            target = (CTPresetGeometry2D)this.get_store().find_element_user(CTShapePropertiesImpl.PRSTGEOM$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.PRSTGEOM$4) != 0;
        }
    }
    
    @Override
    public void setPrstGeom(final CTPresetGeometry2D prstGeom) {
        this.generatedSetterHelperImpl(prstGeom, CTShapePropertiesImpl.PRSTGEOM$4, 0, (short)1);
    }
    
    @Override
    public CTPresetGeometry2D addNewPrstGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetGeometry2D target = null;
            target = (CTPresetGeometry2D)this.get_store().add_element_user(CTShapePropertiesImpl.PRSTGEOM$4);
            return target;
        }
    }
    
    @Override
    public void unsetPrstGeom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.PRSTGEOM$4, 0);
        }
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.NOFILL$6, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.NOFILL$6) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTShapePropertiesImpl.NOFILL$6, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.NOFILL$6);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.NOFILL$6, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.SOLIDFILL$8, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.SOLIDFILL$8) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTShapePropertiesImpl.SOLIDFILL$8, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.SOLIDFILL$8);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.SOLIDFILL$8, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.GRADFILL$10, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.GRADFILL$10) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTShapePropertiesImpl.GRADFILL$10, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.GRADFILL$10);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.GRADFILL$10, 0);
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.BLIPFILL$12, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.BLIPFILL$12) != 0;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTShapePropertiesImpl.BLIPFILL$12, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.BLIPFILL$12);
            return target;
        }
    }
    
    @Override
    public void unsetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.BLIPFILL$12, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.PATTFILL$14, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.PATTFILL$14) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTShapePropertiesImpl.PATTFILL$14, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.PATTFILL$14);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.PATTFILL$14, 0);
        }
    }
    
    @Override
    public CTGroupFillProperties getGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTShapePropertiesImpl.GRPFILL$16, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.GRPFILL$16) != 0;
        }
    }
    
    @Override
    public void setGrpFill(final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTShapePropertiesImpl.GRPFILL$16, 0, (short)1);
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTShapePropertiesImpl.GRPFILL$16);
            return target;
        }
    }
    
    @Override
    public void unsetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.GRPFILL$16, 0);
        }
    }
    
    @Override
    public CTLineProperties getLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTShapePropertiesImpl.LN$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.LN$18) != 0;
        }
    }
    
    @Override
    public void setLn(final CTLineProperties ln) {
        this.generatedSetterHelperImpl(ln, CTShapePropertiesImpl.LN$18, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTShapePropertiesImpl.LN$18);
            return target;
        }
    }
    
    @Override
    public void unsetLn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.LN$18, 0);
        }
    }
    
    @Override
    public CTEffectList getEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().find_element_user(CTShapePropertiesImpl.EFFECTLST$20, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.EFFECTLST$20) != 0;
        }
    }
    
    @Override
    public void setEffectLst(final CTEffectList effectLst) {
        this.generatedSetterHelperImpl(effectLst, CTShapePropertiesImpl.EFFECTLST$20, 0, (short)1);
    }
    
    @Override
    public CTEffectList addNewEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectList target = null;
            target = (CTEffectList)this.get_store().add_element_user(CTShapePropertiesImpl.EFFECTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetEffectLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.EFFECTLST$20, 0);
        }
    }
    
    @Override
    public CTEffectContainer getEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTShapePropertiesImpl.EFFECTDAG$22, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.EFFECTDAG$22) != 0;
        }
    }
    
    @Override
    public void setEffectDag(final CTEffectContainer effectDag) {
        this.generatedSetterHelperImpl(effectDag, CTShapePropertiesImpl.EFFECTDAG$22, 0, (short)1);
    }
    
    @Override
    public CTEffectContainer addNewEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTShapePropertiesImpl.EFFECTDAG$22);
            return target;
        }
    }
    
    @Override
    public void unsetEffectDag() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.EFFECTDAG$22, 0);
        }
    }
    
    @Override
    public CTScene3D getScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().find_element_user(CTShapePropertiesImpl.SCENE3D$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.SCENE3D$24) != 0;
        }
    }
    
    @Override
    public void setScene3D(final CTScene3D scene3D) {
        this.generatedSetterHelperImpl(scene3D, CTShapePropertiesImpl.SCENE3D$24, 0, (short)1);
    }
    
    @Override
    public CTScene3D addNewScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().add_element_user(CTShapePropertiesImpl.SCENE3D$24);
            return target;
        }
    }
    
    @Override
    public void unsetScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.SCENE3D$24, 0);
        }
    }
    
    @Override
    public CTShape3D getSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().find_element_user(CTShapePropertiesImpl.SP3D$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapePropertiesImpl.SP3D$26) != 0;
        }
    }
    
    @Override
    public void setSp3D(final CTShape3D sp3D) {
        this.generatedSetterHelperImpl(sp3D, CTShapePropertiesImpl.SP3D$26, 0, (short)1);
    }
    
    @Override
    public CTShape3D addNewSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().add_element_user(CTShapePropertiesImpl.SP3D$26);
            return target;
        }
    }
    
    @Override
    public void unsetSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.SP3D$26, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTShapePropertiesImpl.EXTLST$28, 0);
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
            return this.get_store().count_elements(CTShapePropertiesImpl.EXTLST$28) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTShapePropertiesImpl.EXTLST$28, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTShapePropertiesImpl.EXTLST$28);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapePropertiesImpl.EXTLST$28, 0);
        }
    }
    
    @Override
    public STBlackWhiteMode.Enum getBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            if (target == null) {
                return null;
            }
            return (STBlackWhiteMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBlackWhiteMode xgetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapePropertiesImpl.BWMODE$30) != null;
        }
    }
    
    @Override
    public void setBwMode(final STBlackWhiteMode.Enum bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            }
            target.setEnumValue(bwMode);
        }
    }
    
    @Override
    public void xsetBwMode(final STBlackWhiteMode bwMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlackWhiteMode target = null;
            target = (STBlackWhiteMode)this.get_store().find_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            if (target == null) {
                target = (STBlackWhiteMode)this.get_store().add_attribute_user(CTShapePropertiesImpl.BWMODE$30);
            }
            target.set(bwMode);
        }
    }
    
    @Override
    public void unsetBwMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapePropertiesImpl.BWMODE$30);
        }
    }
    
    static {
        XFRM$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "xfrm");
        CUSTGEOM$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "custGeom");
        PRSTGEOM$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstGeom");
        NOFILL$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        BLIPFILL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blipFill");
        PATTFILL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        GRPFILL$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpFill");
        LN$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ln");
        EFFECTLST$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectLst");
        EFFECTDAG$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectDag");
        SCENE3D$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scene3d");
        SP3D$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sp3d");
        EXTLST$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        BWMODE$30 = new QName("", "bwMode");
    }
}
