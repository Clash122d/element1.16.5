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

public interface CTExternalReference extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternalreference945ftype");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalReference newInstance() {
            return (CTExternalReference)getTypeLoader().newInstance(CTExternalReference.type, null);
        }
        
        public static CTExternalReference newInstance(final XmlOptions options) {
            return (CTExternalReference)getTypeLoader().newInstance(CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final String xmlAsString) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(xmlAsString, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(xmlAsString, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final File file) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(file, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(file, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final URL u) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(u, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(u, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(is, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(is, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final Reader r) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(r, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalReference)getTypeLoader().parse(r, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(sr, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(sr, CTExternalReference.type, options);
        }
        
        public static CTExternalReference parse(final Node node) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(node, CTExternalReference.type, null);
        }
        
        public static CTExternalReference parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalReference)getTypeLoader().parse(node, CTExternalReference.type, options);
        }
        
        private Factory() {
        }
    }
}
