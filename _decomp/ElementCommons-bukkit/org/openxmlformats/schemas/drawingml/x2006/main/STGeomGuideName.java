// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlToken;

public interface STGeomGuideName extends XmlToken
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgeomguidename366ctype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGeomGuideName newValue(final Object obj) {
            return (STGeomGuideName)STGeomGuideName.type.newValue(obj);
        }
        
        public static STGeomGuideName newInstance() {
            return (STGeomGuideName)getTypeLoader().newInstance(STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName newInstance(final XmlOptions options) {
            return (STGeomGuideName)getTypeLoader().newInstance(STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final String xmlAsString) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(xmlAsString, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(xmlAsString, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final File file) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(file, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(file, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final URL u) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(u, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(u, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final InputStream is) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(is, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(is, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final Reader r) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(r, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideName)getTypeLoader().parse(r, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final XMLStreamReader sr) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(sr, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(sr, STGeomGuideName.type, options);
        }
        
        public static STGeomGuideName parse(final Node node) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(node, STGeomGuideName.type, null);
        }
        
        public static STGeomGuideName parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGeomGuideName)getTypeLoader().parse(node, STGeomGuideName.type, options);
        }
        
        private Factory() {
        }
    }
}
