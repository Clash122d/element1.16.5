// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextHorzOverflowType;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAnchoringType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextVerticalType;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHeaders;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCell3D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCellProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableCellPropertiesImpl extends XmlComplexContentImpl implements CTTableCellProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName LNL$0;
    private static final QName LNR$2;
    private static final QName LNT$4;
    private static final QName LNB$6;
    private static final QName LNTLTOBR$8;
    private static final QName LNBLTOTR$10;
    private static final QName CELL3D$12;
    private static final QName NOFILL$14;
    private static final QName SOLIDFILL$16;
    private static final QName GRADFILL$18;
    private static final QName BLIPFILL$20;
    private static final QName PATTFILL$22;
    private static final QName GRPFILL$24;
    private static final QName HEADERS$26;
    private static final QName EXTLST$28;
    private static final QName MARL$30;
    private static final QName MARR$32;
    private static final QName MART$34;
    private static final QName MARB$36;
    private static final QName VERT$38;
    private static final QName ANCHOR$40;
    private static final QName ANCHORCTR$42;
    private static final QName HORZOVERFLOW$44;
    
    public CTTableCellPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLineProperties getLnL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNL$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNL$0) != 0;
        }
    }
    
    @Override
    public void setLnL(final CTLineProperties lnL) {
        this.generatedSetterHelperImpl(lnL, CTTableCellPropertiesImpl.LNL$0, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNL$0);
            return target;
        }
    }
    
    @Override
    public void unsetLnL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNL$0, 0);
        }
    }
    
    @Override
    public CTLineProperties getLnR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNR$2) != 0;
        }
    }
    
    @Override
    public void setLnR(final CTLineProperties lnR) {
        this.generatedSetterHelperImpl(lnR, CTTableCellPropertiesImpl.LNR$2, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNR$2);
            return target;
        }
    }
    
    @Override
    public void unsetLnR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNR$2, 0);
        }
    }
    
    @Override
    public CTLineProperties getLnT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNT$4) != 0;
        }
    }
    
    @Override
    public void setLnT(final CTLineProperties lnT) {
        this.generatedSetterHelperImpl(lnT, CTTableCellPropertiesImpl.LNT$4, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLnT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNT$4, 0);
        }
    }
    
    @Override
    public CTLineProperties getLnB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNB$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNB$6) != 0;
        }
    }
    
    @Override
    public void setLnB(final CTLineProperties lnB) {
        this.generatedSetterHelperImpl(lnB, CTTableCellPropertiesImpl.LNB$6, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNB$6);
            return target;
        }
    }
    
    @Override
    public void unsetLnB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNB$6, 0);
        }
    }
    
    @Override
    public CTLineProperties getLnTlToBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNTLTOBR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnTlToBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNTLTOBR$8) != 0;
        }
    }
    
    @Override
    public void setLnTlToBr(final CTLineProperties lnTlToBr) {
        this.generatedSetterHelperImpl(lnTlToBr, CTTableCellPropertiesImpl.LNTLTOBR$8, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnTlToBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNTLTOBR$8);
            return target;
        }
    }
    
    @Override
    public void unsetLnTlToBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNTLTOBR$8, 0);
        }
    }
    
    @Override
    public CTLineProperties getLnBlToTr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.LNBLTOTR$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnBlToTr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.LNBLTOTR$10) != 0;
        }
    }
    
    @Override
    public void setLnBlToTr(final CTLineProperties lnBlToTr) {
        this.generatedSetterHelperImpl(lnBlToTr, CTTableCellPropertiesImpl.LNBLTOTR$10, 0, (short)1);
    }
    
    @Override
    public CTLineProperties addNewLnBlToTr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineProperties target = null;
            target = (CTLineProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.LNBLTOTR$10);
            return target;
        }
    }
    
    @Override
    public void unsetLnBlToTr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.LNBLTOTR$10, 0);
        }
    }
    
    @Override
    public CTCell3D getCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell3D target = null;
            target = (CTCell3D)this.get_store().find_element_user(CTTableCellPropertiesImpl.CELL3D$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.CELL3D$12) != 0;
        }
    }
    
    @Override
    public void setCell3D(final CTCell3D cell3D) {
        this.generatedSetterHelperImpl((XmlObject)cell3D, CTTableCellPropertiesImpl.CELL3D$12, 0, (short)1);
    }
    
    @Override
    public CTCell3D addNewCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell3D target = null;
            target = (CTCell3D)this.get_store().add_element_user(CTTableCellPropertiesImpl.CELL3D$12);
            return target;
        }
    }
    
    @Override
    public void unsetCell3D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.CELL3D$12, 0);
        }
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.NOFILL$14, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.NOFILL$14) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTTableCellPropertiesImpl.NOFILL$14, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.NOFILL$14);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.NOFILL$14, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.SOLIDFILL$16, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.SOLIDFILL$16) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTTableCellPropertiesImpl.SOLIDFILL$16, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.SOLIDFILL$16);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.SOLIDFILL$16, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.GRADFILL$18, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.GRADFILL$18) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTTableCellPropertiesImpl.GRADFILL$18, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.GRADFILL$18);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.GRADFILL$18, 0);
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.BLIPFILL$20, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.BLIPFILL$20) != 0;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTTableCellPropertiesImpl.BLIPFILL$20, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.BLIPFILL$20);
            return target;
        }
    }
    
    @Override
    public void unsetBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.BLIPFILL$20, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.PATTFILL$22, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.PATTFILL$22) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTTableCellPropertiesImpl.PATTFILL$22, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.PATTFILL$22);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.PATTFILL$22, 0);
        }
    }
    
    @Override
    public CTGroupFillProperties getGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTTableCellPropertiesImpl.GRPFILL$24, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.GRPFILL$24) != 0;
        }
    }
    
    @Override
    public void setGrpFill(final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTTableCellPropertiesImpl.GRPFILL$24, 0, (short)1);
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTTableCellPropertiesImpl.GRPFILL$24);
            return target;
        }
    }
    
    @Override
    public void unsetGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.GRPFILL$24, 0);
        }
    }
    
    @Override
    public CTHeaders getHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaders target = null;
            target = (CTHeaders)this.get_store().find_element_user(CTTableCellPropertiesImpl.HEADERS$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableCellPropertiesImpl.HEADERS$26) != 0;
        }
    }
    
    @Override
    public void setHeaders(final CTHeaders headers) {
        this.generatedSetterHelperImpl((XmlObject)headers, CTTableCellPropertiesImpl.HEADERS$26, 0, (short)1);
    }
    
    @Override
    public CTHeaders addNewHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaders target = null;
            target = (CTHeaders)this.get_store().add_element_user(CTTableCellPropertiesImpl.HEADERS$26);
            return target;
        }
    }
    
    @Override
    public void unsetHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.HEADERS$26, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableCellPropertiesImpl.EXTLST$28, 0);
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
            return this.get_store().count_elements(CTTableCellPropertiesImpl.EXTLST$28) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableCellPropertiesImpl.EXTLST$28, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableCellPropertiesImpl.EXTLST$28);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableCellPropertiesImpl.EXTLST$28, 0);
        }
    }
    
    @Override
    public Object getMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARL$30);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            if (target == null) {
                target = (STCoordinate32)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARL$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARL$30) != null;
        }
    }
    
    @Override
    public void setMarL(final Object marL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            }
            target.setObjectValue(marL);
        }
    }
    
    @Override
    public void xsetMarL(final STCoordinate32 marL) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARL$30);
            }
            target.set(marL);
        }
    }
    
    @Override
    public void unsetMarL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.MARL$30);
        }
    }
    
    @Override
    public Object getMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARR$32);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            if (target == null) {
                target = (STCoordinate32)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARR$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARR$32) != null;
        }
    }
    
    @Override
    public void setMarR(final Object marR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            }
            target.setObjectValue(marR);
        }
    }
    
    @Override
    public void xsetMarR(final STCoordinate32 marR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARR$32);
            }
            target.set(marR);
        }
    }
    
    @Override
    public void unsetMarR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.MARR$32);
        }
    }
    
    @Override
    public Object getMarT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MART$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.MART$34);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetMarT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MART$34);
            if (target == null) {
                target = (STCoordinate32)this.get_default_attribute_value(CTTableCellPropertiesImpl.MART$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMarT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MART$34) != null;
        }
    }
    
    @Override
    public void setMarT(final Object marT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MART$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MART$34);
            }
            target.setObjectValue(marT);
        }
    }
    
    @Override
    public void xsetMarT(final STCoordinate32 marT) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MART$34);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MART$34);
            }
            target.set(marT);
        }
    }
    
    @Override
    public void unsetMarT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.MART$34);
        }
    }
    
    @Override
    public Object getMarB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARB$36);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate32 xgetMarB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            if (target == null) {
                target = (STCoordinate32)this.get_default_attribute_value(CTTableCellPropertiesImpl.MARB$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMarB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARB$36) != null;
        }
    }
    
    @Override
    public void setMarB(final Object marB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            }
            target.setObjectValue(marB);
        }
    }
    
    @Override
    public void xsetMarB(final STCoordinate32 marB) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate32 target = null;
            target = (STCoordinate32)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            if (target == null) {
                target = (STCoordinate32)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.MARB$36);
            }
            target.set(marB);
        }
    }
    
    @Override
    public void unsetMarB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.MARB$36);
        }
    }
    
    @Override
    public STTextVerticalType.Enum getVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.VERT$38);
            }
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
            target = (STTextVerticalType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            if (target == null) {
                target = (STTextVerticalType)this.get_default_attribute_value(CTTableCellPropertiesImpl.VERT$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.VERT$38) != null;
        }
    }
    
    @Override
    public void setVert(final STTextVerticalType.Enum vert) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            }
            target.setEnumValue(vert);
        }
    }
    
    @Override
    public void xsetVert(final STTextVerticalType vert) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextVerticalType target = null;
            target = (STTextVerticalType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            if (target == null) {
                target = (STTextVerticalType)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.VERT$38);
            }
            target.set(vert);
        }
    }
    
    @Override
    public void unsetVert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.VERT$38);
        }
    }
    
    @Override
    public STTextAnchoringType.Enum getAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.ANCHOR$40);
            }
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
            target = (STTextAnchoringType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            if (target == null) {
                target = (STTextAnchoringType)this.get_default_attribute_value(CTTableCellPropertiesImpl.ANCHOR$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40) != null;
        }
    }
    
    @Override
    public void setAnchor(final STTextAnchoringType.Enum anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            }
            target.setEnumValue(anchor);
        }
    }
    
    @Override
    public void xsetAnchor(final STTextAnchoringType anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextAnchoringType target = null;
            target = (STTextAnchoringType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            if (target == null) {
                target = (STTextAnchoringType)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.ANCHOR$40);
            }
            target.set(anchor);
        }
    }
    
    @Override
    public void unsetAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.ANCHOR$40);
        }
    }
    
    @Override
    public boolean getAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.ANCHORCTR$42);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableCellPropertiesImpl.ANCHORCTR$42);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42) != null;
        }
    }
    
    @Override
    public void setAnchorCtr(final boolean anchorCtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            }
            target.setBooleanValue(anchorCtr);
        }
    }
    
    @Override
    public void xsetAnchorCtr(final XmlBoolean anchorCtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.ANCHORCTR$42);
            }
            target.set(anchorCtr);
        }
    }
    
    @Override
    public void unsetAnchorCtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.ANCHORCTR$42);
        }
    }
    
    @Override
    public STTextHorzOverflowType.Enum getHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            }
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
            target = (STTextHorzOverflowType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            if (target == null) {
                target = (STTextHorzOverflowType)this.get_default_attribute_value(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44) != null;
        }
    }
    
    @Override
    public void setHorzOverflow(final STTextHorzOverflowType.Enum horzOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            }
            target.setEnumValue(horzOverflow);
        }
    }
    
    @Override
    public void xsetHorzOverflow(final STTextHorzOverflowType horzOverflow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextHorzOverflowType target = null;
            target = (STTextHorzOverflowType)this.get_store().find_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            if (target == null) {
                target = (STTextHorzOverflowType)this.get_store().add_attribute_user(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
            }
            target.set(horzOverflow);
        }
    }
    
    @Override
    public void unsetHorzOverflow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableCellPropertiesImpl.HORZOVERFLOW$44);
        }
    }
    
    static {
        LNL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnL");
        LNR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnR");
        LNT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnT");
        LNB$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnB");
        LNTLTOBR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnTlToBr");
        LNBLTOTR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnBlToTr");
        CELL3D$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cell3D");
        NOFILL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        BLIPFILL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blipFill");
        PATTFILL$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        GRPFILL$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpFill");
        HEADERS$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "headers");
        EXTLST$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        MARL$30 = new QName("", "marL");
        MARR$32 = new QName("", "marR");
        MART$34 = new QName("", "marT");
        MARB$36 = new QName("", "marB");
        VERT$38 = new QName("", "vert");
        ANCHOR$40 = new QName("", "anchor");
        ANCHORCTR$42 = new QName("", "anchorCtr");
        HORZOVERFLOW$44 = new QName("", "horzOverflow");
    }
}
