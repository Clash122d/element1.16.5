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

public interface CTDrawing extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdrawing44fdtype");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDrawing newInstance() {
            return (CTDrawing)getTypeLoader().newInstance(CTDrawing.type, null);
        }
        
        public static CTDrawing newInstance(final XmlOptions options) {
            return (CTDrawing)getTypeLoader().newInstance(CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final String xmlAsString) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(xmlAsString, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(xmlAsString, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final File file) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(file, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(file, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final URL u) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(u, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(u, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final InputStream is) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(is, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(is, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final Reader r) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(r, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(r, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final XMLStreamReader sr) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(sr, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(sr, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final Node node) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(node, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(node, CTDrawing.type, options);
        }
        
        private Factory() {
        }
    }
}
