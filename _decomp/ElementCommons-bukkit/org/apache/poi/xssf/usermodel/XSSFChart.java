// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTx;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTitle;
import org.w3c.dom.Text;
import java.io.OutputStream;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartSpace;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.ooxml.POIXMLTypeLoader;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPageMargins;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPrintSettings;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.apache.poi.ooxml.POIXMLFactory;
import org.apache.poi.ooxml.POIXMLRelation;
import org.apache.xmlbeans.XmlException;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.xddf.usermodel.chart.XDDFChart;

public final class XSSFChart extends XDDFChart
{
    private XSSFGraphicFrame frame;
    
    protected XSSFChart() {
        this.createChart();
    }
    
    protected XSSFChart(final PackagePart part) throws IOException, XmlException {
        super(part);
    }
    
    @Override
    protected POIXMLRelation getChartRelation() {
        return null;
    }
    
    @Override
    protected POIXMLRelation getChartWorkbookRelation() {
        return null;
    }
    
    @Override
    protected POIXMLFactory getChartFactory() {
        return null;
    }
    
    private void createChart() {
        final CTPlotArea plotArea = this.getCTPlotArea();
        plotArea.addNewLayout();
        this.chart.addNewPlotVisOnly().setVal(true);
        final CTPrintSettings printSettings = this.chartSpace.addNewPrintSettings();
        printSettings.addNewHeaderFooter();
        final CTPageMargins pageMargins = printSettings.addNewPageMargins();
        pageMargins.setB(0.75);
        pageMargins.setL(0.7);
        pageMargins.setR(0.7);
        pageMargins.setT(0.75);
        pageMargins.setHeader(0.3);
        pageMargins.setFooter(0.3);
        printSettings.addNewPageSetup();
    }
    
    @Override
    protected void commit() throws IOException {
        final XmlOptions xmlOptions = new XmlOptions(POIXMLTypeLoader.DEFAULT_XML_OPTIONS);
        xmlOptions.setSaveSyntheticDocumentElement(new QName(CTChartSpace.type.getName().getNamespaceURI(), "chartSpace", "c"));
        final PackagePart part = this.getPackagePart();
        try (final OutputStream out = part.getOutputStream()) {
            this.chartSpace.save(out, xmlOptions);
        }
    }
    
    public XSSFGraphicFrame getGraphicFrame() {
        return this.frame;
    }
    
    protected void setGraphicFrame(final XSSFGraphicFrame frame) {
        this.frame = frame;
    }
    
    public XSSFRichTextString getTitleText() {
        if (!this.chart.isSetTitle()) {
            return null;
        }
        final CTTitle title = this.chart.getTitle();
        final StringBuilder text = new StringBuilder(64);
        final XmlObject[] selectPath;
        final XmlObject[] t = selectPath = title.selectPath("declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//a:t");
        for (final XmlObject element : selectPath) {
            final NodeList kids = element.getDomNode().getChildNodes();
            for (int count = kids.getLength(), n = 0; n < count; ++n) {
                final Node kid = kids.item(n);
                if (kid instanceof Text) {
                    text.append(kid.getNodeValue());
                }
            }
        }
        return new XSSFRichTextString(text.toString());
    }
    
    public String getTitleFormula() {
        if (!this.chart.isSetTitle()) {
            return null;
        }
        final CTTitle title = this.chart.getTitle();
        if (!title.isSetTx()) {
            return null;
        }
        final CTTx tx = title.getTx();
        if (!tx.isSetStrRef()) {
            return null;
        }
        return tx.getStrRef().getF();
    }
    
    public void setTitleFormula(final String formula) {
        CTTitle ctTitle;
        if (this.chart.isSetTitle()) {
            ctTitle = this.chart.getTitle();
        }
        else {
            ctTitle = this.chart.addNewTitle();
        }
        CTTx tx;
        if (ctTitle.isSetTx()) {
            tx = ctTitle.getTx();
        }
        else {
            tx = ctTitle.addNewTx();
        }
        if (tx.isSetRich()) {
            tx.unsetRich();
        }
        CTStrRef strRef;
        if (tx.isSetStrRef()) {
            strRef = tx.getStrRef();
        }
        else {
            strRef = tx.addNewStrRef();
        }
        strRef.setF(formula);
    }
}
