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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLegacyDrawing extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlegacydrawing49f4type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLegacyDrawing newInstance() {
            return (CTLegacyDrawing)getTypeLoader().newInstance(CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing newInstance(final XmlOptions options) {
            return (CTLegacyDrawing)getTypeLoader().newInstance(CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final String xmlAsString) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(xmlAsString, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(xmlAsString, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final File file) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(file, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(file, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final URL u) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(u, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(u, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final InputStream is) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(is, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(is, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final Reader r) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(r, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLegacyDrawing)getTypeLoader().parse(r, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final XMLStreamReader sr) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(sr, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(sr, CTLegacyDrawing.type, options);
        }
        
        public static CTLegacyDrawing parse(final Node node) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(node, CTLegacyDrawing.type, null);
        }
        
        public static CTLegacyDrawing parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLegacyDrawing)getTypeLoader().parse(node, CTLegacyDrawing.type, options);
        }
        
        private Factory() {
        }
    }
}
