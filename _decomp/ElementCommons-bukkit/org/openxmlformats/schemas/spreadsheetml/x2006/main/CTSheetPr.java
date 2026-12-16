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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSheetPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetpr3ae0type");
    
    CTColor getTabColor();
    
    boolean isSetTabColor();
    
    void setTabColor(final CTColor p0);
    
    CTColor addNewTabColor();
    
    void unsetTabColor();
    
    CTOutlinePr getOutlinePr();
    
    boolean isSetOutlinePr();
    
    void setOutlinePr(final CTOutlinePr p0);
    
    CTOutlinePr addNewOutlinePr();
    
    void unsetOutlinePr();
    
    CTPageSetUpPr getPageSetUpPr();
    
    boolean isSetPageSetUpPr();
    
    void setPageSetUpPr(final CTPageSetUpPr p0);
    
    CTPageSetUpPr addNewPageSetUpPr();
    
    void unsetPageSetUpPr();
    
    boolean getSyncHorizontal();
    
    XmlBoolean xgetSyncHorizontal();
    
    boolean isSetSyncHorizontal();
    
    void setSyncHorizontal(final boolean p0);
    
    void xsetSyncHorizontal(final XmlBoolean p0);
    
    void unsetSyncHorizontal();
    
    boolean getSyncVertical();
    
    XmlBoolean xgetSyncVertical();
    
    boolean isSetSyncVertical();
    
    void setSyncVertical(final boolean p0);
    
    void xsetSyncVertical(final XmlBoolean p0);
    
    void unsetSyncVertical();
    
    String getSyncRef();
    
    STRef xgetSyncRef();
    
    boolean isSetSyncRef();
    
    void setSyncRef(final String p0);
    
    void xsetSyncRef(final STRef p0);
    
    void unsetSyncRef();
    
    boolean getTransitionEvaluation();
    
    XmlBoolean xgetTransitionEvaluation();
    
    boolean isSetTransitionEvaluation();
    
    void setTransitionEvaluation(final boolean p0);
    
    void xsetTransitionEvaluation(final XmlBoolean p0);
    
    void unsetTransitionEvaluation();
    
    boolean getTransitionEntry();
    
    XmlBoolean xgetTransitionEntry();
    
    boolean isSetTransitionEntry();
    
    void setTransitionEntry(final boolean p0);
    
    void xsetTransitionEntry(final XmlBoolean p0);
    
    void unsetTransitionEntry();
    
    boolean getPublished();
    
    XmlBoolean xgetPublished();
    
    boolean isSetPublished();
    
    void setPublished(final boolean p0);
    
    void xsetPublished(final XmlBoolean p0);
    
    void unsetPublished();
    
    String getCodeName();
    
    XmlString xgetCodeName();
    
    boolean isSetCodeName();
    
    void setCodeName(final String p0);
    
    void xsetCodeName(final XmlString p0);
    
    void unsetCodeName();
    
    boolean getFilterMode();
    
    XmlBoolean xgetFilterMode();
    
    boolean isSetFilterMode();
    
    void setFilterMode(final boolean p0);
    
    void xsetFilterMode(final XmlBoolean p0);
    
    void unsetFilterMode();
    
    boolean getEnableFormatConditionsCalculation();
    
    XmlBoolean xgetEnableFormatConditionsCalculation();
    
    boolean isSetEnableFormatConditionsCalculation();
    
    void setEnableFormatConditionsCalculation(final boolean p0);
    
    void xsetEnableFormatConditionsCalculation(final XmlBoolean p0);
    
    void unsetEnableFormatConditionsCalculation();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetPr newInstance() {
            return (CTSheetPr)getTypeLoader().newInstance(CTSheetPr.type, null);
        }
        
        public static CTSheetPr newInstance(final XmlOptions options) {
            return (CTSheetPr)getTypeLoader().newInstance(CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final String xmlAsString) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(xmlAsString, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(xmlAsString, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final File file) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(file, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(file, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final URL u) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(u, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(u, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(is, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(is, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final Reader r) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(r, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetPr)getTypeLoader().parse(r, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(sr, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(sr, CTSheetPr.type, options);
        }
        
        public static CTSheetPr parse(final Node node) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(node, CTSheetPr.type, null);
        }
        
        public static CTSheetPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetPr)getTypeLoader().parse(node, CTSheetPr.type, options);
        }
        
        private Factory() {
        }
    }
}
