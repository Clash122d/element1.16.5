// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing;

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
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STWrapDistance extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stwrapdistanceea50type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STWrapDistance newValue(final Object obj) {
            return (STWrapDistance)STWrapDistance.type.newValue(obj);
        }
        
        public static STWrapDistance newInstance() {
            return (STWrapDistance)getTypeLoader().newInstance(STWrapDistance.type, null);
        }
        
        public static STWrapDistance newInstance(final XmlOptions options) {
            return (STWrapDistance)getTypeLoader().newInstance(STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final String xmlAsString) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(xmlAsString, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(xmlAsString, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final File file) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(file, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(file, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final URL u) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(u, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(u, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final InputStream is) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(is, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(is, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final Reader r) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(r, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STWrapDistance)getTypeLoader().parse(r, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final XMLStreamReader sr) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(sr, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(sr, STWrapDistance.type, options);
        }
        
        public static STWrapDistance parse(final Node node) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(node, STWrapDistance.type, null);
        }
        
        public static STWrapDistance parse(final Node node, final XmlOptions options) throws XmlException {
            return (STWrapDistance)getTypeLoader().parse(node, STWrapDistance.type, options);
        }
        
        private Factory() {
        }
    }
}
