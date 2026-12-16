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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTXmlPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxmlpr2c58type");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getMapId();
    
    XmlUnsignedInt xgetMapId();
    
    void setMapId(final long p0);
    
    void xsetMapId(final XmlUnsignedInt p0);
    
    String getXpath();
    
    STXstring xgetXpath();
    
    void setXpath(final String p0);
    
    void xsetXpath(final STXstring p0);
    
    String getXmlDataType();
    
    STXmlDataType xgetXmlDataType();
    
    void setXmlDataType(final String p0);
    
    void xsetXmlDataType(final STXmlDataType p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXmlPr newInstance() {
            return (CTXmlPr)getTypeLoader().newInstance(CTXmlPr.type, null);
        }
        
        public static CTXmlPr newInstance(final XmlOptions options) {
            return (CTXmlPr)getTypeLoader().newInstance(CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final String xmlAsString) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(xmlAsString, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(xmlAsString, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final File file) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(file, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(file, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final URL u) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(u, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(u, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final InputStream is) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(is, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(is, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final Reader r) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(r, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlPr)getTypeLoader().parse(r, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(sr, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(sr, CTXmlPr.type, options);
        }
        
        public static CTXmlPr parse(final Node node) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(node, CTXmlPr.type, null);
        }
        
        public static CTXmlPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXmlPr)getTypeLoader().parse(node, CTXmlPr.type, options);
        }
        
        private Factory() {
        }
    }
}
