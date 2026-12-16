// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartLines;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLblPos;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumFmt;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbl;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDLblsImpl extends XmlComplexContentImpl implements CTDLbls
{
    private static final long serialVersionUID = 1L;
    private static final QName DLBL$0;
    private static final QName DELETE$2;
    private static final QName NUMFMT$4;
    private static final QName SPPR$6;
    private static final QName TXPR$8;
    private static final QName DLBLPOS$10;
    private static final QName SHOWLEGENDKEY$12;
    private static final QName SHOWVAL$14;
    private static final QName SHOWCATNAME$16;
    private static final QName SHOWSERNAME$18;
    private static final QName SHOWPERCENT$20;
    private static final QName SHOWBUBBLESIZE$22;
    private static final QName SEPARATOR$24;
    private static final QName SHOWLEADERLINES$26;
    private static final QName LEADERLINES$28;
    private static final QName EXTLST$30;
    
    public CTDLblsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDLbl> getDLblList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DLblList extends AbstractList<CTDLbl>
            {
                @Override
                public CTDLbl get(final int i) {
                    return CTDLblsImpl.this.getDLblArray(i);
                }
                
                @Override
                public CTDLbl set(final int i, final CTDLbl o) {
                    final CTDLbl old = CTDLblsImpl.this.getDLblArray(i);
                    CTDLblsImpl.this.setDLblArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDLbl o) {
                    CTDLblsImpl.this.insertNewDLbl(i).set((XmlObject)o);
                }
                
                @Override
                public CTDLbl remove(final int i) {
                    final CTDLbl old = CTDLblsImpl.this.getDLblArray(i);
                    CTDLblsImpl.this.removeDLbl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDLblsImpl.this.sizeOfDLblArray();
                }
            }
            return new DLblList();
        }
    }
    
    @Override
    public CTDLbl[] getDLblArray() {
        return this.getXmlObjectArray(CTDLblsImpl.DLBL$0, new CTDLbl[0]);
    }
    
    @Override
    public CTDLbl getDLblArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbl target = null;
            target = (CTDLbl)this.get_store().find_element_user(CTDLblsImpl.DLBL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDLblArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.DLBL$0);
        }
    }
    
    @Override
    public void setDLblArray(final CTDLbl[] dLblArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dLblArray, CTDLblsImpl.DLBL$0);
    }
    
    @Override
    public void setDLblArray(final int i, final CTDLbl dLbl) {
        this.generatedSetterHelperImpl((XmlObject)dLbl, CTDLblsImpl.DLBL$0, i, (short)2);
    }
    
    @Override
    public CTDLbl insertNewDLbl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbl target = null;
            target = (CTDLbl)this.get_store().insert_element_user(CTDLblsImpl.DLBL$0, i);
            return target;
        }
    }
    
    @Override
    public CTDLbl addNewDLbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLbl target = null;
            target = (CTDLbl)this.get_store().add_element_user(CTDLblsImpl.DLBL$0);
            return target;
        }
    }
    
    @Override
    public void removeDLbl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.DLBL$0, i);
        }
    }
    
    @Override
    public CTBoolean getDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.DELETE$2, 0);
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
            return this.get_store().count_elements(CTDLblsImpl.DELETE$2) != 0;
        }
    }
    
    @Override
    public void setDelete(final CTBoolean delete) {
        this.generatedSetterHelperImpl(delete, CTDLblsImpl.DELETE$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.DELETE$2);
            return target;
        }
    }
    
    @Override
    public void unsetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.DELETE$2, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTDLblsImpl.NUMFMT$4, 0);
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
            return this.get_store().count_elements(CTDLblsImpl.NUMFMT$4) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTDLblsImpl.NUMFMT$4, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTDLblsImpl.NUMFMT$4);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.NUMFMT$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTDLblsImpl.SPPR$6, 0);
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
            return this.get_store().count_elements(CTDLblsImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTDLblsImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTDLblsImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTDLblsImpl.TXPR$8, 0);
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
            return this.get_store().count_elements(CTDLblsImpl.TXPR$8) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTDLblsImpl.TXPR$8, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTDLblsImpl.TXPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.TXPR$8, 0);
        }
    }
    
    @Override
    public CTDLblPos getDLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLblPos target = null;
            target = (CTDLblPos)this.get_store().find_element_user(CTDLblsImpl.DLBLPOS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.DLBLPOS$10) != 0;
        }
    }
    
    @Override
    public void setDLblPos(final CTDLblPos dLblPos) {
        this.generatedSetterHelperImpl((XmlObject)dLblPos, CTDLblsImpl.DLBLPOS$10, 0, (short)1);
    }
    
    @Override
    public CTDLblPos addNewDLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDLblPos target = null;
            target = (CTDLblPos)this.get_store().add_element_user(CTDLblsImpl.DLBLPOS$10);
            return target;
        }
    }
    
    @Override
    public void unsetDLblPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.DLBLPOS$10, 0);
        }
    }
    
    @Override
    public CTBoolean getShowLegendKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWLEGENDKEY$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowLegendKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWLEGENDKEY$12) != 0;
        }
    }
    
    @Override
    public void setShowLegendKey(final CTBoolean showLegendKey) {
        this.generatedSetterHelperImpl(showLegendKey, CTDLblsImpl.SHOWLEGENDKEY$12, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowLegendKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWLEGENDKEY$12);
            return target;
        }
    }
    
    @Override
    public void unsetShowLegendKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWLEGENDKEY$12, 0);
        }
    }
    
    @Override
    public CTBoolean getShowVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWVAL$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWVAL$14) != 0;
        }
    }
    
    @Override
    public void setShowVal(final CTBoolean showVal) {
        this.generatedSetterHelperImpl(showVal, CTDLblsImpl.SHOWVAL$14, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWVAL$14);
            return target;
        }
    }
    
    @Override
    public void unsetShowVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWVAL$14, 0);
        }
    }
    
    @Override
    public CTBoolean getShowCatName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWCATNAME$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowCatName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWCATNAME$16) != 0;
        }
    }
    
    @Override
    public void setShowCatName(final CTBoolean showCatName) {
        this.generatedSetterHelperImpl(showCatName, CTDLblsImpl.SHOWCATNAME$16, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowCatName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWCATNAME$16);
            return target;
        }
    }
    
    @Override
    public void unsetShowCatName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWCATNAME$16, 0);
        }
    }
    
    @Override
    public CTBoolean getShowSerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWSERNAME$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowSerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWSERNAME$18) != 0;
        }
    }
    
    @Override
    public void setShowSerName(final CTBoolean showSerName) {
        this.generatedSetterHelperImpl(showSerName, CTDLblsImpl.SHOWSERNAME$18, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowSerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWSERNAME$18);
            return target;
        }
    }
    
    @Override
    public void unsetShowSerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWSERNAME$18, 0);
        }
    }
    
    @Override
    public CTBoolean getShowPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWPERCENT$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWPERCENT$20) != 0;
        }
    }
    
    @Override
    public void setShowPercent(final CTBoolean showPercent) {
        this.generatedSetterHelperImpl(showPercent, CTDLblsImpl.SHOWPERCENT$20, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWPERCENT$20);
            return target;
        }
    }
    
    @Override
    public void unsetShowPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWPERCENT$20, 0);
        }
    }
    
    @Override
    public CTBoolean getShowBubbleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWBUBBLESIZE$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowBubbleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWBUBBLESIZE$22) != 0;
        }
    }
    
    @Override
    public void setShowBubbleSize(final CTBoolean showBubbleSize) {
        this.generatedSetterHelperImpl(showBubbleSize, CTDLblsImpl.SHOWBUBBLESIZE$22, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowBubbleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWBUBBLESIZE$22);
            return target;
        }
    }
    
    @Override
    public void unsetShowBubbleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWBUBBLESIZE$22, 0);
        }
    }
    
    @Override
    public String getSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDLblsImpl.SEPARATOR$24, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTDLblsImpl.SEPARATOR$24, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SEPARATOR$24) != 0;
        }
    }
    
    @Override
    public void setSeparator(final String separator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDLblsImpl.SEPARATOR$24, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTDLblsImpl.SEPARATOR$24);
            }
            target.setStringValue(separator);
        }
    }
    
    @Override
    public void xsetSeparator(final XmlString separator) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTDLblsImpl.SEPARATOR$24, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTDLblsImpl.SEPARATOR$24);
            }
            target.set(separator);
        }
    }
    
    @Override
    public void unsetSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SEPARATOR$24, 0);
        }
    }
    
    @Override
    public CTBoolean getShowLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTDLblsImpl.SHOWLEADERLINES$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.SHOWLEADERLINES$26) != 0;
        }
    }
    
    @Override
    public void setShowLeaderLines(final CTBoolean showLeaderLines) {
        this.generatedSetterHelperImpl(showLeaderLines, CTDLblsImpl.SHOWLEADERLINES$26, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewShowLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTDLblsImpl.SHOWLEADERLINES$26);
            return target;
        }
    }
    
    @Override
    public void unsetShowLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.SHOWLEADERLINES$26, 0);
        }
    }
    
    @Override
    public CTChartLines getLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().find_element_user(CTDLblsImpl.LEADERLINES$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDLblsImpl.LEADERLINES$28) != 0;
        }
    }
    
    @Override
    public void setLeaderLines(final CTChartLines leaderLines) {
        this.generatedSetterHelperImpl(leaderLines, CTDLblsImpl.LEADERLINES$28, 0, (short)1);
    }
    
    @Override
    public CTChartLines addNewLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartLines target = null;
            target = (CTChartLines)this.get_store().add_element_user(CTDLblsImpl.LEADERLINES$28);
            return target;
        }
    }
    
    @Override
    public void unsetLeaderLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.LEADERLINES$28, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTDLblsImpl.EXTLST$30, 0);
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
            return this.get_store().count_elements(CTDLblsImpl.EXTLST$30) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTDLblsImpl.EXTLST$30, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTDLblsImpl.EXTLST$30);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDLblsImpl.EXTLST$30, 0);
        }
    }
    
    static {
        DLBL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLbl");
        DELETE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "delete");
        NUMFMT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numFmt");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        TXPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        DLBLPOS$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dLblPos");
        SHOWLEGENDKEY$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showLegendKey");
        SHOWVAL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showVal");
        SHOWCATNAME$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showCatName");
        SHOWSERNAME$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showSerName");
        SHOWPERCENT$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showPercent");
        SHOWBUBBLESIZE$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showBubbleSize");
        SEPARATOR$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "separator");
        SHOWLEADERLINES$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "showLeaderLines");
        LEADERLINES$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "leaderLines");
        EXTLST$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
