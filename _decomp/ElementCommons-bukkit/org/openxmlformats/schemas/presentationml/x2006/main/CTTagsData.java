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

public interface CTTagsData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttagsdatac662type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTagsData newInstance() {
            return (CTTagsData)getTypeLoader().newInstance(CTTagsData.type, null);
        }
        
        public static CTTagsData newInstance(final XmlOptions options) {
            return (CTTagsData)getTypeLoader().newInstance(CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final String xmlAsString) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(xmlAsString, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(xmlAsString, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final File file) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(file, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(file, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final URL u) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(u, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(u, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final InputStream is) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(is, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(is, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final Reader r) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(r, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTagsData)getTypeLoader().parse(r, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final XMLStreamReader sr) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(sr, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(sr, CTTagsData.type, options);
        }
        
        public static CTTagsData parse(final Node node) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(node, CTTagsData.type, null);
        }
        
        public static CTTagsData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTagsData)getTypeLoader().parse(node, CTTagsData.type, options);
        }
        
        private Factory() {
        }
    }
}
