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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRel extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrel4519type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRel newInstance() {
            return (CTRel)getTypeLoader().newInstance(CTRel.type, null);
        }
        
        public static CTRel newInstance(final XmlOptions options) {
            return (CTRel)getTypeLoader().newInstance(CTRel.type, options);
        }
        
        public static CTRel parse(final String xmlAsString) throws XmlException {
            return (CTRel)getTypeLoader().parse(xmlAsString, CTRel.type, null);
        }
        
        public static CTRel parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRel)getTypeLoader().parse(xmlAsString, CTRel.type, options);
        }
        
        public static CTRel parse(final File file) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(file, CTRel.type, null);
        }
        
        public static CTRel parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(file, CTRel.type, options);
        }
        
        public static CTRel parse(final URL u) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(u, CTRel.type, null);
        }
        
        public static CTRel parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(u, CTRel.type, options);
        }
        
        public static CTRel parse(final InputStream is) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(is, CTRel.type, null);
        }
        
        public static CTRel parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(is, CTRel.type, options);
        }
        
        public static CTRel parse(final Reader r) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(r, CTRel.type, null);
        }
        
        public static CTRel parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRel)getTypeLoader().parse(r, CTRel.type, options);
        }
        
        public static CTRel parse(final XMLStreamReader sr) throws XmlException {
            return (CTRel)getTypeLoader().parse(sr, CTRel.type, null);
        }
        
        public static CTRel parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRel)getTypeLoader().parse(sr, CTRel.type, options);
        }
        
        public static CTRel parse(final Node node) throws XmlException {
            return (CTRel)getTypeLoader().parse(node, CTRel.type, null);
        }
        
        public static CTRel parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRel)getTypeLoader().parse(node, CTRel.type, options);
        }
        
        private Factory() {
        }
    }
}
