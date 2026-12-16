// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextAnchoringType;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate32;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextColumnCount;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextWrappingType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextVerticalType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextHorzOverflowType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextVertOverflowType;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STAngle;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFlatText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextShapeAutofit;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNormalAutofit;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNoAutofit;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetTextShape;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextBodyPropertiesImpl extends XmlComplexContentImpl implements CTTextBodyProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName PRSTTXWARP$0;
    private static final QName NOAUTOFIT$2;
    private static final QName NORMAUTOFIT$4;
    private static final QName SPAUTOFIT$6;
    private static final QName SCENE3D$8;
    private static final QName SP3D$10;
    private static final QName FLATTX$12;
    private static final QName EXTLST$14;
    private static final QName ROT$16;
    private static final QName SPCFIRSTLASTPARA$18;
    private static final QName VERTOVERFLOW$20;
    private static final QName HORZOVERFLOW$22;
    private static final QName VERT$24;
    private static final QName WRAP$26;
    private static final QName LINS$28;
    private static final QName TINS$30;
    private static final QName RINS$32;
    private static final QName BINS$34;
    private static final QName NUMCOL$36;
    private static final QName SPCCOL$38;
    private static final QName RTLCOL$40;
    private static final QName FROMWORDART$42;
    private static final QName ANCHOR$44;
    private static final QName ANCHORCTR$46;
    private static final QName FORCEAA$48;
    private static final QName UPRIGHT$50;
    private static final QName COMPATLNSPC$52;
    
    public CTTextBodyPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPresetTextShape getPrstTxWarp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetTextShape target = null;
            target = (CTPresetTextShape)this.get_store().find_element_user(CTTextBodyPropertiesImpl.PRSTTXWARP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstTxWarp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.PRSTTXWARP$0) != 0;
        }
    }
    
    @Override
    public void setPrstTxWarp(final CTPresetTextShape prstTxWarp) {
        this.generatedSetterHelperImpl((XmlObject)prstTxWarp, CTTextBodyPropertiesImpl.PRSTTXWARP$0, 0, (short)1);
    }
    
    @Override
    public CTPresetTextShape addNewPrstTxWarp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetTextShape target = null;
            target = (CTPresetTextShape)this.get_store().add_element_user(CTTextBodyPropertiesImpl.PRSTTXWARP$0);
            return target;
        }
    }
    
    @Override
    public void unsetPrstTxWarp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.PRSTTXWARP$0, 0);
        }
    }
    
    @Override
    public CTTextNoAutofit getNoAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNoAutofit target = null;
            target = (CTTextNoAutofit)this.get_store().find_element_user(CTTextBodyPropertiesImpl.NOAUTOFIT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.NOAUTOFIT$2) != 0;
        }
    }
    
    @Override
    public void setNoAutofit(final CTTextNoAutofit noAutofit) {
        this.generatedSetterHelperImpl(noAutofit, CTTextBodyPropertiesImpl.NOAUTOFIT$2, 0, (short)1);
    }
    
    @Override
    public CTTextNoAutofit addNewNoAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNoAutofit target = null;
            target = (CTTextNoAutofit)this.get_store().add_element_user(CTTextBodyPropertiesImpl.NOAUTOFIT$2);
            return target;
        }
    }
    
    @Override
    public void unsetNoAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.NOAUTOFIT$2, 0);
        }
    }
    
    @Override
    public CTTextNormalAutofit getNormAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNormalAutofit target = null;
            target = (CTTextNormalAutofit)this.get_store().find_element_user(CTTextBodyPropertiesImpl.NORMAUTOFIT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNormAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.NORMAUTOFIT$4) != 0;
        }
    }
    
    @Override
    public void setNormAutofit(final CTTextNormalAutofit normAutofit) {
        this.generatedSetterHelperImpl(normAutofit, CTTextBodyPropertiesImpl.NORMAUTOFIT$4, 0, (short)1);
    }
    
    @Override
    public CTTextNormalAutofit addNewNormAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextNormalAutofit target = null;
            target = (CTTextNormalAutofit)this.get_store().add_element_user(CTTextBodyPropertiesImpl.NORMAUTOFIT$4);
            return target;
        }
    }
    
    @Override
    public void unsetNormAutofit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.NORMAUTOFIT$4, 0);
        }
    }
    
    @Override
    public CTTextShapeAutofit getSpAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextShapeAutofit target = null;
            target = (CTTextShapeAutofit)this.get_store().find_element_user(CTTextBodyPropertiesImpl.SPAUTOFIT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.SPAUTOFIT$6) != 0;
        }
    }
    
    @Override
    public void setSpAutoFit(final CTTextShapeAutofit spAutoFit) {
        this.generatedSetterHelperImpl(spAutoFit, CTTextBodyPropertiesImpl.SPAUTOFIT$6, 0, (short)1);
    }
    
    @Override
    public CTTextShapeAutofit addNewSpAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextShapeAutofit target = null;
            target = (CTTextShapeAutofit)this.get_store().add_element_user(CTTextBodyPropertiesImpl.SPAUTOFIT$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.SPAUTOFIT$6, 0);
        }
    }
    
    @Override
    public CTScene3D getScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().find_element_user(CTTextBodyPropertiesImpl.SCENE3D$8, 0);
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
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.SCENE3D$8) != 0;
        }
    }
    
    @Override
    public void setScene3D(final CTScene3D scene3D) {
        this.generatedSetterHelperImpl(scene3D, CTTextBodyPropertiesImpl.SCENE3D$8, 0, (short)1);
    }
    
    @Override
    public CTScene3D addNewScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScene3D target = null;
            target = (CTScene3D)this.get_store().add_element_user(CTTextBodyPropertiesImpl.SCENE3D$8);
            return target;
        }
    }
    
    @Override
    public void unsetScene3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.SCENE3D$8, 0);
        }
    }
    
    @Override
    public CTShape3D getSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().find_element_user(CTTextBodyPropertiesImpl.SP3D$10, 0);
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
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.SP3D$10) != 0;
        }
    }
    
    @Override
    public void setSp3D(final CTShape3D sp3D) {
        this.generatedSetterHelperImpl(sp3D, CTTextBodyPropertiesImpl.SP3D$10, 0, (short)1);
    }
    
    @Override
    public CTShape3D addNewSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape3D target = null;
            target = (CTShape3D)this.get_store().add_element_user(CTTextBodyPropertiesImpl.SP3D$10);
            return target;
        }
    }
    
    @Override
    public void unsetSp3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.SP3D$10, 0);
        }
    }
    
    @Override
    public CTFlatText getFlatTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFlatText target = null;
            target = (CTFlatText)this.get_store().find_element_user(CTTextBodyPropertiesImpl.FLATTX$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFlatTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.FLATTX$12) != 0;
        }
    }
    
    @Override
    public void setFlatTx(final CTFlatText flatTx) {
        this.generatedSetterHelperImpl((XmlObject)flatTx, CTTextBodyPropertiesImpl.FLATTX$12, 0, (short)1);
    }
    
    @Override
    public CTFlatText addNewFlatTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFlatText target = null;
            target = (CTFlatText)this.get_store().add_element_user(CTTextBodyPropertiesImpl.FLATTX$12);
            return target;
        }
    }
    
    @Override
    public void unsetFlatTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.FLATTX$12, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTextBodyPropertiesImpl.EXTLST$14, 0);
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
            return this.get_store().count_elements(CTTextBodyPropertiesImpl.EXTLST$14) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTextBodyPropertiesImpl.EXTLST$14, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTextBodyPropertiesImpl.EXTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextBodyPropertiesImpl.EXTLST$14, 0);
        }
    }
    
    @Override
    public int getRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STAngle xgetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAngle target = null;
            target = (STAngle)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ROT$16) != null;
        }
    }
    
    @Override
    public void setRot(final int rot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            }
            target.setIntValue(rot);
        }
    }
    
    @Override
    public void xsetRot(final STAngle rot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAngle target = null;
            target = (STAngle)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            if (target == null) {
                target = (STAngle)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ROT$16);
            }
            target.set(rot);
        }
    }
    
    @Override
    public void unsetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.ROT$16);
        }
    }
    
    @Override
    public boolean getSpcFirstLastPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSpcFirstLastPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcFirstLastPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18) != null;
        }
    }
    
    @Override
    public void setSpcFirstLastPara(final boolean spcFirstLastPara) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            }
            target.setBooleanValue(spcFirstLastPara);
        }
    }
    
    @Override
    public void xsetSpcFirstLastPara(final XmlBoolean spcFirstLastPara) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
            }
            target.set(spcFirstLastPara);
        }
    }
    
    @Override
    public void unsetSpcFirstLastPara() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.SPCFIRSTLASTPARA$18);
        }
    }
    
    @Override
    public STTextVertOverflowType.Enum getVertOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            if (target == null) {
                return null;
            }
            return (STTextVertOverflowType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextVertOverflowType xgetVertOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextVertOverflowType target = null;
            target = (STTextVertOverflowType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetVertOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20) != null;
        }
    }
    
    @Override
    public void setVertOverflow(final STTextVertOverflowType.Enum vertOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            }
            target.setEnumValue(vertOverflow);
        }
    }
    
    @Override
    public void xsetVertOverflow(final STTextVertOverflowType vertOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextVertOverflowType target = null;
            target = (STTextVertOverflowType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            if (target == null) {
                target = (STTextVertOverflowType)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
            }
            target.set(vertOverflow);
        }
    }
    
    @Override
    public void unsetVertOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.VERTOVERFLOW$20);
        }
    }
    
    @Override
    public STTextHorzOverflowType.Enum getHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            if (target == null) {
                return null;
            }
            return (STTextHorzOverflowType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextHorzOverflowType xgetHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextHorzOverflowType target = null;
            target = (STTextHorzOverflowType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22) != null;
        }
    }
    
    @Override
    public void setHorzOverflow(final STTextHorzOverflowType.Enum horzOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            }
            target.setEnumValue(horzOverflow);
        }
    }
    
    @Override
    public void xsetHorzOverflow(final STTextHorzOverflowType horzOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextHorzOverflowType target = null;
            target = (STTextHorzOverflowType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            if (target == null) {
                target = (STTextHorzOverflowType)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
            }
            target.set(horzOverflow);
        }
    }
    
    @Override
    public void unsetHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.HORZOVERFLOW$22);
        }
    }
    
    @Override
    public STTextVerticalType.Enum getVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            if (target == null) {
                return null;
            }
            return (STTextVerticalType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextVerticalType xgetVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextVerticalType target = null;
            target = (STTextVerticalType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERT$24) != null;
        }
    }
    
    @Override
    public void setVert(final STTextVerticalType.Enum vert) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            }
            target.setEnumValue(vert);
        }
    }
    
    @Override
    public void xsetVert(final STTextVerticalType vert) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextVerticalType target = null;
            target = (STTextVerticalType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            if (target == null) {
                target = (STTextVerticalType)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.VERT$24);
            }
            target.set(vert);
        }
    }
    
    @Override
    public void unsetVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.VERT$24);
        }
    }
    
    @Override
    public STTextWrappingType.Enum getWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            if (target == null) {
                return null;
            }
            return (STTextWrappingType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextWrappingType xgetWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextWrappingType target = null;
            target = (STTextWrappingType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.WRAP$26) != null;
        }
    }
    
    @Override
    public void setWrap(final STTextWrappingType.Enum wrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            }
            target.setEnumValue(wrap);
        }
    }
    
    @Override
    public void xsetWrap(final STTextWrappingType wrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextWrappingType target = null;
            target = (STTextWrappingType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            if (target == null) {
                target = (STTextWrappingType)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.WRAP$26);
            }
            target.set(wrap);
        }
    }
    
    @Override
    public void unsetWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.WRAP$26);
        }
    }
    
    @Override
    public Object getLIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetLIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetLIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.LINS$28) != null;
        }
    }
    
    @Override
    public void setLIns(final Object lIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            }
            target.setObjectValue(lIns);
        }
    }
    
    @Override
    public void xsetLIns(final STCoordinate32 lIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.LINS$28);
            }
            target.set(lIns);
        }
    }
    
    @Override
    public void unsetLIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.LINS$28);
        }
    }
    
    @Override
    public Object getTIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetTIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetTIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.TINS$30) != null;
        }
    }
    
    @Override
    public void setTIns(final Object tIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            }
            target.setObjectValue(tIns);
        }
    }
    
    @Override
    public void xsetTIns(final STCoordinate32 tIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.TINS$30);
            }
            target.set(tIns);
        }
    }
    
    @Override
    public void unsetTIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.TINS$30);
        }
    }
    
    @Override
    public Object getRIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetRIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetRIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RINS$32) != null;
        }
    }
    
    @Override
    public void setRIns(final Object rIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            }
            target.setObjectValue(rIns);
        }
    }
    
    @Override
    public void xsetRIns(final STCoordinate32 rIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.RINS$32);
            }
            target.set(rIns);
        }
    }
    
    @Override
    public void unsetRIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.RINS$32);
        }
    }
    
    @Override
    public Object getBIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetBIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetBIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.BINS$34) != null;
        }
    }
    
    @Override
    public void setBIns(final Object bIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            }
            target.setObjectValue(bIns);
        }
    }
    
    @Override
    public void xsetBIns(final STCoordinate32 bIns) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.BINS$34);
            }
            target.set(bIns);
        }
    }
    
    @Override
    public void unsetBIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.BINS$34);
        }
    }
    
    @Override
    public int getNumCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STTextColumnCount xgetNumCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextColumnCount target = null;
            target = (STTextColumnCount)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36) != null;
        }
    }
    
    @Override
    public void setNumCol(final int numCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            }
            target.setIntValue(numCol);
        }
    }
    
    @Override
    public void xsetNumCol(final STTextColumnCount numCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextColumnCount target = null;
            target = (STTextColumnCount)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            if (target == null) {
                target = (STTextColumnCount)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.NUMCOL$36);
            }
            target.set((XmlObject)numCol);
        }
    }
    
    @Override
    public void unsetNumCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.NUMCOL$36);
        }
    }
    
    @Override
    public int getSpcCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STPositiveCoordinate32 xgetSpcCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpcCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38) != null;
        }
    }
    
    @Override
    public void setSpcCol(final int spcCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            }
            target.setIntValue(spcCol);
        }
    }
    
    @Override
    public void xsetSpcCol(final STPositiveCoordinate32 spcCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate32 target = null;
            target = (STPositiveCoordinate32)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            if (target == null) {
                target = (STPositiveCoordinate32)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.SPCCOL$38);
            }
            target.set(spcCol);
        }
    }
    
    @Override
    public void unsetSpcCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.SPCCOL$38);
        }
    }
    
    @Override
    public boolean getRtlCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRtlCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetRtlCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40) != null;
        }
    }
    
    @Override
    public void setRtlCol(final boolean rtlCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            }
            target.setBooleanValue(rtlCol);
        }
    }
    
    @Override
    public void xsetRtlCol(final XmlBoolean rtlCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.RTLCOL$40);
            }
            target.set(rtlCol);
        }
    }
    
    @Override
    public void unsetRtlCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.RTLCOL$40);
        }
    }
    
    @Override
    public boolean getFromWordArt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFromWordArt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetFromWordArt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42) != null;
        }
    }
    
    @Override
    public void setFromWordArt(final boolean fromWordArt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            }
            target.setBooleanValue(fromWordArt);
        }
    }
    
    @Override
    public void xsetFromWordArt(final XmlBoolean fromWordArt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.FROMWORDART$42);
            }
            target.set(fromWordArt);
        }
    }
    
    @Override
    public void unsetFromWordArt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.FROMWORDART$42);
        }
    }
    
    @Override
    public STTextAnchoringType.Enum getAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            if (target == null) {
                return null;
            }
            return (STTextAnchoringType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTextAnchoringType xgetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAnchoringType target = null;
            target = (STTextAnchoringType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44) != null;
        }
    }
    
    @Override
    public void setAnchor(final STTextAnchoringType.Enum anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            }
            target.setEnumValue(anchor);
        }
    }
    
    @Override
    public void xsetAnchor(final STTextAnchoringType anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAnchoringType target = null;
            target = (STTextAnchoringType)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            if (target == null) {
                target = (STTextAnchoringType)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ANCHOR$44);
            }
            target.set(anchor);
        }
    }
    
    @Override
    public void unsetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.ANCHOR$44);
        }
    }
    
    @Override
    public boolean getAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46) != null;
        }
    }
    
    @Override
    public void setAnchorCtr(final boolean anchorCtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            }
            target.setBooleanValue(anchorCtr);
        }
    }
    
    @Override
    public void xsetAnchorCtr(final XmlBoolean anchorCtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.ANCHORCTR$46);
            }
            target.set(anchorCtr);
        }
    }
    
    @Override
    public void unsetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.ANCHORCTR$46);
        }
    }
    
    @Override
    public boolean getForceAA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetForceAA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetForceAA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48) != null;
        }
    }
    
    @Override
    public void setForceAA(final boolean forceAA) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            }
            target.setBooleanValue(forceAA);
        }
    }
    
    @Override
    public void xsetForceAA(final XmlBoolean forceAA) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.FORCEAA$48);
            }
            target.set(forceAA);
        }
    }
    
    @Override
    public void unsetForceAA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.FORCEAA$48);
        }
    }
    
    @Override
    public boolean getUpright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextBodyPropertiesImpl.UPRIGHT$50);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUpright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTextBodyPropertiesImpl.UPRIGHT$50);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50) != null;
        }
    }
    
    @Override
    public void setUpright(final boolean upright) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            }
            target.setBooleanValue(upright);
        }
    }
    
    @Override
    public void xsetUpright(final XmlBoolean upright) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.UPRIGHT$50);
            }
            target.set(upright);
        }
    }
    
    @Override
    public void unsetUpright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.UPRIGHT$50);
        }
    }
    
    @Override
    public boolean getCompatLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCompatLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetCompatLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52) != null;
        }
    }
    
    @Override
    public void setCompatLnSpc(final boolean compatLnSpc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            }
            target.setBooleanValue(compatLnSpc);
        }
    }
    
    @Override
    public void xsetCompatLnSpc(final XmlBoolean compatLnSpc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
            }
            target.set(compatLnSpc);
        }
    }
    
    @Override
    public void unsetCompatLnSpc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextBodyPropertiesImpl.COMPATLNSPC$52);
        }
    }
    
    static {
        PRSTTXWARP$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstTxWarp");
        NOAUTOFIT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noAutofit");
        NORMAUTOFIT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "normAutofit");
        SPAUTOFIT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spAutoFit");
        SCENE3D$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scene3d");
        SP3D$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sp3d");
        FLATTX$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "flatTx");
        EXTLST$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        ROT$16 = new QName("", "rot");
        SPCFIRSTLASTPARA$18 = new QName("", "spcFirstLastPara");
        VERTOVERFLOW$20 = new QName("", "vertOverflow");
        HORZOVERFLOW$22 = new QName("", "horzOverflow");
        VERT$24 = new QName("", "vert");
        WRAP$26 = new QName("", "wrap");
        LINS$28 = new QName("", "lIns");
        TINS$30 = new QName("", "tIns");
        RINS$32 = new QName("", "rIns");
        BINS$34 = new QName("", "bIns");
        NUMCOL$36 = new QName("", "numCol");
        SPCCOL$38 = new QName("", "spcCol");
        RTLCOL$40 = new QName("", "rtlCol");
        FROMWORDART$42 = new QName("", "fromWordArt");
        ANCHOR$44 = new QName("", "anchor");
        ANCHORCTR$46 = new QName("", "anchorCtr");
        FORCEAA$48 = new QName("", "forceAA");
        UPRIGHT$50 = new QName("", "upright");
        COMPATLNSPC$52 = new QName("", "compatLnSpc");
    }
}
