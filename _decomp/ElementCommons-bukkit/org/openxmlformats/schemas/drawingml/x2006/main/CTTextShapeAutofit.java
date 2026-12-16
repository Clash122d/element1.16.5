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

public interface CTTextShapeAutofit extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextshapeautofita009type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextShapeAutofit newInstance() {
            return (CTTextShapeAutofit)getTypeLoader().newInstance(CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit newInstance(final XmlOptions options) {
            return (CTTextShapeAutofit)getTypeLoader().newInstance(CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final String xmlAsString) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(xmlAsString, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(xmlAsString, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final File file) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(file, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(file, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final URL u) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(u, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(u, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final InputStream is) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(is, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(is, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final Reader r) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(r, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextShapeAutofit)getTypeLoader().parse(r, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(sr, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(sr, CTTextShapeAutofit.type, options);
        }
        
        public static CTTextShapeAutofit parse(final Node node) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(node, CTTextShapeAutofit.type, null);
        }
        
        public static CTTextShapeAutofit parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextShapeAutofit)getTypeLoader().parse(node, CTTextShapeAutofit.type, options);
        }
        
        private Factory() {
        }
    }
}
