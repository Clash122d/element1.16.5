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

public interface CTDialogsheet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdialogsheet6f36type");
    
    CTSheetPr getSheetPr();
    
    boolean isSetSheetPr();
    
    void setSheetPr(final CTSheetPr p0);
    
    CTSheetPr addNewSheetPr();
    
    void unsetSheetPr();
    
    CTSheetViews getSheetViews();
    
    boolean isSetSheetViews();
    
    void setSheetViews(final CTSheetViews p0);
    
    CTSheetViews addNewSheetViews();
    
    void unsetSheetViews();
    
    CTSheetFormatPr getSheetFormatPr();
    
    boolean isSetSheetFormatPr();
    
    void setSheetFormatPr(final CTSheetFormatPr p0);
    
    CTSheetFormatPr addNewSheetFormatPr();
    
    void unsetSheetFormatPr();
    
    CTSheetProtection getSheetProtection();
    
    boolean isSetSheetProtection();
    
    void setSheetProtection(final CTSheetProtection p0);
    
    CTSheetProtection addNewSheetProtection();
    
    void unsetSheetProtection();
    
    CTCustomSheetViews getCustomSheetViews();
    
    boolean isSetCustomSheetViews();
    
    void setCustomSheetViews(final CTCustomSheetViews p0);
    
    CTCustomSheetViews addNewCustomSheetViews();
    
    void unsetCustomSheetViews();
    
    CTPrintOptions getPrintOptions();
    
    boolean isSetPrintOptions();
    
    void setPrintOptions(final CTPrintOptions p0);
    
    CTPrintOptions addNewPrintOptions();
    
    void unsetPrintOptions();
    
    CTPageMargins getPageMargins();
    
    boolean isSetPageMargins();
    
    void setPageMargins(final CTPageMargins p0);
    
    CTPageMargins addNewPageMargins();
    
    void unsetPageMargins();
    
    CTPageSetup getPageSetup();
    
    boolean isSetPageSetup();
    
    void setPageSetup(final CTPageSetup p0);
    
    CTPageSetup addNewPageSetup();
    
    void unsetPageSetup();
    
    CTHeaderFooter getHeaderFooter();
    
    boolean isSetHeaderFooter();
    
    void setHeaderFooter(final CTHeaderFooter p0);
    
    CTHeaderFooter addNewHeaderFooter();
    
    void unsetHeaderFooter();
    
    CTDrawing getDrawing();
    
    boolean isSetDrawing();
    
    void setDrawing(final CTDrawing p0);
    
    CTDrawing addNewDrawing();
    
    void unsetDrawing();
    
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
    
    CTOleObjects getOleObjects();
    
    boolean isSetOleObjects();
    
    void setOleObjects(final CTOleObjects p0);
    
    CTOleObjects addNewOleObjects();
    
    void unsetOleObjects();
    
    CTControls getControls();
    
    boolean isSetControls();
    
    void setControls(final CTControls p0);
    
    CTControls addNewControls();
    
    void unsetControls();
    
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
        
        public static CTDialogsheet newInstance() {
            return (CTDialogsheet)getTypeLoader().newInstance(CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet newInstance(final XmlOptions options) {
            return (CTDialogsheet)getTypeLoader().newInstance(CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final String xmlAsString) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(xmlAsString, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(xmlAsString, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final File file) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(file, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(file, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final URL u) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(u, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(u, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final InputStream is) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(is, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(is, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final Reader r) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(r, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDialogsheet)getTypeLoader().parse(r, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final XMLStreamReader sr) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(sr, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(sr, CTDialogsheet.type, options);
        }
        
        public static CTDialogsheet parse(final Node node) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(node, CTDialogsheet.type, null);
        }
        
        public static CTDialogsheet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDialogsheet)getTypeLoader().parse(node, CTDialogsheet.type, options);
        }
        
        private Factory() {
        }
    }
}
