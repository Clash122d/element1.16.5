// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig;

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

public interface TransformDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("transforme335doctype");
    
    TransformType getTransform();
    
    void setTransform(final TransformType p0);
    
    TransformType addNewTransform();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TransformDocument newInstance() {
            return (TransformDocument)getTypeLoader().newInstance(TransformDocument.type, null);
        }
        
        public static TransformDocument newInstance(final XmlOptions options) {
            return (TransformDocument)getTypeLoader().newInstance(TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final String xmlAsString) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(xmlAsString, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(xmlAsString, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final File file) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(file, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(file, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final URL u) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(u, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(u, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final InputStream is) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(is, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(is, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final Reader r) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(r, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TransformDocument)getTypeLoader().parse(r, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final XMLStreamReader sr) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(sr, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(sr, TransformDocument.type, options);
        }
        
        public static TransformDocument parse(final Node node) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(node, TransformDocument.type, null);
        }
        
        public static TransformDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (TransformDocument)getTypeLoader().parse(node, TransformDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
