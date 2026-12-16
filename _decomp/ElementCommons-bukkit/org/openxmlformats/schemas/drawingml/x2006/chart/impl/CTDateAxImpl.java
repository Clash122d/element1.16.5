// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxisUnit;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTimeUnit;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLblOffset;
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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDateAx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDateAxImpl extends XmlComplexContentImpl implements CTDateAx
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
    private static final QName AUTO$32;
    private static final QName LBLOFFSET$34;
    private static final QName BASETIMEUNIT$36;
    private static final QName MAJORUNIT$38;
    private static final QName MAJORTIMEUNIT$40;
    private static final QName MINORUNIT$42;
    private static final QName MINORTIMEUNIT$44;
    private static final QName EXTLST$46;
    
    public CTDateAxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTDateAxImpl.AXID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxId(final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTDateAxImpl.AXID$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTDateAxImpl.AXID$0);
            return target;
        }
    }
    
    @Override
    public CTScaling getScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().find_element_user(CTDateAxImpl.SCALING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setScaling(final CTScaling scaling) {
        this.generatedSetterHelperImpl(scaling, CTDateAxImpl.SCALING$2, 0, (short)1);
    }
    
    @Override
    public CTScaling addNewScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().add_element_user(CTDateAxImpl.SCALING$2);
            return target;
        }
    }
    
    @Override
    public CTBoolean getDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDateAxImpl.DELETE$4, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.DELETE$4) != 0;
        }
    }
    
    @Override
    public void setDelete(final CTBoolean delete) {
        this.generatedSetterHelperImpl(delete, CTDateAxImpl.DELETE$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDateAxImpl.DELETE$4);
            return target;
        }
    }
    
    @Override
    public void unsetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.DELETE$4, 0);
        }
    }
    
    @Override
    public CTAxPos getAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().find_element_user(CTDateAxImpl.AXPOS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxPos(final CTAxPos axPos) {
        this.generatedSetterHelperImpl(axPos, CTDateAxImpl.AXPOS$6, 0, (short)1);
    }
    
    @Override
    public CTAxPos addNewAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().add_element_user(CTDateAxImpl.AXPOS$6);
            return target;
        }
    }
    
    @Override
    public CTChartLines getMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTDateAxImpl.MAJORGRIDLINES$8, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MAJORGRIDLINES$8) != 0;
        }
    }
    
    @Override
    public void setMajorGridlines(final CTChartLines majorGridlines) {
        this.generatedSetterHelperImpl(majorGridlines, CTDateAxImpl.MAJORGRIDLINES$8, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTDateAxImpl.MAJORGRIDLINES$8);
            return target;
        }
    }
    
    @Override
    public void unsetMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MAJORGRIDLINES$8, 0);
        }
    }
    
    @Override
    public CTChartLines getMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTDateAxImpl.MINORGRIDLINES$10, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MINORGRIDLINES$10) != 0;
        }
    }
    
    @Override
    public void setMinorGridlines(final CTChartLines minorGridlines) {
        this.generatedSetterHelperImpl(minorGridlines, CTDateAxImpl.MINORGRIDLINES$10, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTDateAxImpl.MINORGRIDLINES$10);
            return target;
        }
    }
    
    @Override
    public void unsetMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MINORGRIDLINES$10, 0);
        }
    }
    
    @Override
    public CTTitle getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().find_element_user(CTDateAxImpl.TITLE$12, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.TITLE$12) != 0;
        }
    }
    
    @Override
    public void setTitle(final CTTitle title) {
        this.generatedSetterHelperImpl(title, CTDateAxImpl.TITLE$12, 0, (short)1);
    }
    
    @Override
    public CTTitle addNewTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().add_element_user(CTDateAxImpl.TITLE$12);
            return target;
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.TITLE$12, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTDateAxImpl.NUMFMT$14, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.NUMFMT$14) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTDateAxImpl.NUMFMT$14, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTDateAxImpl.NUMFMT$14);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.NUMFMT$14, 0);
        }
    }
    
    @Override
    public CTTickMark getMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTDateAxImpl.MAJORTICKMARK$16, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MAJORTICKMARK$16) != 0;
        }
    }
    
    @Override
    public void setMajorTickMark(final CTTickMark majorTickMark) {
        this.generatedSetterHelperImpl(majorTickMark, CTDateAxImpl.MAJORTICKMARK$16, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTDateAxImpl.MAJORTICKMARK$16);
            return target;
        }
    }
    
    @Override
    public void unsetMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MAJORTICKMARK$16, 0);
        }
    }
    
    @Override
    public CTTickMark getMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTDateAxImpl.MINORTICKMARK$18, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MINORTICKMARK$18) != 0;
        }
    }
    
    @Override
    public void setMinorTickMark(final CTTickMark minorTickMark) {
        this.generatedSetterHelperImpl(minorTickMark, CTDateAxImpl.MINORTICKMARK$18, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTDateAxImpl.MINORTICKMARK$18);
            return target;
        }
    }
    
    @Override
    public void unsetMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MINORTICKMARK$18, 0);
        }
    }
    
    @Override
    public CTTickLblPos getTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().find_element_user(CTDateAxImpl.TICKLBLPOS$20, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.TICKLBLPOS$20) != 0;
        }
    }
    
    @Override
    public void setTickLblPos(final CTTickLblPos tickLblPos) {
        this.generatedSetterHelperImpl(tickLblPos, CTDateAxImpl.TICKLBLPOS$20, 0, (short)1);
    }
    
    @Override
    public CTTickLblPos addNewTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().add_element_user(CTDateAxImpl.TICKLBLPOS$20);
            return target;
        }
    }
    
    @Override
    public void unsetTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.TICKLBLPOS$20, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTDateAxImpl.SPPR$22, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.SPPR$22) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTDateAxImpl.SPPR$22, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTDateAxImpl.SPPR$22);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.SPPR$22, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTDateAxImpl.TXPR$24, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.TXPR$24) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTDateAxImpl.TXPR$24, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTDateAxImpl.TXPR$24);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.TXPR$24, 0);
        }
    }
    
    @Override
    public CTUnsignedInt getCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTDateAxImpl.CROSSAX$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCrossAx(final CTUnsignedInt crossAx) {
        this.generatedSetterHelperImpl(crossAx, CTDateAxImpl.CROSSAX$26, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTDateAxImpl.CROSSAX$26);
            return target;
        }
    }
    
    @Override
    public CTCrosses getCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().find_element_user(CTDateAxImpl.CROSSES$28, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.CROSSES$28) != 0;
        }
    }
    
    @Override
    public void setCrosses(final CTCrosses crosses) {
        this.generatedSetterHelperImpl(crosses, CTDateAxImpl.CROSSES$28, 0, (short)1);
    }
    
    @Override
    public CTCrosses addNewCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().add_element_user(CTDateAxImpl.CROSSES$28);
            return target;
        }
    }
    
    @Override
    public void unsetCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.CROSSES$28, 0);
        }
    }
    
    @Override
    public CTDouble getCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTDateAxImpl.CROSSESAT$30, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.CROSSESAT$30) != 0;
        }
    }
    
    @Override
    public void setCrossesAt(final CTDouble crossesAt) {
        this.generatedSetterHelperImpl(crossesAt, CTDateAxImpl.CROSSESAT$30, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTDateAxImpl.CROSSESAT$30);
            return target;
        }
    }
    
    @Override
    public void unsetCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.CROSSESAT$30, 0);
        }
    }
    
    @Override
    public CTBoolean getAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDateAxImpl.AUTO$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDateAxImpl.AUTO$32) != 0;
        }
    }
    
    @Override
    public void setAuto(final CTBoolean auto) {
        this.generatedSetterHelperImpl(auto, CTDateAxImpl.AUTO$32, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDateAxImpl.AUTO$32);
            return target;
        }
    }
    
    @Override
    public void unsetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.AUTO$32, 0);
        }
    }
    
    @Override
    public CTLblOffset getLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblOffset target = null;
            target = (CTLblOffset)this.get_store().find_element_user(CTDateAxImpl.LBLOFFSET$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDateAxImpl.LBLOFFSET$34) != 0;
        }
    }
    
    @Override
    public void setLblOffset(final CTLblOffset lblOffset) {
        this.generatedSetterHelperImpl((XmlObject)lblOffset, CTDateAxImpl.LBLOFFSET$34, 0, (short)1);
    }
    
    @Override
    public CTLblOffset addNewLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblOffset target = null;
            target = (CTLblOffset)this.get_store().add_element_user(CTDateAxImpl.LBLOFFSET$34);
            return target;
        }
    }
    
    @Override
    public void unsetLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.LBLOFFSET$34, 0);
        }
    }
    
    @Override
    public CTTimeUnit getBaseTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().find_element_user(CTDateAxImpl.BASETIMEUNIT$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDateAxImpl.BASETIMEUNIT$36) != 0;
        }
    }
    
    @Override
    public void setBaseTimeUnit(final CTTimeUnit baseTimeUnit) {
        this.generatedSetterHelperImpl((XmlObject)baseTimeUnit, CTDateAxImpl.BASETIMEUNIT$36, 0, (short)1);
    }
    
    @Override
    public CTTimeUnit addNewBaseTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().add_element_user(CTDateAxImpl.BASETIMEUNIT$36);
            return target;
        }
    }
    
    @Override
    public void unsetBaseTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.BASETIMEUNIT$36, 0);
        }
    }
    
    @Override
    public CTAxisUnit getMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().find_element_user(CTDateAxImpl.MAJORUNIT$38, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MAJORUNIT$38) != 0;
        }
    }
    
    @Override
    public void setMajorUnit(final CTAxisUnit majorUnit) {
        this.generatedSetterHelperImpl(majorUnit, CTDateAxImpl.MAJORUNIT$38, 0, (short)1);
    }
    
    @Override
    public CTAxisUnit addNewMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().add_element_user(CTDateAxImpl.MAJORUNIT$38);
            return target;
        }
    }
    
    @Override
    public void unsetMajorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MAJORUNIT$38, 0);
        }
    }
    
    @Override
    public CTTimeUnit getMajorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().find_element_user(CTDateAxImpl.MAJORTIMEUNIT$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMajorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDateAxImpl.MAJORTIMEUNIT$40) != 0;
        }
    }
    
    @Override
    public void setMajorTimeUnit(final CTTimeUnit majorTimeUnit) {
        this.generatedSetterHelperImpl((XmlObject)majorTimeUnit, CTDateAxImpl.MAJORTIMEUNIT$40, 0, (short)1);
    }
    
    @Override
    public CTTimeUnit addNewMajorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().add_element_user(CTDateAxImpl.MAJORTIMEUNIT$40);
            return target;
        }
    }
    
    @Override
    public void unsetMajorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MAJORTIMEUNIT$40, 0);
        }
    }
    
    @Override
    public CTAxisUnit getMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().find_element_user(CTDateAxImpl.MINORUNIT$42, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.MINORUNIT$42) != 0;
        }
    }
    
    @Override
    public void setMinorUnit(final CTAxisUnit minorUnit) {
        this.generatedSetterHelperImpl(minorUnit, CTDateAxImpl.MINORUNIT$42, 0, (short)1);
    }
    
    @Override
    public CTAxisUnit addNewMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxisUnit target = null;
            target = (CTAxisUnit)this.get_store().add_element_user(CTDateAxImpl.MINORUNIT$42);
            return target;
        }
    }
    
    @Override
    public void unsetMinorUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MINORUNIT$42, 0);
        }
    }
    
    @Override
    public CTTimeUnit getMinorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().find_element_user(CTDateAxImpl.MINORTIMEUNIT$44, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDateAxImpl.MINORTIMEUNIT$44) != 0;
        }
    }
    
    @Override
    public void setMinorTimeUnit(final CTTimeUnit minorTimeUnit) {
        this.generatedSetterHelperImpl((XmlObject)minorTimeUnit, CTDateAxImpl.MINORTIMEUNIT$44, 0, (short)1);
    }
    
    @Override
    public CTTimeUnit addNewMinorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTimeUnit target = null;
            target = (CTTimeUnit)this.get_store().add_element_user(CTDateAxImpl.MINORTIMEUNIT$44);
            return target;
        }
    }
    
    @Override
    public void unsetMinorTimeUnit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.MINORTIMEUNIT$44, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTDateAxImpl.EXTLST$46, 0);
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
            return this.get_store().count_elements(CTDateAxImpl.EXTLST$46) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTDateAxImpl.EXTLST$46, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTDateAxImpl.EXTLST$46);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDateAxImpl.EXTLST$46, 0);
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
        AUTO$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "auto");
        LBLOFFSET$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lblOffset");
        BASETIMEUNIT$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "baseTimeUnit");
        MAJORUNIT$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "majorUnit");
        MAJORTIMEUNIT$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "majorTimeUnit");
        MINORUNIT$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minorUnit");
        MINORTIMEUNIT$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minorTimeUnit");
        EXTLST$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
