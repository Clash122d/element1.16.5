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
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTMapInfo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmapinfo1a09type");
    
    List<CTSchema> getSchemaList();
    
    CTSchema[] getSchemaArray();
    
    CTSchema getSchemaArray(final int p0);
    
    int sizeOfSchemaArray();
    
    void setSchemaArray(final CTSchema[] p0);
    
    void setSchemaArray(final int p0, final CTSchema p1);
    
    CTSchema insertNewSchema(final int p0);
    
    CTSchema addNewSchema();
    
    void removeSchema(final int p0);
    
    List<CTMap> getMapList();
    
    CTMap[] getMapArray();
    
    CTMap getMapArray(final int p0);
    
    int sizeOfMapArray();
    
    void setMapArray(final CTMap[] p0);
    
    void setMapArray(final int p0, final CTMap p1);
    
    CTMap insertNewMap(final int p0);
    
    CTMap addNewMap();
    
    void removeMap(final int p0);
    
    String getSelectionNamespaces();
    
    XmlString xgetSelectionNamespaces();
    
    void setSelectionNamespaces(final String p0);
    
    void xsetSelectionNamespaces(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMapInfo newInstance() {
            return (CTMapInfo)getTypeLoader().newInstance(CTMapInfo.type, null);
        }
        
        public static CTMapInfo newInstance(final XmlOptions options) {
            return (CTMapInfo)getTypeLoader().newInstance(CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final String xmlAsString) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(xmlAsString, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(xmlAsString, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final File file) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(file, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(file, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final URL u) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(u, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(u, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final InputStream is) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(is, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(is, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final Reader r) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(r, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMapInfo)getTypeLoader().parse(r, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final XMLStreamReader sr) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(sr, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(sr, CTMapInfo.type, options);
        }
        
        public static CTMapInfo parse(final Node node) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(node, CTMapInfo.type, null);
        }
        
        public static CTMapInfo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMapInfo)getTypeLoader().parse(node, CTMapInfo.type, options);
        }
        
        private Factory() {
        }
    }
}
