// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRelId;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPrintSettings;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExternalData;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTProtection;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPivotSource;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStyle;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTextLanguageID;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartSpace;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTChartSpaceImpl extends XmlComplexContentImpl implements CTChartSpace
{
    private static final long serialVersionUID = 1L;
    private static final QName DATE1904$0;
    private static final QName LANG$2;
    private static final QName ROUNDEDCORNERS$4;
    private static final QName STYLE$6;
    private static final QName CLRMAPOVR$8;
    private static final QName PIVOTSOURCE$10;
    private static final QName PROTECTION$12;
    private static final QName CHART$14;
    private static final QName SPPR$16;
    private static final QName TXPR$18;
    private static final QName EXTERNALDATA$20;
    private static final QName PRINTSETTINGS$22;
    private static final QName USERSHAPES$24;
    private static final QName EXTLST$26;
    
    public CTChartSpaceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBoolean getDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTChartSpaceImpl.DATE1904$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.DATE1904$0) != 0;
        }
    }
    
    @Override
    public void setDate1904(final CTBoolean date1904) {
        this.generatedSetterHelperImpl(date1904, CTChartSpaceImpl.DATE1904$0, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTChartSpaceImpl.DATE1904$0);
            return target;
        }
    }
    
    @Override
    public void unsetDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.DATE1904$0, 0);
        }
    }
    
    @Override
    public CTTextLanguageID getLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextLanguageID target = null;
            target = (CTTextLanguageID)this.get_store().find_element_user(CTChartSpaceImpl.LANG$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.LANG$2) != 0;
        }
    }
    
    @Override
    public void setLang(final CTTextLanguageID lang) {
        this.generatedSetterHelperImpl((XmlObject)lang, CTChartSpaceImpl.LANG$2, 0, (short)1);
    }
    
    @Override
    public CTTextLanguageID addNewLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextLanguageID target = null;
            target = (CTTextLanguageID)this.get_store().add_element_user(CTChartSpaceImpl.LANG$2);
            return target;
        }
    }
    
    @Override
    public void unsetLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.LANG$2, 0);
        }
    }
    
    @Override
    public CTBoolean getRoundedCorners() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTChartSpaceImpl.ROUNDEDCORNERS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRoundedCorners() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.ROUNDEDCORNERS$4) != 0;
        }
    }
    
    @Override
    public void setRoundedCorners(final CTBoolean roundedCorners) {
        this.generatedSetterHelperImpl(roundedCorners, CTChartSpaceImpl.ROUNDEDCORNERS$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewRoundedCorners() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTChartSpaceImpl.ROUNDEDCORNERS$4);
            return target;
        }
    }
    
    @Override
    public void unsetRoundedCorners() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.ROUNDEDCORNERS$4, 0);
        }
    }
    
    @Override
    public CTStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyle target = null;
            target = (CTStyle)this.get_store().find_element_user(CTChartSpaceImpl.STYLE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.STYLE$6) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTStyle style) {
        this.generatedSetterHelperImpl((XmlObject)style, CTChartSpaceImpl.STYLE$6, 0, (short)1);
    }
    
    @Override
    public CTStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyle target = null;
            target = (CTStyle)this.get_store().add_element_user(CTChartSpaceImpl.STYLE$6);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.STYLE$6, 0);
        }
    }
    
    @Override
    public CTColorMapping getClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().find_element_user(CTChartSpaceImpl.CLRMAPOVR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.CLRMAPOVR$8) != 0;
        }
    }
    
    @Override
    public void setClrMapOvr(final CTColorMapping clrMapOvr) {
        this.generatedSetterHelperImpl(clrMapOvr, CTChartSpaceImpl.CLRMAPOVR$8, 0, (short)1);
    }
    
    @Override
    public CTColorMapping addNewClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().add_element_user(CTChartSpaceImpl.CLRMAPOVR$8);
            return target;
        }
    }
    
    @Override
    public void unsetClrMapOvr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.CLRMAPOVR$8, 0);
        }
    }
    
    @Override
    public CTPivotSource getPivotSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotSource target = null;
            target = (CTPivotSource)this.get_store().find_element_user(CTChartSpaceImpl.PIVOTSOURCE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.PIVOTSOURCE$10) != 0;
        }
    }
    
    @Override
    public void setPivotSource(final CTPivotSource pivotSource) {
        this.generatedSetterHelperImpl((XmlObject)pivotSource, CTChartSpaceImpl.PIVOTSOURCE$10, 0, (short)1);
    }
    
    @Override
    public CTPivotSource addNewPivotSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotSource target = null;
            target = (CTPivotSource)this.get_store().add_element_user(CTChartSpaceImpl.PIVOTSOURCE$10);
            return target;
        }
    }
    
    @Override
    public void unsetPivotSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.PIVOTSOURCE$10, 0);
        }
    }
    
    @Override
    public CTProtection getProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProtection target = null;
            target = (CTProtection)this.get_store().find_element_user(CTChartSpaceImpl.PROTECTION$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.PROTECTION$12) != 0;
        }
    }
    
    @Override
    public void setProtection(final CTProtection protection) {
        this.generatedSetterHelperImpl((XmlObject)protection, CTChartSpaceImpl.PROTECTION$12, 0, (short)1);
    }
    
    @Override
    public CTProtection addNewProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProtection target = null;
            target = (CTProtection)this.get_store().add_element_user(CTChartSpaceImpl.PROTECTION$12);
            return target;
        }
    }
    
    @Override
    public void unsetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.PROTECTION$12, 0);
        }
    }
    
    @Override
    public CTChart getChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChart target = null;
            target = (CTChart)this.get_store().find_element_user(CTChartSpaceImpl.CHART$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setChart(final CTChart chart) {
        this.generatedSetterHelperImpl(chart, CTChartSpaceImpl.CHART$14, 0, (short)1);
    }
    
    @Override
    public CTChart addNewChart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChart target = null;
            target = (CTChart)this.get_store().add_element_user(CTChartSpaceImpl.CHART$14);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTChartSpaceImpl.SPPR$16, 0);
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
            return this.get_store().count_elements(CTChartSpaceImpl.SPPR$16) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTChartSpaceImpl.SPPR$16, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTChartSpaceImpl.SPPR$16);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.SPPR$16, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTChartSpaceImpl.TXPR$18, 0);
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
            return this.get_store().count_elements(CTChartSpaceImpl.TXPR$18) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTChartSpaceImpl.TXPR$18, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTChartSpaceImpl.TXPR$18);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.TXPR$18, 0);
        }
    }
    
    @Override
    public CTExternalData getExternalData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalData target = null;
            target = (CTExternalData)this.get_store().find_element_user(CTChartSpaceImpl.EXTERNALDATA$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExternalData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.EXTERNALDATA$20) != 0;
        }
    }
    
    @Override
    public void setExternalData(final CTExternalData externalData) {
        this.generatedSetterHelperImpl(externalData, CTChartSpaceImpl.EXTERNALDATA$20, 0, (short)1);
    }
    
    @Override
    public CTExternalData addNewExternalData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalData target = null;
            target = (CTExternalData)this.get_store().add_element_user(CTChartSpaceImpl.EXTERNALDATA$20);
            return target;
        }
    }
    
    @Override
    public void unsetExternalData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.EXTERNALDATA$20, 0);
        }
    }
    
    @Override
    public CTPrintSettings getPrintSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintSettings target = null;
            target = (CTPrintSettings)this.get_store().find_element_user(CTChartSpaceImpl.PRINTSETTINGS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrintSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.PRINTSETTINGS$22) != 0;
        }
    }
    
    @Override
    public void setPrintSettings(final CTPrintSettings printSettings) {
        this.generatedSetterHelperImpl(printSettings, CTChartSpaceImpl.PRINTSETTINGS$22, 0, (short)1);
    }
    
    @Override
    public CTPrintSettings addNewPrintSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPrintSettings target = null;
            target = (CTPrintSettings)this.get_store().add_element_user(CTChartSpaceImpl.PRINTSETTINGS$22);
            return target;
        }
    }
    
    @Override
    public void unsetPrintSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.PRINTSETTINGS$22, 0);
        }
    }
    
    @Override
    public CTRelId getUserShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelId target = null;
            target = (CTRelId)this.get_store().find_element_user(CTChartSpaceImpl.USERSHAPES$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUserShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartSpaceImpl.USERSHAPES$24) != 0;
        }
    }
    
    @Override
    public void setUserShapes(final CTRelId userShapes) {
        this.generatedSetterHelperImpl(userShapes, CTChartSpaceImpl.USERSHAPES$24, 0, (short)1);
    }
    
    @Override
    public CTRelId addNewUserShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelId target = null;
            target = (CTRelId)this.get_store().add_element_user(CTChartSpaceImpl.USERSHAPES$24);
            return target;
        }
    }
    
    @Override
    public void unsetUserShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.USERSHAPES$24, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTChartSpaceImpl.EXTLST$26, 0);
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
            return this.get_store().count_elements(CTChartSpaceImpl.EXTLST$26) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTChartSpaceImpl.EXTLST$26, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTChartSpaceImpl.EXTLST$26);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartSpaceImpl.EXTLST$26, 0);
        }
    }
    
    static {
        DATE1904$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "date1904");
        LANG$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lang");
        ROUNDEDCORNERS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "roundedCorners");
        STYLE$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "style");
        CLRMAPOVR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "clrMapOvr");
        PIVOTSOURCE$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pivotSource");
        PROTECTION$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "protection");
        CHART$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "chart");
        SPPR$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        TXPR$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        EXTERNALDATA$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "externalData");
        PRINTSETTINGS$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "printSettings");
        USERSHAPES$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "userShapes");
        EXTLST$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
