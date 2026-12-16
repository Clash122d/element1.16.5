// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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

public interface SldLayoutDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sldlayout638edoctype");
    
    CTSlideLayout getSldLayout();
    
    void setSldLayout(final CTSlideLayout p0);
    
    CTSlideLayout addNewSldLayout();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SldLayoutDocument newInstance() {
            return (SldLayoutDocument)getTypeLoader().newInstance(SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument newInstance(final XmlOptions options) {
            return (SldLayoutDocument)getTypeLoader().newInstance(SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final String xmlAsString) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(xmlAsString, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(xmlAsString, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final File file) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(file, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(file, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final URL u) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(u, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(u, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final InputStream is) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(is, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(is, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final Reader r) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(r, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SldLayoutDocument)getTypeLoader().parse(r, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(sr, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(sr, SldLayoutDocument.type, options);
        }
        
        public static SldLayoutDocument parse(final Node node) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(node, SldLayoutDocument.type, null);
        }
        
        public static SldLayoutDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SldLayoutDocument)getTypeLoader().parse(node, SldLayoutDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
