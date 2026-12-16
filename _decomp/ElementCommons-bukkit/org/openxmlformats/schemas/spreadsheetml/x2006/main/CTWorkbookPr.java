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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTWorkbookPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctworkbookpr03a5type");
    
    boolean getDate1904();
    
    XmlBoolean xgetDate1904();
    
    boolean isSetDate1904();
    
    void setDate1904(final boolean p0);
    
    void xsetDate1904(final XmlBoolean p0);
    
    void unsetDate1904();
    
    STObjects.Enum getShowObjects();
    
    STObjects xgetShowObjects();
    
    boolean isSetShowObjects();
    
    void setShowObjects(final STObjects.Enum p0);
    
    void xsetShowObjects(final STObjects p0);
    
    void unsetShowObjects();
    
    boolean getShowBorderUnselectedTables();
    
    XmlBoolean xgetShowBorderUnselectedTables();
    
    boolean isSetShowBorderUnselectedTables();
    
    void setShowBorderUnselectedTables(final boolean p0);
    
    void xsetShowBorderUnselectedTables(final XmlBoolean p0);
    
    void unsetShowBorderUnselectedTables();
    
    boolean getFilterPrivacy();
    
    XmlBoolean xgetFilterPrivacy();
    
    boolean isSetFilterPrivacy();
    
    void setFilterPrivacy(final boolean p0);
    
    void xsetFilterPrivacy(final XmlBoolean p0);
    
    void unsetFilterPrivacy();
    
    boolean getPromptedSolutions();
    
    XmlBoolean xgetPromptedSolutions();
    
    boolean isSetPromptedSolutions();
    
    void setPromptedSolutions(final boolean p0);
    
    void xsetPromptedSolutions(final XmlBoolean p0);
    
    void unsetPromptedSolutions();
    
    boolean getShowInkAnnotation();
    
    XmlBoolean xgetShowInkAnnotation();
    
    boolean isSetShowInkAnnotation();
    
    void setShowInkAnnotation(final boolean p0);
    
    void xsetShowInkAnnotation(final XmlBoolean p0);
    
    void unsetShowInkAnnotation();
    
    boolean getBackupFile();
    
    XmlBoolean xgetBackupFile();
    
    boolean isSetBackupFile();
    
    void setBackupFile(final boolean p0);
    
    void xsetBackupFile(final XmlBoolean p0);
    
    void unsetBackupFile();
    
    boolean getSaveExternalLinkValues();
    
    XmlBoolean xgetSaveExternalLinkValues();
    
    boolean isSetSaveExternalLinkValues();
    
    void setSaveExternalLinkValues(final boolean p0);
    
    void xsetSaveExternalLinkValues(final XmlBoolean p0);
    
    void unsetSaveExternalLinkValues();
    
    STUpdateLinks.Enum getUpdateLinks();
    
    STUpdateLinks xgetUpdateLinks();
    
    boolean isSetUpdateLinks();
    
    void setUpdateLinks(final STUpdateLinks.Enum p0);
    
    void xsetUpdateLinks(final STUpdateLinks p0);
    
    void unsetUpdateLinks();
    
    String getCodeName();
    
    XmlString xgetCodeName();
    
    boolean isSetCodeName();
    
    void setCodeName(final String p0);
    
    void xsetCodeName(final XmlString p0);
    
    void unsetCodeName();
    
    boolean getHidePivotFieldList();
    
    XmlBoolean xgetHidePivotFieldList();
    
    boolean isSetHidePivotFieldList();
    
    void setHidePivotFieldList(final boolean p0);
    
    void xsetHidePivotFieldList(final XmlBoolean p0);
    
    void unsetHidePivotFieldList();
    
    boolean getShowPivotChartFilter();
    
    XmlBoolean xgetShowPivotChartFilter();
    
    boolean isSetShowPivotChartFilter();
    
    void setShowPivotChartFilter(final boolean p0);
    
    void xsetShowPivotChartFilter(final XmlBoolean p0);
    
    void unsetShowPivotChartFilter();
    
    boolean getAllowRefreshQuery();
    
    XmlBoolean xgetAllowRefreshQuery();
    
    boolean isSetAllowRefreshQuery();
    
    void setAllowRefreshQuery(final boolean p0);
    
    void xsetAllowRefreshQuery(final XmlBoolean p0);
    
    void unsetAllowRefreshQuery();
    
    boolean getPublishItems();
    
    XmlBoolean xgetPublishItems();
    
    boolean isSetPublishItems();
    
    void setPublishItems(final boolean p0);
    
    void xsetPublishItems(final XmlBoolean p0);
    
    void unsetPublishItems();
    
    boolean getCheckCompatibility();
    
    XmlBoolean xgetCheckCompatibility();
    
    boolean isSetCheckCompatibility();
    
    void setCheckCompatibility(final boolean p0);
    
    void xsetCheckCompatibility(final XmlBoolean p0);
    
    void unsetCheckCompatibility();
    
    boolean getAutoCompressPictures();
    
    XmlBoolean xgetAutoCompressPictures();
    
    boolean isSetAutoCompressPictures();
    
    void setAutoCompressPictures(final boolean p0);
    
    void xsetAutoCompressPictures(final XmlBoolean p0);
    
    void unsetAutoCompressPictures();
    
    boolean getRefreshAllConnections();
    
    XmlBoolean xgetRefreshAllConnections();
    
    boolean isSetRefreshAllConnections();
    
    void setRefreshAllConnections(final boolean p0);
    
    void xsetRefreshAllConnections(final XmlBoolean p0);
    
    void unsetRefreshAllConnections();
    
    long getDefaultThemeVersion();
    
    XmlUnsignedInt xgetDefaultThemeVersion();
    
    boolean isSetDefaultThemeVersion();
    
    void setDefaultThemeVersion(final long p0);
    
    void xsetDefaultThemeVersion(final XmlUnsignedInt p0);
    
    void unsetDefaultThemeVersion();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTWorkbookPr newInstance() {
            return (CTWorkbookPr)getTypeLoader().newInstance(CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr newInstance(final XmlOptions options) {
            return (CTWorkbookPr)getTypeLoader().newInstance(CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final String xmlAsString) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(xmlAsString, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(xmlAsString, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final File file) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(file, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(file, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final URL u) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(u, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(u, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final InputStream is) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(is, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(is, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final Reader r) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(r, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookPr)getTypeLoader().parse(r, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(sr, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(sr, CTWorkbookPr.type, options);
        }
        
        public static CTWorkbookPr parse(final Node node) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(node, CTWorkbookPr.type, null);
        }
        
        public static CTWorkbookPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTWorkbookPr)getTypeLoader().parse(node, CTWorkbookPr.type, options);
        }
        
        private Factory() {
        }
    }
}
