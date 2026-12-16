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

public interface CTNoFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnofillpropertiesbf92type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNoFillProperties newInstance() {
            return (CTNoFillProperties)getTypeLoader().newInstance(CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties newInstance(final XmlOptions options) {
            return (CTNoFillProperties)getTypeLoader().newInstance(CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(xmlAsString, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(xmlAsString, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final File file) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(file, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(file, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(u, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(u, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(is, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(is, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(r, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNoFillProperties)getTypeLoader().parse(r, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(sr, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(sr, CTNoFillProperties.type, options);
        }
        
        public static CTNoFillProperties parse(final Node node) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(node, CTNoFillProperties.type, null);
        }
        
        public static CTNoFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNoFillProperties)getTypeLoader().parse(node, CTNoFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
