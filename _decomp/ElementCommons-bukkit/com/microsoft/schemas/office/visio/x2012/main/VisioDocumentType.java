// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface VisioDocumentType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("visiodocumenttypebfcatype");
    
    DocumentSettingsType getDocumentSettings();
    
    boolean isSetDocumentSettings();
    
    void setDocumentSettings(final DocumentSettingsType p0);
    
    DocumentSettingsType addNewDocumentSettings();
    
    void unsetDocumentSettings();
    
    ColorsType getColors();
    
    boolean isSetColors();
    
    void setColors(final ColorsType p0);
    
    ColorsType addNewColors();
    
    void unsetColors();
    
    FaceNamesType getFaceNames();
    
    boolean isSetFaceNames();
    
    void setFaceNames(final FaceNamesType p0);
    
    FaceNamesType addNewFaceNames();
    
    void unsetFaceNames();
    
    StyleSheetsType getStyleSheets();
    
    boolean isSetStyleSheets();
    
    void setStyleSheets(final StyleSheetsType p0);
    
    StyleSheetsType addNewStyleSheets();
    
    void unsetStyleSheets();
    
    DocumentSheetType getDocumentSheet();
    
    boolean isSetDocumentSheet();
    
    void setDocumentSheet(final DocumentSheetType p0);
    
    DocumentSheetType addNewDocumentSheet();
    
    void unsetDocumentSheet();
    
    EventListType getEventList();
    
    boolean isSetEventList();
    
    void setEventList(final EventListType p0);
    
    EventListType addNewEventList();
    
    void unsetEventList();
    
    HeaderFooterType getHeaderFooter();
    
    boolean isSetHeaderFooter();
    
    void setHeaderFooter(final HeaderFooterType p0);
    
    HeaderFooterType addNewHeaderFooter();
    
    void unsetHeaderFooter();
    
    PublishSettingsType getPublishSettings();
    
    boolean isSetPublishSettings();
    
    void setPublishSettings(final PublishSettingsType p0);
    
    PublishSettingsType addNewPublishSettings();
    
    void unsetPublishSettings();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static VisioDocumentType newInstance() {
            return (VisioDocumentType)getTypeLoader().newInstance(VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType newInstance(final XmlOptions options) {
            return (VisioDocumentType)getTypeLoader().newInstance(VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final String xmlAsString) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(xmlAsString, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(xmlAsString, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final File file) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(file, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(file, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final URL u) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(u, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(u, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final InputStream is) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(is, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(is, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final Reader r) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(r, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (VisioDocumentType)getTypeLoader().parse(r, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final XMLStreamReader sr) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(sr, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(sr, VisioDocumentType.type, options);
        }
        
        public static VisioDocumentType parse(final Node node) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(node, VisioDocumentType.type, null);
        }
        
        public static VisioDocumentType parse(final Node node, final XmlOptions options) throws XmlException {
            return (VisioDocumentType)getTypeLoader().parse(node, VisioDocumentType.type, options);
        }
        
        private Factory() {
        }
    }
}
