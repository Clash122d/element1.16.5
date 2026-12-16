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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STConformanceClass;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTWorkbook extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctworkbook83c3type");
    
    CTFileVersion getFileVersion();
    
    boolean isSetFileVersion();
    
    void setFileVersion(final CTFileVersion p0);
    
    CTFileVersion addNewFileVersion();
    
    void unsetFileVersion();
    
    CTFileSharing getFileSharing();
    
    boolean isSetFileSharing();
    
    void setFileSharing(final CTFileSharing p0);
    
    CTFileSharing addNewFileSharing();
    
    void unsetFileSharing();
    
    CTWorkbookPr getWorkbookPr();
    
    boolean isSetWorkbookPr();
    
    void setWorkbookPr(final CTWorkbookPr p0);
    
    CTWorkbookPr addNewWorkbookPr();
    
    void unsetWorkbookPr();
    
    CTWorkbookProtection getWorkbookProtection();
    
    boolean isSetWorkbookProtection();
    
    void setWorkbookProtection(final CTWorkbookProtection p0);
    
    CTWorkbookProtection addNewWorkbookProtection();
    
    void unsetWorkbookProtection();
    
    CTBookViews getBookViews();
    
    boolean isSetBookViews();
    
    void setBookViews(final CTBookViews p0);
    
    CTBookViews addNewBookViews();
    
    void unsetBookViews();
    
    CTSheets getSheets();
    
    void setSheets(final CTSheets p0);
    
    CTSheets addNewSheets();
    
    CTFunctionGroups getFunctionGroups();
    
    boolean isSetFunctionGroups();
    
    void setFunctionGroups(final CTFunctionGroups p0);
    
    CTFunctionGroups addNewFunctionGroups();
    
    void unsetFunctionGroups();
    
    CTExternalReferences getExternalReferences();
    
    boolean isSetExternalReferences();
    
    void setExternalReferences(final CTExternalReferences p0);
    
    CTExternalReferences addNewExternalReferences();
    
    void unsetExternalReferences();
    
    CTDefinedNames getDefinedNames();
    
    boolean isSetDefinedNames();
    
    void setDefinedNames(final CTDefinedNames p0);
    
    CTDefinedNames addNewDefinedNames();
    
    void unsetDefinedNames();
    
    CTCalcPr getCalcPr();
    
    boolean isSetCalcPr();
    
    void setCalcPr(final CTCalcPr p0);
    
    CTCalcPr addNewCalcPr();
    
    void unsetCalcPr();
    
    CTOleSize getOleSize();
    
    boolean isSetOleSize();
    
    void setOleSize(final CTOleSize p0);
    
    CTOleSize addNewOleSize();
    
    void unsetOleSize();
    
    CTCustomWorkbookViews getCustomWorkbookViews();
    
    boolean isSetCustomWorkbookViews();
    
    void setCustomWorkbookViews(final CTCustomWorkbookViews p0);
    
    CTCustomWorkbookViews addNewCustomWorkbookViews();
    
    void unsetCustomWorkbookViews();
    
    CTPivotCaches getPivotCaches();
    
    boolean isSetPivotCaches();
    
    void setPivotCaches(final CTPivotCaches p0);
    
    CTPivotCaches addNewPivotCaches();
    
    void unsetPivotCaches();
    
    CTSmartTagPr getSmartTagPr();
    
    boolean isSetSmartTagPr();
    
    void setSmartTagPr(final CTSmartTagPr p0);
    
    CTSmartTagPr addNewSmartTagPr();
    
    void unsetSmartTagPr();
    
    CTSmartTagTypes getSmartTagTypes();
    
    boolean isSetSmartTagTypes();
    
    void setSmartTagTypes(final CTSmartTagTypes p0);
    
    CTSmartTagTypes addNewSmartTagTypes();
    
    void unsetSmartTagTypes();
    
    CTWebPublishing getWebPublishing();
    
    boolean isSetWebPublishing();
    
    void setWebPublishing(final CTWebPublishing p0);
    
    CTWebPublishing addNewWebPublishing();
    
    void unsetWebPublishing();
    
    List<CTFileRecoveryPr> getFileRecoveryPrList();
    
    CTFileRecoveryPr[] getFileRecoveryPrArray();
    
    CTFileRecoveryPr getFileRecoveryPrArray(final int p0);
    
    int sizeOfFileRecoveryPrArray();
    
    void setFileRecoveryPrArray(final CTFileRecoveryPr[] p0);
    
    void setFileRecoveryPrArray(final int p0, final CTFileRecoveryPr p1);
    
    CTFileRecoveryPr insertNewFileRecoveryPr(final int p0);
    
    CTFileRecoveryPr addNewFileRecoveryPr();
    
    void removeFileRecoveryPr(final int p0);
    
    CTWebPublishObjects getWebPublishObjects();
    
    boolean isSetWebPublishObjects();
    
    void setWebPublishObjects(final CTWebPublishObjects p0);
    
    CTWebPublishObjects addNewWebPublishObjects();
    
    void unsetWebPublishObjects();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STConformanceClass.Enum getConformance();
    
    STConformanceClass xgetConformance();
    
    boolean isSetConformance();
    
    void setConformance(final STConformanceClass.Enum p0);
    
    void xsetConformance(final STConformanceClass p0);
    
    void unsetConformance();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTWorkbook newInstance() {
            return (CTWorkbook)getTypeLoader().newInstance(CTWorkbook.type, null);
        }
        
        public static CTWorkbook newInstance(final XmlOptions options) {
            return (CTWorkbook)getTypeLoader().newInstance(CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final String xmlAsString) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(xmlAsString, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(xmlAsString, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final File file) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(file, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(file, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final URL u) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(u, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(u, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final InputStream is) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(is, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(is, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final Reader r) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(r, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbook)getTypeLoader().parse(r, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final XMLStreamReader sr) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(sr, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(sr, CTWorkbook.type, options);
        }
        
        public static CTWorkbook parse(final Node node) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(node, CTWorkbook.type, null);
        }
        
        public static CTWorkbook parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTWorkbook)getTypeLoader().parse(node, CTWorkbook.type, options);
        }
        
        private Factory() {
        }
    }
}
