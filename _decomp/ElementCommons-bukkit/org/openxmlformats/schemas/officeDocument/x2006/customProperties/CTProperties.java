// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.customProperties;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctproperties2c18type");
    
    List<CTProperty> getPropertyList();
    
    CTProperty[] getPropertyArray();
    
    CTProperty getPropertyArray(final int p0);
    
    int sizeOfPropertyArray();
    
    void setPropertyArray(final CTProperty[] p0);
    
    void setPropertyArray(final int p0, final CTProperty p1);
    
    CTProperty insertNewProperty(final int p0);
    
    CTProperty addNewProperty();
    
    void removeProperty(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTProperties newInstance() {
            return (CTProperties)getTypeLoader().newInstance(CTProperties.type, null);
        }
        
        public static CTProperties newInstance(final XmlOptions options) {
            return (CTProperties)getTypeLoader().newInstance(CTProperties.type, options);
        }
        
        public static CTProperties parse(final String xmlAsString) throws XmlException {
            return (CTProperties)getTypeLoader().parse(xmlAsString, CTProperties.type, null);
        }
        
        public static CTProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(xmlAsString, CTProperties.type, options);
        }
        
        public static CTProperties parse(final File file) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(file, CTProperties.type, null);
        }
        
        public static CTProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(file, CTProperties.type, options);
        }
        
        public static CTProperties parse(final URL u) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(u, CTProperties.type, null);
        }
        
        public static CTProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(u, CTProperties.type, options);
        }
        
        public static CTProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(is, CTProperties.type, null);
        }
        
        public static CTProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(is, CTProperties.type, options);
        }
        
        public static CTProperties parse(final Reader r) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(r, CTProperties.type, null);
        }
        
        public static CTProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(r, CTProperties.type, options);
        }
        
        public static CTProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTProperties)getTypeLoader().parse(sr, CTProperties.type, null);
        }
        
        public static CTProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(sr, CTProperties.type, options);
        }
        
        public static CTProperties parse(final Node node) throws XmlException {
            return (CTProperties)getTypeLoader().parse(node, CTProperties.type, null);
        }
        
        public static CTProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(node, CTProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
