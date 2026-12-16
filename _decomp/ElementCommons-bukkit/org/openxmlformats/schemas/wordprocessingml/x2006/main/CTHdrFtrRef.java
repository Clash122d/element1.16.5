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
import org.apache.xmlbeans.SchemaType;

public interface CTHdrFtrRef extends CTRel
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthdrftrref224dtype");
    
    STHdrFtr.Enum getType();
    
    STHdrFtr xgetType();
    
    void setType(final STHdrFtr.Enum p0);
    
    void xsetType(final STHdrFtr p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHdrFtrRef newInstance() {
            return (CTHdrFtrRef)getTypeLoader().newInstance(CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef newInstance(final XmlOptions options) {
            return (CTHdrFtrRef)getTypeLoader().newInstance(CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final String xmlAsString) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(xmlAsString, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(xmlAsString, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final File file) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(file, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(file, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final URL u) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(u, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(u, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final InputStream is) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(is, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(is, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final Reader r) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(r, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHdrFtrRef)getTypeLoader().parse(r, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final XMLStreamReader sr) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(sr, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(sr, CTHdrFtrRef.type, options);
        }
        
        public static CTHdrFtrRef parse(final Node node) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(node, CTHdrFtrRef.type, null);
        }
        
        public static CTHdrFtrRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHdrFtrRef)getTypeLoader().parse(node, CTHdrFtrRef.type, options);
        }
        
        private Factory() {
        }
    }
}
