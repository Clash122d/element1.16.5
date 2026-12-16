// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEmbeddedFontDataId extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctembeddedfontdataid7d67type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEmbeddedFontDataId newInstance() {
            return (CTEmbeddedFontDataId)getTypeLoader().newInstance(CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId newInstance(final XmlOptions options) {
            return (CTEmbeddedFontDataId)getTypeLoader().newInstance(CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final String xmlAsString) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(xmlAsString, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(xmlAsString, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final File file) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(file, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(file, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final URL u) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(u, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(u, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final InputStream is) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(is, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(is, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final Reader r) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(r, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(r, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final XMLStreamReader sr) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(sr, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(sr, CTEmbeddedFontDataId.type, options);
        }
        
        public static CTEmbeddedFontDataId parse(final Node node) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(node, CTEmbeddedFontDataId.type, null);
        }
        
        public static CTEmbeddedFontDataId parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEmbeddedFontDataId)getTypeLoader().parse(node, CTEmbeddedFontDataId.type, options);
        }
        
        private Factory() {
        }
    }
}
