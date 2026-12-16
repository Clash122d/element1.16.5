// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTExternalData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternaldata2e07type");
    
    CTBoolean getAutoUpdate();
    
    boolean isSetAutoUpdate();
    
    void setAutoUpdate(final CTBoolean p0);
    
    CTBoolean addNewAutoUpdate();
    
    void unsetAutoUpdate();
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalData newInstance() {
            return (CTExternalData)getTypeLoader().newInstance(CTExternalData.type, null);
        }
        
        public static CTExternalData newInstance(final XmlOptions options) {
            return (CTExternalData)getTypeLoader().newInstance(CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final String xmlAsString) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(xmlAsString, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(xmlAsString, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final File file) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(file, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(file, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final URL u) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(u, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(u, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(is, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(is, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final Reader r) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(r, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalData)getTypeLoader().parse(r, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(sr, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(sr, CTExternalData.type, options);
        }
        
        public static CTExternalData parse(final Node node) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(node, CTExternalData.type, null);
        }
        
        public static CTExternalData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalData)getTypeLoader().parse(node, CTExternalData.type, options);
        }
        
        private Factory() {
        }
    }
}
