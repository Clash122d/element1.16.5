// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSkip;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLblOffset;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLblAlgn;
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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCatAx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCatAxImpl extends XmlComplexContentImpl implements CTCatAx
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
    private static final QName LBLALGN$34;
    private static final QName LBLOFFSET$36;
    private static final QName TICKLBLSKIP$38;
    private static final QName TICKMARKSKIP$40;
    private static final QName NOMULTILVLLBL$42;
    private static final QName EXTLST$44;
    
    public CTCatAxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTCatAxImpl.AXID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxId(final CTUnsignedInt axId) {
        this.generatedSetterHelperImpl(axId, CTCatAxImpl.AXID$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewAxId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTCatAxImpl.AXID$0);
            return target;
        }
    }
    
    @Override
    public CTScaling getScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().find_element_user(CTCatAxImpl.SCALING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setScaling(final CTScaling scaling) {
        this.generatedSetterHelperImpl(scaling, CTCatAxImpl.SCALING$2, 0, (short)1);
    }
    
    @Override
    public CTScaling addNewScaling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScaling target = null;
            target = (CTScaling)this.get_store().add_element_user(CTCatAxImpl.SCALING$2);
            return target;
        }
    }
    
    @Override
    public CTBoolean getDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTCatAxImpl.DELETE$4, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.DELETE$4) != 0;
        }
    }
    
    @Override
    public void setDelete(final CTBoolean delete) {
        this.generatedSetterHelperImpl(delete, CTCatAxImpl.DELETE$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTCatAxImpl.DELETE$4);
            return target;
        }
    }
    
    @Override
    public void unsetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.DELETE$4, 0);
        }
    }
    
    @Override
    public CTAxPos getAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().find_element_user(CTCatAxImpl.AXPOS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAxPos(final CTAxPos axPos) {
        this.generatedSetterHelperImpl(axPos, CTCatAxImpl.AXPOS$6, 0, (short)1);
    }
    
    @Override
    public CTAxPos addNewAxPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxPos target = null;
            target = (CTAxPos)this.get_store().add_element_user(CTCatAxImpl.AXPOS$6);
            return target;
        }
    }
    
    @Override
    public CTChartLines getMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTCatAxImpl.MAJORGRIDLINES$8, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.MAJORGRIDLINES$8) != 0;
        }
    }
    
    @Override
    public void setMajorGridlines(final CTChartLines majorGridlines) {
        this.generatedSetterHelperImpl(majorGridlines, CTCatAxImpl.MAJORGRIDLINES$8, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTCatAxImpl.MAJORGRIDLINES$8);
            return target;
        }
    }
    
    @Override
    public void unsetMajorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.MAJORGRIDLINES$8, 0);
        }
    }
    
    @Override
    public CTChartLines getMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTCatAxImpl.MINORGRIDLINES$10, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.MINORGRIDLINES$10) != 0;
        }
    }
    
    @Override
    public void setMinorGridlines(final CTChartLines minorGridlines) {
        this.generatedSetterHelperImpl(minorGridlines, CTCatAxImpl.MINORGRIDLINES$10, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTCatAxImpl.MINORGRIDLINES$10);
            return target;
        }
    }
    
    @Override
    public void unsetMinorGridlines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.MINORGRIDLINES$10, 0);
        }
    }
    
    @Override
    public CTTitle getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().find_element_user(CTCatAxImpl.TITLE$12, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.TITLE$12) != 0;
        }
    }
    
    @Override
    public void setTitle(final CTTitle title) {
        this.generatedSetterHelperImpl(title, CTCatAxImpl.TITLE$12, 0, (short)1);
    }
    
    @Override
    public CTTitle addNewTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTitle target = null;
            target = (CTTitle)this.get_store().add_element_user(CTCatAxImpl.TITLE$12);
            return target;
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.TITLE$12, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTCatAxImpl.NUMFMT$14, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.NUMFMT$14) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTCatAxImpl.NUMFMT$14, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTCatAxImpl.NUMFMT$14);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.NUMFMT$14, 0);
        }
    }
    
    @Override
    public CTTickMark getMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTCatAxImpl.MAJORTICKMARK$16, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.MAJORTICKMARK$16) != 0;
        }
    }
    
    @Override
    public void setMajorTickMark(final CTTickMark majorTickMark) {
        this.generatedSetterHelperImpl(majorTickMark, CTCatAxImpl.MAJORTICKMARK$16, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTCatAxImpl.MAJORTICKMARK$16);
            return target;
        }
    }
    
    @Override
    public void unsetMajorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.MAJORTICKMARK$16, 0);
        }
    }
    
    @Override
    public CTTickMark getMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().find_element_user(CTCatAxImpl.MINORTICKMARK$18, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.MINORTICKMARK$18) != 0;
        }
    }
    
    @Override
    public void setMinorTickMark(final CTTickMark minorTickMark) {
        this.generatedSetterHelperImpl(minorTickMark, CTCatAxImpl.MINORTICKMARK$18, 0, (short)1);
    }
    
    @Override
    public CTTickMark addNewMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickMark target = null;
            target = (CTTickMark)this.get_store().add_element_user(CTCatAxImpl.MINORTICKMARK$18);
            return target;
        }
    }
    
    @Override
    public void unsetMinorTickMark() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.MINORTICKMARK$18, 0);
        }
    }
    
    @Override
    public CTTickLblPos getTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().find_element_user(CTCatAxImpl.TICKLBLPOS$20, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.TICKLBLPOS$20) != 0;
        }
    }
    
    @Override
    public void setTickLblPos(final CTTickLblPos tickLblPos) {
        this.generatedSetterHelperImpl(tickLblPos, CTCatAxImpl.TICKLBLPOS$20, 0, (short)1);
    }
    
    @Override
    public CTTickLblPos addNewTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTickLblPos target = null;
            target = (CTTickLblPos)this.get_store().add_element_user(CTCatAxImpl.TICKLBLPOS$20);
            return target;
        }
    }
    
    @Override
    public void unsetTickLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.TICKLBLPOS$20, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTCatAxImpl.SPPR$22, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.SPPR$22) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTCatAxImpl.SPPR$22, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTCatAxImpl.SPPR$22);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.SPPR$22, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTCatAxImpl.TXPR$24, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.TXPR$24) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTCatAxImpl.TXPR$24, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTCatAxImpl.TXPR$24);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.TXPR$24, 0);
        }
    }
    
    @Override
    public CTUnsignedInt getCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTCatAxImpl.CROSSAX$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCrossAx(final CTUnsignedInt crossAx) {
        this.generatedSetterHelperImpl(crossAx, CTCatAxImpl.CROSSAX$26, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewCrossAx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTCatAxImpl.CROSSAX$26);
            return target;
        }
    }
    
    @Override
    public CTCrosses getCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().find_element_user(CTCatAxImpl.CROSSES$28, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.CROSSES$28) != 0;
        }
    }
    
    @Override
    public void setCrosses(final CTCrosses crosses) {
        this.generatedSetterHelperImpl(crosses, CTCatAxImpl.CROSSES$28, 0, (short)1);
    }
    
    @Override
    public CTCrosses addNewCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCrosses target = null;
            target = (CTCrosses)this.get_store().add_element_user(CTCatAxImpl.CROSSES$28);
            return target;
        }
    }
    
    @Override
    public void unsetCrosses() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.CROSSES$28, 0);
        }
    }
    
    @Override
    public CTDouble getCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTCatAxImpl.CROSSESAT$30, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.CROSSESAT$30) != 0;
        }
    }
    
    @Override
    public void setCrossesAt(final CTDouble crossesAt) {
        this.generatedSetterHelperImpl(crossesAt, CTCatAxImpl.CROSSESAT$30, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTCatAxImpl.CROSSESAT$30);
            return target;
        }
    }
    
    @Override
    public void unsetCrossesAt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.CROSSESAT$30, 0);
        }
    }
    
    @Override
    public CTBoolean getAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTCatAxImpl.AUTO$32, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.AUTO$32) != 0;
        }
    }
    
    @Override
    public void setAuto(final CTBoolean auto) {
        this.generatedSetterHelperImpl(auto, CTCatAxImpl.AUTO$32, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTCatAxImpl.AUTO$32);
            return target;
        }
    }
    
    @Override
    public void unsetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.AUTO$32, 0);
        }
    }
    
    @Override
    public CTLblAlgn getLblAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblAlgn target = null;
            target = (CTLblAlgn)this.get_store().find_element_user(CTCatAxImpl.LBLALGN$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLblAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCatAxImpl.LBLALGN$34) != 0;
        }
    }
    
    @Override
    public void setLblAlgn(final CTLblAlgn lblAlgn) {
        this.generatedSetterHelperImpl(lblAlgn, CTCatAxImpl.LBLALGN$34, 0, (short)1);
    }
    
    @Override
    public CTLblAlgn addNewLblAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblAlgn target = null;
            target = (CTLblAlgn)this.get_store().add_element_user(CTCatAxImpl.LBLALGN$34);
            return target;
        }
    }
    
    @Override
    public void unsetLblAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.LBLALGN$34, 0);
        }
    }
    
    @Override
    public CTLblOffset getLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblOffset target = null;
            target = (CTLblOffset)this.get_store().find_element_user(CTCatAxImpl.LBLOFFSET$36, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.LBLOFFSET$36) != 0;
        }
    }
    
    @Override
    public void setLblOffset(final CTLblOffset lblOffset) {
        this.generatedSetterHelperImpl((XmlObject)lblOffset, CTCatAxImpl.LBLOFFSET$36, 0, (short)1);
    }
    
    @Override
    public CTLblOffset addNewLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLblOffset target = null;
            target = (CTLblOffset)this.get_store().add_element_user(CTCatAxImpl.LBLOFFSET$36);
            return target;
        }
    }
    
    @Override
    public void unsetLblOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.LBLOFFSET$36, 0);
        }
    }
    
    @Override
    public CTSkip getTickLblSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkip target = null;
            target = (CTSkip)this.get_store().find_element_user(CTCatAxImpl.TICKLBLSKIP$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTickLblSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCatAxImpl.TICKLBLSKIP$38) != 0;
        }
    }
    
    @Override
    public void setTickLblSkip(final CTSkip tickLblSkip) {
        this.generatedSetterHelperImpl((XmlObject)tickLblSkip, CTCatAxImpl.TICKLBLSKIP$38, 0, (short)1);
    }
    
    @Override
    public CTSkip addNewTickLblSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkip target = null;
            target = (CTSkip)this.get_store().add_element_user(CTCatAxImpl.TICKLBLSKIP$38);
            return target;
        }
    }
    
    @Override
    public void unsetTickLblSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.TICKLBLSKIP$38, 0);
        }
    }
    
    @Override
    public CTSkip getTickMarkSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkip target = null;
            target = (CTSkip)this.get_store().find_element_user(CTCatAxImpl.TICKMARKSKIP$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTickMarkSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCatAxImpl.TICKMARKSKIP$40) != 0;
        }
    }
    
    @Override
    public void setTickMarkSkip(final CTSkip tickMarkSkip) {
        this.generatedSetterHelperImpl((XmlObject)tickMarkSkip, CTCatAxImpl.TICKMARKSKIP$40, 0, (short)1);
    }
    
    @Override
    public CTSkip addNewTickMarkSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkip target = null;
            target = (CTSkip)this.get_store().add_element_user(CTCatAxImpl.TICKMARKSKIP$40);
            return target;
        }
    }
    
    @Override
    public void unsetTickMarkSkip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.TICKMARKSKIP$40, 0);
        }
    }
    
    @Override
    public CTBoolean getNoMultiLvlLbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTCatAxImpl.NOMULTILVLLBL$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoMultiLvlLbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCatAxImpl.NOMULTILVLLBL$42) != 0;
        }
    }
    
    @Override
    public void setNoMultiLvlLbl(final CTBoolean noMultiLvlLbl) {
        this.generatedSetterHelperImpl(noMultiLvlLbl, CTCatAxImpl.NOMULTILVLLBL$42, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewNoMultiLvlLbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTCatAxImpl.NOMULTILVLLBL$42);
            return target;
        }
    }
    
    @Override
    public void unsetNoMultiLvlLbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.NOMULTILVLLBL$42, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCatAxImpl.EXTLST$44, 0);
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
            return this.get_store().count_elements(CTCatAxImpl.EXTLST$44) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTCatAxImpl.EXTLST$44, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCatAxImpl.EXTLST$44);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCatAxImpl.EXTLST$44, 0);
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
        LBLALGN$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lblAlgn");
        LBLOFFSET$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lblOffset");
        TICKLBLSKIP$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tickLblSkip");
        TICKMARKSKIP$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tickMarkSkip");
        NOMULTILVLLBL$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "noMultiLvlLbl");
        EXTLST$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
