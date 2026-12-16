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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STConformanceClass;
import org.apache.xmlbeans.SchemaType;

public interface CTDocument1 extends CTDocumentBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdocument64adtype");
    
    CTBody getBody();
    
    boolean isSetBody();
    
    void setBody(final CTBody p0);
    
    CTBody addNewBody();
    
    void unsetBody();
    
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
        
        public static CTDocument1 newInstance() {
            return (CTDocument1)getTypeLoader().newInstance(CTDocument1.type, null);
        }
        
        public static CTDocument1 newInstance(final XmlOptions options) {
            return (CTDocument1)getTypeLoader().newInstance(CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final String xmlAsString) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(xmlAsString, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(xmlAsString, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final File file) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(file, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(file, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final URL u) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(u, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(u, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final InputStream is) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(is, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(is, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final Reader r) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(r, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDocument1)getTypeLoader().parse(r, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final XMLStreamReader sr) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(sr, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(sr, CTDocument1.type, options);
        }
        
        public static CTDocument1 parse(final Node node) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(node, CTDocument1.type, null);
        }
        
        public static CTDocument1 parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDocument1)getTypeLoader().parse(node, CTDocument1.type, options);
        }
        
        private Factory() {
        }
    }
}
