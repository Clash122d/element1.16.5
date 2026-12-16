// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STPenAlignment;
import org.openxmlformats.schemas.drawingml.x2006.main.STCompoundLine;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineCap;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineWidth;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineEndProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineJoinMiterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineJoinBevel;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineJoinRound;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDashStopList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetLineDashProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLinePropertiesImpl extends XmlComplexContentImpl implements CTLineProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName NOFILL$0;
    private static final QName SOLIDFILL$2;
    private static final QName GRADFILL$4;
    private static final QName PATTFILL$6;
    private static final QName PRSTDASH$8;
    private static final QName CUSTDASH$10;
    private static final QName ROUND$12;
    private static final QName BEVEL$14;
    private static final QName MITER$16;
    private static final QName HEADEND$18;
    private static final QName TAILEND$20;
    private static final QName EXTLST$22;
    private static final QName W$24;
    private static final QName CAP$26;
    private static final QName CMPD$28;
    private static final QName ALGN$30;
    
    public CTLinePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNoFillProperties getNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTLinePropertiesImpl.NOFILL$0, 0);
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
            return this.get_store().count_elements(CTLinePropertiesImpl.NOFILL$0) != 0;
        }
    }
    
    @Override
    public void setNoFill(final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTLinePropertiesImpl.NOFILL$0, 0, (short)1);
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTLinePropertiesImpl.NOFILL$0);
            return target;
        }
    }
    
    @Override
    public void unsetNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.NOFILL$0, 0);
        }
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTLinePropertiesImpl.SOLIDFILL$2, 0);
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
            return this.get_store().count_elements(CTLinePropertiesImpl.SOLIDFILL$2) != 0;
        }
    }
    
    @Override
    public void setSolidFill(final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTLinePropertiesImpl.SOLIDFILL$2, 0, (short)1);
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTLinePropertiesImpl.SOLIDFILL$2);
            return target;
        }
    }
    
    @Override
    public void unsetSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.SOLIDFILL$2, 0);
        }
    }
    
    @Override
    public CTGradientFillProperties getGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTLinePropertiesImpl.GRADFILL$4, 0);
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
            return this.get_store().count_elements(CTLinePropertiesImpl.GRADFILL$4) != 0;
        }
    }
    
    @Override
    public void setGradFill(final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTLinePropertiesImpl.GRADFILL$4, 0, (short)1);
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTLinePropertiesImpl.GRADFILL$4);
            return target;
        }
    }
    
    @Override
    public void unsetGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.GRADFILL$4, 0);
        }
    }
    
    @Override
    public CTPatternFillProperties getPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTLinePropertiesImpl.PATTFILL$6, 0);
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
            return this.get_store().count_elements(CTLinePropertiesImpl.PATTFILL$6) != 0;
        }
    }
    
    @Override
    public void setPattFill(final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTLinePropertiesImpl.PATTFILL$6, 0, (short)1);
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTLinePropertiesImpl.PATTFILL$6);
            return target;
        }
    }
    
    @Override
    public void unsetPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.PATTFILL$6, 0);
        }
    }
    
    @Override
    public CTPresetLineDashProperties getPrstDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetLineDashProperties target = null;
            target = (CTPresetLineDashProperties)this.get_store().find_element_user(CTLinePropertiesImpl.PRSTDASH$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrstDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.PRSTDASH$8) != 0;
        }
    }
    
    @Override
    public void setPrstDash(final CTPresetLineDashProperties prstDash) {
        this.generatedSetterHelperImpl(prstDash, CTLinePropertiesImpl.PRSTDASH$8, 0, (short)1);
    }
    
    @Override
    public CTPresetLineDashProperties addNewPrstDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetLineDashProperties target = null;
            target = (CTPresetLineDashProperties)this.get_store().add_element_user(CTLinePropertiesImpl.PRSTDASH$8);
            return target;
        }
    }
    
    @Override
    public void unsetPrstDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.PRSTDASH$8, 0);
        }
    }
    
    @Override
    public CTDashStopList getCustDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDashStopList target = null;
            target = (CTDashStopList)this.get_store().find_element_user(CTLinePropertiesImpl.CUSTDASH$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.CUSTDASH$10) != 0;
        }
    }
    
    @Override
    public void setCustDash(final CTDashStopList custDash) {
        this.generatedSetterHelperImpl(custDash, CTLinePropertiesImpl.CUSTDASH$10, 0, (short)1);
    }
    
    @Override
    public CTDashStopList addNewCustDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDashStopList target = null;
            target = (CTDashStopList)this.get_store().add_element_user(CTLinePropertiesImpl.CUSTDASH$10);
            return target;
        }
    }
    
    @Override
    public void unsetCustDash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.CUSTDASH$10, 0);
        }
    }
    
    @Override
    public CTLineJoinRound getRound() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinRound target = null;
            target = (CTLineJoinRound)this.get_store().find_element_user(CTLinePropertiesImpl.ROUND$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRound() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.ROUND$12) != 0;
        }
    }
    
    @Override
    public void setRound(final CTLineJoinRound round) {
        this.generatedSetterHelperImpl(round, CTLinePropertiesImpl.ROUND$12, 0, (short)1);
    }
    
    @Override
    public CTLineJoinRound addNewRound() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinRound target = null;
            target = (CTLineJoinRound)this.get_store().add_element_user(CTLinePropertiesImpl.ROUND$12);
            return target;
        }
    }
    
    @Override
    public void unsetRound() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.ROUND$12, 0);
        }
    }
    
    @Override
    public CTLineJoinBevel getBevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinBevel target = null;
            target = (CTLineJoinBevel)this.get_store().find_element_user(CTLinePropertiesImpl.BEVEL$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.BEVEL$14) != 0;
        }
    }
    
    @Override
    public void setBevel(final CTLineJoinBevel bevel) {
        this.generatedSetterHelperImpl(bevel, CTLinePropertiesImpl.BEVEL$14, 0, (short)1);
    }
    
    @Override
    public CTLineJoinBevel addNewBevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinBevel target = null;
            target = (CTLineJoinBevel)this.get_store().add_element_user(CTLinePropertiesImpl.BEVEL$14);
            return target;
        }
    }
    
    @Override
    public void unsetBevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.BEVEL$14, 0);
        }
    }
    
    @Override
    public CTLineJoinMiterProperties getMiter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinMiterProperties target = null;
            target = (CTLineJoinMiterProperties)this.get_store().find_element_user(CTLinePropertiesImpl.MITER$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMiter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.MITER$16) != 0;
        }
    }
    
    @Override
    public void setMiter(final CTLineJoinMiterProperties miter) {
        this.generatedSetterHelperImpl(miter, CTLinePropertiesImpl.MITER$16, 0, (short)1);
    }
    
    @Override
    public CTLineJoinMiterProperties addNewMiter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineJoinMiterProperties target = null;
            target = (CTLineJoinMiterProperties)this.get_store().add_element_user(CTLinePropertiesImpl.MITER$16);
            return target;
        }
    }
    
    @Override
    public void unsetMiter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.MITER$16, 0);
        }
    }
    
    @Override
    public CTLineEndProperties getHeadEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineEndProperties target = null;
            target = (CTLineEndProperties)this.get_store().find_element_user(CTLinePropertiesImpl.HEADEND$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeadEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.HEADEND$18) != 0;
        }
    }
    
    @Override
    public void setHeadEnd(final CTLineEndProperties headEnd) {
        this.generatedSetterHelperImpl(headEnd, CTLinePropertiesImpl.HEADEND$18, 0, (short)1);
    }
    
    @Override
    public CTLineEndProperties addNewHeadEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineEndProperties target = null;
            target = (CTLineEndProperties)this.get_store().add_element_user(CTLinePropertiesImpl.HEADEND$18);
            return target;
        }
    }
    
    @Override
    public void unsetHeadEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.HEADEND$18, 0);
        }
    }
    
    @Override
    public CTLineEndProperties getTailEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineEndProperties target = null;
            target = (CTLineEndProperties)this.get_store().find_element_user(CTLinePropertiesImpl.TAILEND$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTailEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLinePropertiesImpl.TAILEND$20) != 0;
        }
    }
    
    @Override
    public void setTailEnd(final CTLineEndProperties tailEnd) {
        this.generatedSetterHelperImpl(tailEnd, CTLinePropertiesImpl.TAILEND$20, 0, (short)1);
    }
    
    @Override
    public CTLineEndProperties addNewTailEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineEndProperties target = null;
            target = (CTLineEndProperties)this.get_store().add_element_user(CTLinePropertiesImpl.TAILEND$20);
            return target;
        }
    }
    
    @Override
    public void unsetTailEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.TAILEND$20, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTLinePropertiesImpl.EXTLST$22, 0);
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
            return this.get_store().count_elements(CTLinePropertiesImpl.EXTLST$22) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLinePropertiesImpl.EXTLST$22, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTLinePropertiesImpl.EXTLST$22);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLinePropertiesImpl.EXTLST$22, 0);
        }
    }
    
    @Override
    public int getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.W$24);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STLineWidth xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineWidth target = null;
            target = (STLineWidth)this.get_store().find_attribute_user(CTLinePropertiesImpl.W$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinePropertiesImpl.W$24) != null;
        }
    }
    
    @Override
    public void setW(final int w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.W$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinePropertiesImpl.W$24);
            }
            target.setIntValue(w);
        }
    }
    
    @Override
    public void xsetW(final STLineWidth w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineWidth target = null;
            target = (STLineWidth)this.get_store().find_attribute_user(CTLinePropertiesImpl.W$24);
            if (target == null) {
                target = (STLineWidth)this.get_store().add_attribute_user(CTLinePropertiesImpl.W$24);
            }
            target.set(w);
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinePropertiesImpl.W$24);
        }
    }
    
    @Override
    public STLineCap.Enum getCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.CAP$26);
            if (target == null) {
                return null;
            }
            return (STLineCap.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STLineCap xgetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineCap target = null;
            target = (STLineCap)this.get_store().find_attribute_user(CTLinePropertiesImpl.CAP$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinePropertiesImpl.CAP$26) != null;
        }
    }
    
    @Override
    public void setCap(final STLineCap.Enum cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.CAP$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinePropertiesImpl.CAP$26);
            }
            target.setEnumValue(cap);
        }
    }
    
    @Override
    public void xsetCap(final STLineCap cap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLineCap target = null;
            target = (STLineCap)this.get_store().find_attribute_user(CTLinePropertiesImpl.CAP$26);
            if (target == null) {
                target = (STLineCap)this.get_store().add_attribute_user(CTLinePropertiesImpl.CAP$26);
            }
            target.set(cap);
        }
    }
    
    @Override
    public void unsetCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinePropertiesImpl.CAP$26);
        }
    }
    
    @Override
    public STCompoundLine.Enum getCmpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.CMPD$28);
            if (target == null) {
                return null;
            }
            return (STCompoundLine.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCompoundLine xgetCmpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCompoundLine target = null;
            target = (STCompoundLine)this.get_store().find_attribute_user(CTLinePropertiesImpl.CMPD$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetCmpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinePropertiesImpl.CMPD$28) != null;
        }
    }
    
    @Override
    public void setCmpd(final STCompoundLine.Enum cmpd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.CMPD$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinePropertiesImpl.CMPD$28);
            }
            target.setEnumValue(cmpd);
        }
    }
    
    @Override
    public void xsetCmpd(final STCompoundLine cmpd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCompoundLine target = null;
            target = (STCompoundLine)this.get_store().find_attribute_user(CTLinePropertiesImpl.CMPD$28);
            if (target == null) {
                target = (STCompoundLine)this.get_store().add_attribute_user(CTLinePropertiesImpl.CMPD$28);
            }
            target.set(cmpd);
        }
    }
    
    @Override
    public void unsetCmpd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinePropertiesImpl.CMPD$28);
        }
    }
    
    @Override
    public STPenAlignment.Enum getAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.ALGN$30);
            if (target == null) {
                return null;
            }
            return (STPenAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPenAlignment xgetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPenAlignment target = null;
            target = (STPenAlignment)this.get_store().find_attribute_user(CTLinePropertiesImpl.ALGN$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLinePropertiesImpl.ALGN$30) != null;
        }
    }
    
    @Override
    public void setAlgn(final STPenAlignment.Enum algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLinePropertiesImpl.ALGN$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLinePropertiesImpl.ALGN$30);
            }
            target.setEnumValue(algn);
        }
    }
    
    @Override
    public void xsetAlgn(final STPenAlignment algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPenAlignment target = null;
            target = (STPenAlignment)this.get_store().find_attribute_user(CTLinePropertiesImpl.ALGN$30);
            if (target == null) {
                target = (STPenAlignment)this.get_store().add_attribute_user(CTLinePropertiesImpl.ALGN$30);
            }
            target.set(algn);
        }
    }
    
    @Override
    public void unsetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLinePropertiesImpl.ALGN$30);
        }
    }
    
    static {
        NOFILL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        PATTFILL$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        PRSTDASH$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstDash");
        CUSTDASH$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "custDash");
        ROUND$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "round");
        BEVEL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bevel");
        MITER$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "miter");
        HEADEND$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "headEnd");
        TAILEND$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tailEnd");
        EXTLST$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        W$24 = new QName("", "w");
        CAP$26 = new QName("", "cap");
        CMPD$28 = new QName("", "cmpd");
        ALGN$30 = new QName("", "algn");
    }
}
