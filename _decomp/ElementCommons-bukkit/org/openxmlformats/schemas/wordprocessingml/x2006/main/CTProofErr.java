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
import org.apache.xmlbeans.XmlObject;

public interface CTProofErr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctprooferr1e07type");
    
    STProofErr.Enum getType();
    
    STProofErr xgetType();
    
    void setType(final STProofErr.Enum p0);
    
    void xsetType(final STProofErr p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTProofErr newInstance() {
            return (CTProofErr)getTypeLoader().newInstance(CTProofErr.type, null);
        }
        
        public static CTProofErr newInstance(final XmlOptions options) {
            return (CTProofErr)getTypeLoader().newInstance(CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final String xmlAsString) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(xmlAsString, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(xmlAsString, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final File file) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(file, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(file, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final URL u) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(u, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(u, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final InputStream is) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(is, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(is, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final Reader r) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(r, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTProofErr)getTypeLoader().parse(r, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final XMLStreamReader sr) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(sr, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(sr, CTProofErr.type, options);
        }
        
        public static CTProofErr parse(final Node node) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(node, CTProofErr.type, null);
        }
        
        public static CTProofErr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTProofErr)getTypeLoader().parse(node, CTProofErr.type, options);
        }
        
        private Factory() {
        }
    }
}
