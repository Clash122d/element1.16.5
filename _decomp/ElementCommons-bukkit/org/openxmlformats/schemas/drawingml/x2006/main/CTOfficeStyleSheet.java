// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOfficeStyleSheet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctofficestylesheetce25type");
    
    CTBaseStyles getThemeElements();
    
    void setThemeElements(final CTBaseStyles p0);
    
    CTBaseStyles addNewThemeElements();
    
    CTObjectStyleDefaults getObjectDefaults();
    
    boolean isSetObjectDefaults();
    
    void setObjectDefaults(final CTObjectStyleDefaults p0);
    
    CTObjectStyleDefaults addNewObjectDefaults();
    
    void unsetObjectDefaults();
    
    CTColorSchemeList getExtraClrSchemeLst();
    
    boolean isSetExtraClrSchemeLst();
    
    void setExtraClrSchemeLst(final CTColorSchemeList p0);
    
    CTColorSchemeList addNewExtraClrSchemeLst();
    
    void unsetExtraClrSchemeLst();
    
    CTCustomColorList getCustClrLst();
    
    boolean isSetCustClrLst();
    
    void setCustClrLst(final CTCustomColorList p0);
    
    CTCustomColorList addNewCustClrLst();
    
    void unsetCustClrLst();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOfficeStyleSheet newInstance() {
            return (CTOfficeStyleSheet)getTypeLoader().newInstance(CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet newInstance(final XmlOptions options) {
            return (CTOfficeStyleSheet)getTypeLoader().newInstance(CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final String xmlAsString) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(xmlAsString, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(xmlAsString, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final File file) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(file, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(file, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final URL u) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(u, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(u, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final InputStream is) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(is, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(is, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final Reader r) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(r, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(r, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final XMLStreamReader sr) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(sr, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(sr, CTOfficeStyleSheet.type, options);
        }
        
        public static CTOfficeStyleSheet parse(final Node node) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(node, CTOfficeStyleSheet.type, null);
        }
        
        public static CTOfficeStyleSheet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOfficeStyleSheet)getTypeLoader().parse(node, CTOfficeStyleSheet.type, options);
        }
        
        private Factory() {
        }
    }
}
