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

public interface CTTablePart extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablepart1140type");
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTablePart newInstance() {
            return (CTTablePart)getTypeLoader().newInstance(CTTablePart.type, null);
        }
        
        public static CTTablePart newInstance(final XmlOptions options) {
            return (CTTablePart)getTypeLoader().newInstance(CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final String xmlAsString) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(xmlAsString, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(xmlAsString, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final File file) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(file, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(file, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final URL u) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(u, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(u, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final InputStream is) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(is, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(is, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final Reader r) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(r, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePart)getTypeLoader().parse(r, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final XMLStreamReader sr) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(sr, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(sr, CTTablePart.type, options);
        }
        
        public static CTTablePart parse(final Node node) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(node, CTTablePart.type, null);
        }
        
        public static CTTablePart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTablePart)getTypeLoader().parse(node, CTTablePart.type, options);
        }
        
        private Factory() {
        }
    }
}
