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
import org.apache.xmlbeans.XmlInt;

public interface STAngle extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stangle8074type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAngle newValue(final Object obj) {
            return (STAngle)STAngle.type.newValue(obj);
        }
        
        public static STAngle newInstance() {
            return (STAngle)getTypeLoader().newInstance(STAngle.type, null);
        }
        
        public static STAngle newInstance(final XmlOptions options) {
            return (STAngle)getTypeLoader().newInstance(STAngle.type, options);
        }
        
        public static STAngle parse(final String xmlAsString) throws XmlException {
            return (STAngle)getTypeLoader().parse(xmlAsString, STAngle.type, null);
        }
        
        public static STAngle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAngle)getTypeLoader().parse(xmlAsString, STAngle.type, options);
        }
        
        public static STAngle parse(final File file) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(file, STAngle.type, null);
        }
        
        public static STAngle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(file, STAngle.type, options);
        }
        
        public static STAngle parse(final URL u) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(u, STAngle.type, null);
        }
        
        public static STAngle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(u, STAngle.type, options);
        }
        
        public static STAngle parse(final InputStream is) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(is, STAngle.type, null);
        }
        
        public static STAngle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(is, STAngle.type, options);
        }
        
        public static STAngle parse(final Reader r) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(r, STAngle.type, null);
        }
        
        public static STAngle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAngle)getTypeLoader().parse(r, STAngle.type, options);
        }
        
        public static STAngle parse(final XMLStreamReader sr) throws XmlException {
            return (STAngle)getTypeLoader().parse(sr, STAngle.type, null);
        }
        
        public static STAngle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAngle)getTypeLoader().parse(sr, STAngle.type, options);
        }
        
        public static STAngle parse(final Node node) throws XmlException {
            return (STAngle)getTypeLoader().parse(node, STAngle.type, null);
        }
        
        public static STAngle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAngle)getTypeLoader().parse(node, STAngle.type, options);
        }
        
        private Factory() {
        }
    }
}
