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
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STDrawingElementId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdrawingelementid75a4type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDrawingElementId newValue(final Object obj) {
            return (STDrawingElementId)STDrawingElementId.type.newValue(obj);
        }
        
        public static STDrawingElementId newInstance() {
            return (STDrawingElementId)getTypeLoader().newInstance(STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId newInstance(final XmlOptions options) {
            return (STDrawingElementId)getTypeLoader().newInstance(STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final String xmlAsString) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(xmlAsString, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(xmlAsString, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final File file) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(file, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(file, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final URL u) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(u, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(u, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final InputStream is) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(is, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(is, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final Reader r) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(r, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDrawingElementId)getTypeLoader().parse(r, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final XMLStreamReader sr) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(sr, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(sr, STDrawingElementId.type, options);
        }
        
        public static STDrawingElementId parse(final Node node) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(node, STDrawingElementId.type, null);
        }
        
        public static STDrawingElementId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDrawingElementId)getTypeLoader().parse(node, STDrawingElementId.type, options);
        }
        
        private Factory() {
        }
    }
}
