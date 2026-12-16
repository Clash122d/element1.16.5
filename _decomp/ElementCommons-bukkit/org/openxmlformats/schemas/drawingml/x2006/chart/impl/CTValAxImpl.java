// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDispUnits;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxisUnit;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCrossBetween;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDouble;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCrosses;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTickLblPos;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTickMark;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumFmt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTitle;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartLines;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxPos;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScaling;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTValAx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTValAxImpl extends XmlComplexContentImpl implements CTValAx
{
    private static final long serialVersionUID = 1L;
    private static final QName AXID$0;
    private static final QName SCALING$2;
    private static final QName DELETE$4;
    private static final QName AXPOS$6;
    private static final QName MAJORGRIDLINES$8;
    private static final QName MINORGRIDLINES$10;
    private static final QName TITLE$12;
    private static final QName NUMFMT$14;
    private static final QName MAJORTICKMARK$16;
    private static final QName MINORTICKMARK$18;
    private static final QName TICKLBLPOS$20;
    private static final QName SPPR$22;
    private static final QName TXPR$24;
    private static final QName CROSSAX$26;
    private static final QName CROSSES$28;
    private static final QName CROSSESAT$30;
    private static final QName CROSSBETWEEN$32;
    private static final QName MAJORUNIT$34;
    private static final QName MINORUNIT$36;
    private static final QName DISPUNITS$38;
    private static final QName EXTLST$40;
    
    public CTValAxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTValAxImpl.AXID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxId(final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTValAxImpl.AXID$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTValAxImpl.AXID$0);
            return target;
        }
    }
    
    @Override
    public CTScaling getScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().find_element_user(CTValAxImpl.SCALING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setScaling(final CTScaling scaling) {
        this.generatedSetterHelperImpl(scaling, CTValAxImpl.SCALING$2, 0, (short)1);
    }
    
    @Override
    public CTScaling addNewScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().add_element_user(CTValAxImpl.SCALING$2);
            return target;
        }
    }
    
    @Override
    public CTBoolean getDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTValAxImpl.DELETE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.DELETE$4) != 0;
        }
    }
    
    @Override
    public void setDelete(final CTBoolean delete) {
        this.generatedSetterHelperImpl(delete, CTValAxImpl.DELETE$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTValAxImpl.DELETE$4);
            return target;
        }
    }
    
    @Override
    public void unsetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.DELETE$4, 0);
        }
    }
    
    @Override
    public CTAxPos getAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().find_element_user(CTValAxImpl.AXPOS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxPos(final CTAxPos axPos) {
        this.generatedSetterHelperImpl(axPos, CTValAxImpl.AXPOS$6, 0, (short)1);
    }
    
    @Override
    public CTAxPos addNewAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().add_element_user(CTValAxImpl.AXPOS$6);
            return target;
        }
    }
    
    @Override
    public CTChartLines getMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTValAxImpl.MAJORGRIDLINES$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MAJORGRIDLINES$8) != 0;
        }
    }
    
    @Override
    public void setMajorGridlines(final CTChartLines majorGridlines) {
        this.generatedSetterHelperImpl(majorGridlines, CTValAxImpl.MAJORGRIDLINES$8, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTValAxImpl.MAJORGRIDLINES$8);
            return target;
        }
    }
    
    @Override
    public void unsetMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MAJORGRIDLINES$8, 0);
        }
    }
    
    @Override
    public CTChartLines getMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTValAxImpl.MINORGRIDLINES$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MINORGRIDLINES$10) != 0;
        }
    }
    
    @Override
    public void setMinorGridlines(final CTChartLines minorGridlines) {
        this.generatedSetterHelperImpl(minorGridlines, CTValAxImpl.MINORGRIDLINES$10, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTValAxImpl.MINORGRIDLINES$10);
            return target;
        }
    }
    
    @Override
    public void unsetMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MINORGRIDLINES$10, 0);
        }
    }
    
    @Override
    public CTTitle getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().find_element_user(CTValAxImpl.TITLE$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.TITLE$12) != 0;
        }
    }
    
    @Override
    public void setTitle(final CTTitle title) {
        this.generatedSetterHelperImpl(title, CTValAxImpl.TITLE$12, 0, (short)1);
    }
    
    @Override
    public CTTitle addNewTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().add_element_user(CTValAxImpl.TITLE$12);
            return target;
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.TITLE$12, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTValAxImpl.NUMFMT$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.NUMFMT$14) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTValAxImpl.NUMFMT$14, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTValAxImpl.NUMFMT$14);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.NUMFMT$14, 0);
        }
    }
    
    @Override
    public CTTickMark getMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTValAxImpl.MAJORTICKMARK$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MAJORTICKMARK$16) != 0;
        }
    }
    
    @Override
    public void setMajorTickMark(final CTTickMark majorTickMark) {
        this.generatedSetterHelperImpl(majorTickMark, CTValAxImpl.MAJORTICKMARK$16, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTValAxImpl.MAJORTICKMARK$16);
            return target;
        }
    }
    
    @Override
    public void unsetMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MAJORTICKMARK$16, 0);
        }
    }
    
    @Override
    public CTTickMark getMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTValAxImpl.MINORTICKMARK$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MINORTICKMARK$18) != 0;
        }
    }
    
    @Override
    public void setMinorTickMark(final CTTickMark minorTickMark) {
        this.generatedSetterHelperImpl(minorTickMark, CTValAxImpl.MINORTICKMARK$18, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTValAxImpl.MINORTICKMARK$18);
            return target;
        }
    }
    
    @Override
    public void unsetMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MINORTICKMARK$18, 0);
        }
    }
    
    @Override
    public CTTickLblPos getTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().find_element_user(CTValAxImpl.TICKLBLPOS$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.TICKLBLPOS$20) != 0;
        }
    }
    
    @Override
    public void setTickLblPos(final CTTickLblPos tickLblPos) {
        this.generatedSetterHelperImpl(tickLblPos, CTValAxImpl.TICKLBLPOS$20, 0, (short)1);
    }
    
    @Override
    public CTTickLblPos addNewTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().add_element_user(CTValAxImpl.TICKLBLPOS$20);
            return target;
        }
    }
    
    @Override
    public void unsetTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.TICKLBLPOS$20, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTValAxImpl.SPPR$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.SPPR$22) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTValAxImpl.SPPR$22, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTValAxImpl.SPPR$22);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.SPPR$22, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTValAxImpl.TXPR$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.TXPR$24) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTValAxImpl.TXPR$24, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTValAxImpl.TXPR$24);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.TXPR$24, 0);
        }
    }
    
    @Override
    public CTUnsignedInt getCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTValAxImpl.CROSSAX$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCrossAx(final CTUnsignedInt crossAx) {
        this.generatedSetterHelperImpl(crossAx, CTValAxImpl.CROSSAX$26, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTValAxImpl.CROSSAX$26);
            return target;
        }
    }
    
    @Override
    public CTCrosses getCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().find_element_user(CTValAxImpl.CROSSES$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.CROSSES$28) != 0;
        }
    }
    
    @Override
    public void setCrosses(final CTCrosses crosses) {
        this.generatedSetterHelperImpl(crosses, CTValAxImpl.CROSSES$28, 0, (short)1);
    }
    
    @Override
    public CTCrosses addNewCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().add_element_user(CTValAxImpl.CROSSES$28);
            return target;
        }
    }
    
    @Override
    public void unsetCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.CROSSES$28, 0);
        }
    }
    
    @Override
    public CTDouble getCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTValAxImpl.CROSSESAT$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.CROSSESAT$30) != 0;
        }
    }
    
    @Override
    public void setCrossesAt(final CTDouble crossesAt) {
        this.generatedSetterHelperImpl(crossesAt, CTValAxImpl.CROSSESAT$30, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTValAxImpl.CROSSESAT$30);
            return target;
        }
    }
    
    @Override
    public void unsetCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.CROSSESAT$30, 0);
        }
    }
    
    @Override
    public CTCrossBetween getCrossBetween() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrossBetween target = null;
            target = (CTCrossBetween)this.get_store().find_element_user(CTValAxImpl.CROSSBETWEEN$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCrossBetween() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.CROSSBETWEEN$32) != 0;
        }
    }
    
    @Override
    public void setCrossBetween(final CTCrossBetween crossBetween) {
        this.generatedSetterHelperImpl(crossBetween, CTValAxImpl.CROSSBETWEEN$32, 0, (short)1);
    }
    
    @Override
    public CTCrossBetween addNewCrossBetween() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrossBetween target = null;
            target = (CTCrossBetween)this.get_store().add_element_user(CTValAxImpl.CROSSBETWEEN$32);
            return target;
        }
    }
    
    @Override
    public void unsetCrossBetween() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.CROSSBETWEEN$32, 0);
        }
    }
    
    @Override
    public CTAxisUnit getMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().find_element_user(CTValAxImpl.MAJORUNIT$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MAJORUNIT$34) != 0;
        }
    }
    
    @Override
    public void setMajorUnit(final CTAxisUnit majorUnit) {
        this.generatedSetterHelperImpl(majorUnit, CTValAxImpl.MAJORUNIT$34, 0, (short)1);
    }
    
    @Override
    public CTAxisUnit addNewMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().add_element_user(CTValAxImpl.MAJORUNIT$34);
            return target;
        }
    }
    
    @Override
    public void unsetMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MAJORUNIT$34, 0);
        }
    }
    
    @Override
    public CTAxisUnit getMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().find_element_user(CTValAxImpl.MINORUNIT$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.MINORUNIT$36) != 0;
        }
    }
    
    @Override
    public void setMinorUnit(final CTAxisUnit minorUnit) {
        this.generatedSetterHelperImpl(minorUnit, CTValAxImpl.MINORUNIT$36, 0, (short)1);
    }
    
    @Override
    public CTAxisUnit addNewMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().add_element_user(CTValAxImpl.MINORUNIT$36);
            return target;
        }
    }
    
    @Override
    public void unsetMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.MINORUNIT$36, 0);
        }
    }
    
    @Override
    public CTDispUnits getDispUnits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDispUnits target = null;
            target = (CTDispUnits)this.get_store().find_element_user(CTValAxImpl.DISPUNITS$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDispUnits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTValAxImpl.DISPUNITS$38) != 0;
        }
    }
    
    @Override
    public void setDispUnits(final CTDispUnits dispUnits) {
        this.generatedSetterHelperImpl((XmlObject)dispUnits, CTValAxImpl.DISPUNITS$38, 0, (short)1);
    }
    
    @Override
    public CTDispUnits addNewDispUnits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDispUnits target = null;
            target = (CTDispUnits)this.get_store().add_element_user(CTValAxImpl.DISPUNITS$38);
            return target;
        }
    }
    
    @Override
    public void unsetDispUnits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.DISPUNITS$38, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTValAxImpl.EXTLST$40, 0);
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
            return this.get_store().count_elements(CTValAxImpl.EXTLST$40) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTValAxImpl.EXTLST$40, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTValAxImpl.EXTLST$40);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTValAxImpl.EXTLST$40, 0);
        }
    }
    
    static {
        AXID$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axId");
        SCALING$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "scaling");
        DELETE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "delete");
        AXPOS$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "axPos");
        MAJORGRIDLINES$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "majorGridlines");
        MINORGRIDLINES$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minorGridlines");
        TITLE$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "title");
        NUMFMT$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numFmt");
        MAJORTICKMARK$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "majorTickMark");
        MINORTICKMARK$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minorTickMark");
        TICKLBLPOS$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tickLblPos");
        SPPR$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        TXPR$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        CROSSAX$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "crossAx");
        CROSSES$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "crosses");
        CROSSESAT$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "crossesAt");
        CROSSBETWEEN$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "crossBetween");
        MAJORUNIT$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "majorUnit");
        MINORUNIT$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minorUnit");
        DISPUNITS$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dispUnits");
        EXTLST$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
