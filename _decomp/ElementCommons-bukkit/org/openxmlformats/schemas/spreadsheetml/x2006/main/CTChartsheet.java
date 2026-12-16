// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTChartsheet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctchartsheetf68atype");
    
    CTChartsheetPr getSheetPr();
    
    boolean isSetSheetPr();
    
    void setSheetPr(final CTChartsheetPr p0);
    
    CTChartsheetPr addNewSheetPr();
    
    void unsetSheetPr();
    
    CTChartsheetViews getSheetViews();
    
    void setSheetViews(final CTChartsheetViews p0);
    
    CTChartsheetViews addNewSheetViews();
    
    CTChartsheetProtection getSheetProtection();
    
    boolean isSetSheetProtection();
    
    void setSheetProtection(final CTChartsheetProtection p0);
    
    CTChartsheetProtection addNewSheetProtection();
    
    void unsetSheetProtection();
    
    CTCustomChartsheetViews getCustomSheetViews();
    
    boolean isSetCustomSheetViews();
    
    void setCustomSheetViews(final CTCustomChartsheetViews p0);
    
    CTCustomChartsheetViews addNewCustomSheetViews();
    
    void unsetCustomSheetViews();
    
    CTPageMargins getPageMargins();
    
    boolean isSetPageMargins();
    
    void setPageMargins(final CTPageMargins p0);
    
    CTPageMargins addNewPageMargins();
    
    void unsetPageMargins();
    
    CTCsPageSetup getPageSetup();
    
    boolean isSetPageSetup();
    
    void setPageSetup(final CTCsPageSetup p0);
    
    CTCsPageSetup addNewPageSetup();
    
    void unsetPageSetup();
    
    CTHeaderFooter getHeaderFooter();
    
    boolean isSetHeaderFooter();
    
    void setHeaderFooter(final CTHeaderFooter p0);
    
    CTHeaderFooter addNewHeaderFooter();
    
    void unsetHeaderFooter();
    
    CTDrawing getDrawing();
    
    void setDrawing(final CTDrawing p0);
    
    CTDrawing addNewDrawing();
    
    CTLegacyDrawing getLegacyDrawing();
    
    boolean isSetLegacyDrawing();
    
    void setLegacyDrawing(final CTLegacyDrawing p0);
    
    CTLegacyDrawing addNewLegacyDrawing();
    
    void unsetLegacyDrawing();
    
    CTLegacyDrawing getLegacyDrawingHF();
    
    boolean isSetLegacyDrawingHF();
    
    void setLegacyDrawingHF(final CTLegacyDrawing p0);
    
    CTLegacyDrawing addNewLegacyDrawingHF();
    
    void unsetLegacyDrawingHF();
    
    CTDrawingHF getDrawingHF();
    
    boolean isSetDrawingHF();
    
    void setDrawingHF(final CTDrawingHF p0);
    
    CTDrawingHF addNewDrawingHF();
    
    void unsetDrawingHF();
    
    CTSheetBackgroundPicture getPicture();
    
    boolean isSetPicture();
    
    void setPicture(final CTSheetBackgroundPicture p0);
    
    CTSheetBackgroundPicture addNewPicture();
    
    void unsetPicture();
    
    CTWebPublishItems getWebPublishItems();
    
    boolean isSetWebPublishItems();
    
    void setWebPublishItems(final CTWebPublishItems p0);
    
    CTWebPublishItems addNewWebPublishItems();
    
    void unsetWebPublishItems();
    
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
        
        public static CTChartsheet newInstance() {
            return (CTChartsheet)getTypeLoader().newInstance(CTChartsheet.type, null);
        }
        
        public static CTChartsheet newInstance(final XmlOptions options) {
            return (CTChartsheet)getTypeLoader().newInstance(CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final String xmlAsString) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(xmlAsString, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(xmlAsString, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final File file) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(file, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(file, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final URL u) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(u, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(u, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final InputStream is) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(is, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(is, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final Reader r) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(r, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTChartsheet)getTypeLoader().parse(r, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final XMLStreamReader sr) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(sr, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(sr, CTChartsheet.type, options);
        }
        
        public static CTChartsheet parse(final Node node) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(node, CTChartsheet.type, null);
        }
        
        public static CTChartsheet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTChartsheet)getTypeLoader().parse(node, CTChartsheet.type, options);
        }
        
        private Factory() {
        }
    }
}
