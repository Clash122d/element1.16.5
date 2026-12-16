// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature;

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
import org.apache.xmlbeans.XmlString;

public interface CTRelationshipReference extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrelationshipreferencee68ftype");
    
    String getSourceId();
    
    XmlString xgetSourceId();
    
    void setSourceId(final String p0);
    
    void xsetSourceId(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRelationshipReference newInstance() {
            return (CTRelationshipReference)getTypeLoader().newInstance(CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference newInstance(final XmlOptions options) {
            return (CTRelationshipReference)getTypeLoader().newInstance(CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final String xmlAsString) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(xmlAsString, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(xmlAsString, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final File file) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(file, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(file, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final URL u) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(u, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(u, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final InputStream is) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(is, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(is, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final Reader r) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(r, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRelationshipReference)getTypeLoader().parse(r, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final XMLStreamReader sr) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(sr, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(sr, CTRelationshipReference.type, options);
        }
        
        public static CTRelationshipReference parse(final Node node) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(node, CTRelationshipReference.type, null);
        }
        
        public static CTRelationshipReference parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRelationshipReference)getTypeLoader().parse(node, CTRelationshipReference.type, options);
        }
        
        private Factory() {
        }
    }
}
