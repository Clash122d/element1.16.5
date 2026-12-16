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
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTXmlColumnPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxmlcolumnprc14etype");
    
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
    
    boolean getDenormalized();
    
    XmlBoolean xgetDenormalized();
    
    boolean isSetDenormalized();
    
    void setDenormalized(final boolean p0);
    
    void xsetDenormalized(final XmlBoolean p0);
    
    void unsetDenormalized();
    
    String getXmlDataType();
    
    STXmlDataType xgetXmlDataType();
    
    void setXmlDataType(final String p0);
    
    void xsetXmlDataType(final STXmlDataType p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXmlColumnPr newInstance() {
            return (CTXmlColumnPr)getTypeLoader().newInstance(CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr newInstance(final XmlOptions options) {
            return (CTXmlColumnPr)getTypeLoader().newInstance(CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final String xmlAsString) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(xmlAsString, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(xmlAsString, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final File file) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(file, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(file, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final URL u) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(u, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(u, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final InputStream is) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(is, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(is, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final Reader r) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(r, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlColumnPr)getTypeLoader().parse(r, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(sr, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(sr, CTXmlColumnPr.type, options);
        }
        
        public static CTXmlColumnPr parse(final Node node) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(node, CTXmlColumnPr.type, null);
        }
        
        public static CTXmlColumnPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXmlColumnPr)getTypeLoader().parse(node, CTXmlColumnPr.type, options);
        }
        
        private Factory() {
        }
    }
}
