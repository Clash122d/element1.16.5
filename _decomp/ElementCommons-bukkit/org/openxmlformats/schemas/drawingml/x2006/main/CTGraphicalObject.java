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
import org.apache.xmlbeans.XmlObject;

public interface CTGraphicalObject extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgraphicalobject1ce3type");
    
    CTGraphicalObjectData getGraphicData();
    
    void setGraphicData(final CTGraphicalObjectData p0);
    
    CTGraphicalObjectData addNewGraphicData();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGraphicalObject newInstance() {
            return (CTGraphicalObject)getTypeLoader().newInstance(CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject newInstance(final XmlOptions options) {
            return (CTGraphicalObject)getTypeLoader().newInstance(CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final String xmlAsString) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(xmlAsString, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(xmlAsString, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final File file) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(file, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(file, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final URL u) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(u, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(u, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final InputStream is) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(is, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(is, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final Reader r) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(r, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGraphicalObject)getTypeLoader().parse(r, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final XMLStreamReader sr) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(sr, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(sr, CTGraphicalObject.type, options);
        }
        
        public static CTGraphicalObject parse(final Node node) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(node, CTGraphicalObject.type, null);
        }
        
        public static CTGraphicalObject parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGraphicalObject)getTypeLoader().parse(node, CTGraphicalObject.type, options);
        }
        
        private Factory() {
        }
    }
}
