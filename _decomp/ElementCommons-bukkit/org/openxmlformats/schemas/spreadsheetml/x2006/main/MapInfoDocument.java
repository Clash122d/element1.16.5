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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface MapInfoDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("mapinfo5715doctype");
    
    CTMapInfo getMapInfo();
    
    void setMapInfo(final CTMapInfo p0);
    
    CTMapInfo addNewMapInfo();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MapInfoDocument newInstance() {
            return (MapInfoDocument)getTypeLoader().newInstance(MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument newInstance(final XmlOptions options) {
            return (MapInfoDocument)getTypeLoader().newInstance(MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final String xmlAsString) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(xmlAsString, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(xmlAsString, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final File file) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(file, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(file, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final URL u) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(u, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(u, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final InputStream is) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(is, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(is, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final Reader r) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(r, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MapInfoDocument)getTypeLoader().parse(r, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(sr, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(sr, MapInfoDocument.type, options);
        }
        
        public static MapInfoDocument parse(final Node node) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(node, MapInfoDocument.type, null);
        }
        
        public static MapInfoDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MapInfoDocument)getTypeLoader().parse(node, MapInfoDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
