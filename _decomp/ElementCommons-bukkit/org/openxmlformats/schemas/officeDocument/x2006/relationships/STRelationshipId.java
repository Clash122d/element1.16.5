// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.relationships;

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

public interface STRelationshipId extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("strelationshipid1e94type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STRelationshipId newValue(final Object obj) {
            return (STRelationshipId)STRelationshipId.type.newValue(obj);
        }
        
        public static STRelationshipId newInstance() {
            return (STRelationshipId)getTypeLoader().newInstance(STRelationshipId.type, null);
        }
        
        public static STRelationshipId newInstance(final XmlOptions options) {
            return (STRelationshipId)getTypeLoader().newInstance(STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final String xmlAsString) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(xmlAsString, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(xmlAsString, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final File file) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(file, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(file, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final URL u) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(u, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(u, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final InputStream is) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(is, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(is, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final Reader r) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(r, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STRelationshipId)getTypeLoader().parse(r, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final XMLStreamReader sr) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(sr, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(sr, STRelationshipId.type, options);
        }
        
        public static STRelationshipId parse(final Node node) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(node, STRelationshipId.type, null);
        }
        
        public static STRelationshipId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STRelationshipId)getTypeLoader().parse(node, STRelationshipId.type, options);
        }
        
        private Factory() {
        }
    }
}
