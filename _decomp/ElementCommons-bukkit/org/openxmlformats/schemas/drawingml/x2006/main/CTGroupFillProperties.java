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

public interface CTGroupFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroupfillpropertiesec66type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGroupFillProperties newInstance() {
            return (CTGroupFillProperties)getTypeLoader().newInstance(CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties newInstance(final XmlOptions options) {
            return (CTGroupFillProperties)getTypeLoader().newInstance(CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(xmlAsString, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(xmlAsString, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final File file) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(file, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(file, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(u, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(u, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(is, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(is, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(r, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupFillProperties)getTypeLoader().parse(r, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(sr, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(sr, CTGroupFillProperties.type, options);
        }
        
        public static CTGroupFillProperties parse(final Node node) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(node, CTGroupFillProperties.type, null);
        }
        
        public static CTGroupFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroupFillProperties)getTypeLoader().parse(node, CTGroupFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
