// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTRelId extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrelida492type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRelId newInstance() {
            return (CTRelId)getTypeLoader().newInstance(CTRelId.type, null);
        }
        
        public static CTRelId newInstance(final XmlOptions options) {
            return (CTRelId)getTypeLoader().newInstance(CTRelId.type, options);
        }
        
        public static CTRelId parse(final String xmlAsString) throws XmlException {
            return (CTRelId)getTypeLoader().parse(xmlAsString, CTRelId.type, null);
        }
        
        public static CTRelId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRelId)getTypeLoader().parse(xmlAsString, CTRelId.type, options);
        }
        
        public static CTRelId parse(final File file) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(file, CTRelId.type, null);
        }
        
        public static CTRelId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(file, CTRelId.type, options);
        }
        
        public static CTRelId parse(final URL u) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(u, CTRelId.type, null);
        }
        
        public static CTRelId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(u, CTRelId.type, options);
        }
        
        public static CTRelId parse(final InputStream is) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(is, CTRelId.type, null);
        }
        
        public static CTRelId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(is, CTRelId.type, options);
        }
        
        public static CTRelId parse(final Reader r) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(r, CTRelId.type, null);
        }
        
        public static CTRelId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRelId)getTypeLoader().parse(r, CTRelId.type, options);
        }
        
        public static CTRelId parse(final XMLStreamReader sr) throws XmlException {
            return (CTRelId)getTypeLoader().parse(sr, CTRelId.type, null);
        }
        
        public static CTRelId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRelId)getTypeLoader().parse(sr, CTRelId.type, options);
        }
        
        public static CTRelId parse(final Node node) throws XmlException {
            return (CTRelId)getTypeLoader().parse(node, CTRelId.type, null);
        }
        
        public static CTRelId parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRelId)getTypeLoader().parse(node, CTRelId.type, options);
        }
        
        private Factory() {
        }
    }
}
