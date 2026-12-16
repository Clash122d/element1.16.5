// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface RelType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("reltype05f2type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static RelType newInstance() {
            return (RelType)getTypeLoader().newInstance(RelType.type, null);
        }
        
        public static RelType newInstance(final XmlOptions options) {
            return (RelType)getTypeLoader().newInstance(RelType.type, options);
        }
        
        public static RelType parse(final String xmlAsString) throws XmlException {
            return (RelType)getTypeLoader().parse(xmlAsString, RelType.type, null);
        }
        
        public static RelType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (RelType)getTypeLoader().parse(xmlAsString, RelType.type, options);
        }
        
        public static RelType parse(final File file) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(file, RelType.type, null);
        }
        
        public static RelType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(file, RelType.type, options);
        }
        
        public static RelType parse(final URL u) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(u, RelType.type, null);
        }
        
        public static RelType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(u, RelType.type, options);
        }
        
        public static RelType parse(final InputStream is) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(is, RelType.type, null);
        }
        
        public static RelType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(is, RelType.type, options);
        }
        
        public static RelType parse(final Reader r) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(r, RelType.type, null);
        }
        
        public static RelType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (RelType)getTypeLoader().parse(r, RelType.type, options);
        }
        
        public static RelType parse(final XMLStreamReader sr) throws XmlException {
            return (RelType)getTypeLoader().parse(sr, RelType.type, null);
        }
        
        public static RelType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (RelType)getTypeLoader().parse(sr, RelType.type, options);
        }
        
        public static RelType parse(final Node node) throws XmlException {
            return (RelType)getTypeLoader().parse(node, RelType.type, null);
        }
        
        public static RelType parse(final Node node, final XmlOptions options) throws XmlException {
            return (RelType)getTypeLoader().parse(node, RelType.type, options);
        }
        
        private Factory() {
        }
    }
}
