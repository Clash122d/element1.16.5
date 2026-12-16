// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSmartTagPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsmarttagprf715type");
    
    List<CTAttr> getAttrList();
    
    CTAttr[] getAttrArray();
    
    CTAttr getAttrArray(final int p0);
    
    int sizeOfAttrArray();
    
    void setAttrArray(final CTAttr[] p0);
    
    void setAttrArray(final int p0, final CTAttr p1);
    
    CTAttr insertNewAttr(final int p0);
    
    CTAttr addNewAttr();
    
    void removeAttr(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSmartTagPr newInstance() {
            return (CTSmartTagPr)getTypeLoader().newInstance(CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr newInstance(final XmlOptions options) {
            return (CTSmartTagPr)getTypeLoader().newInstance(CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final String xmlAsString) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(xmlAsString, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(xmlAsString, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final File file) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(file, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(file, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final URL u) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(u, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(u, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(is, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(is, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final Reader r) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(r, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSmartTagPr)getTypeLoader().parse(r, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(sr, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(sr, CTSmartTagPr.type, options);
        }
        
        public static CTSmartTagPr parse(final Node node) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(node, CTSmartTagPr.type, null);
        }
        
        public static CTSmartTagPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSmartTagPr)getTypeLoader().parse(node, CTSmartTagPr.type, options);
        }
        
        private Factory() {
        }
    }
}
