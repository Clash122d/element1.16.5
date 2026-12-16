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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGraphicalObjectData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgraphicalobjectdata66adtype");
    
    String getUri();
    
    XmlToken xgetUri();
    
    void setUri(final String p0);
    
    void xsetUri(final XmlToken p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGraphicalObjectData newInstance() {
            return (CTGraphicalObjectData)getTypeLoader().newInstance(CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData newInstance(final XmlOptions options) {
            return (CTGraphicalObjectData)getTypeLoader().newInstance(CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final String xmlAsString) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(xmlAsString, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(xmlAsString, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final File file) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(file, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(file, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final URL u) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(u, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(u, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final InputStream is) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(is, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(is, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final Reader r) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(r, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObjectData)getTypeLoader().parse(r, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final XMLStreamReader sr) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(sr, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(sr, CTGraphicalObjectData.type, options);
        }
        
        public static CTGraphicalObjectData parse(final Node node) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(node, CTGraphicalObjectData.type, null);
        }
        
        public static CTGraphicalObjectData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGraphicalObjectData)getTypeLoader().parse(node, CTGraphicalObjectData.type, options);
        }
        
        private Factory() {
        }
    }
}
