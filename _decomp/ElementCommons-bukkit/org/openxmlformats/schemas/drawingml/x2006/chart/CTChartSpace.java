// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTChartSpace extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctchartspacef9b4type");
    
    CTBoolean getDate1904();
    
    boolean isSetDate1904();
    
    void setDate1904(final CTBoolean p0);
    
    CTBoolean addNewDate1904();
    
    void unsetDate1904();
    
    CTTextLanguageID getLang();
    
    boolean isSetLang();
    
    void setLang(final CTTextLanguageID p0);
    
    CTTextLanguageID addNewLang();
    
    void unsetLang();
    
    CTBoolean getRoundedCorners();
    
    boolean isSetRoundedCorners();
    
    void setRoundedCorners(final CTBoolean p0);
    
    CTBoolean addNewRoundedCorners();
    
    void unsetRoundedCorners();
    
    CTStyle getStyle();
    
    boolean isSetStyle();
    
    void setStyle(final CTStyle p0);
    
    CTStyle addNewStyle();
    
    void unsetStyle();
    
    CTColorMapping getClrMapOvr();
    
    boolean isSetClrMapOvr();
    
    void setClrMapOvr(final CTColorMapping p0);
    
    CTColorMapping addNewClrMapOvr();
    
    void unsetClrMapOvr();
    
    CTPivotSource getPivotSource();
    
    boolean isSetPivotSource();
    
    void setPivotSource(final CTPivotSource p0);
    
    CTPivotSource addNewPivotSource();
    
    void unsetPivotSource();
    
    CTProtection getProtection();
    
    boolean isSetProtection();
    
    void setProtection(final CTProtection p0);
    
    CTProtection addNewProtection();
    
    void unsetProtection();
    
    CTChart getChart();
    
    void setChart(final CTChart p0);
    
    CTChart addNewChart();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTTextBody getTxPr();
    
    boolean isSetTxPr();
    
    void setTxPr(final CTTextBody p0);
    
    CTTextBody addNewTxPr();
    
    void unsetTxPr();
    
    CTExternalData getExternalData();
    
    boolean isSetExternalData();
    
    void setExternalData(final CTExternalData p0);
    
    CTExternalData addNewExternalData();
    
    void unsetExternalData();
    
    CTPrintSettings getPrintSettings();
    
    boolean isSetPrintSettings();
    
    void setPrintSettings(final CTPrintSettings p0);
    
    CTPrintSettings addNewPrintSettings();
    
    void unsetPrintSettings();
    
    CTRelId getUserShapes();
    
    boolean isSetUserShapes();
    
    void setUserShapes(final CTRelId p0);
    
    CTRelId addNewUserShapes();
    
    void unsetUserShapes();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTChartSpace newInstance() {
            return (CTChartSpace)getTypeLoader().newInstance(CTChartSpace.type, null);
        }
        
        public static CTChartSpace newInstance(final XmlOptions options) {
            return (CTChartSpace)getTypeLoader().newInstance(CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final String xmlAsString) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(xmlAsString, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(xmlAsString, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final File file) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(file, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(file, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final URL u) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(u, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(u, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final InputStream is) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(is, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(is, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final Reader r) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(r, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTChartSpace)getTypeLoader().parse(r, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final XMLStreamReader sr) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(sr, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(sr, CTChartSpace.type, options);
        }
        
        public static CTChartSpace parse(final Node node) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(node, CTChartSpace.type, null);
        }
        
        public static CTChartSpace parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTChartSpace)getTypeLoader().parse(node, CTChartSpace.type, options);
        }
        
        private Factory() {
        }
    }
}
