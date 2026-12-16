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

public interface STPositiveFixedAngle extends STAngle
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivefixedangle2503type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveFixedAngle newValue(final Object obj) {
            return (STPositiveFixedAngle)STPositiveFixedAngle.type.newValue(obj);
        }
        
        public static STPositiveFixedAngle newInstance() {
            return (STPositiveFixedAngle)getTypeLoader().newInstance(STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle newInstance(final XmlOptions options) {
            return (STPositiveFixedAngle)getTypeLoader().newInstance(STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final String xmlAsString) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(xmlAsString, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(xmlAsString, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final File file) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(file, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(file, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final URL u) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(u, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(u, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(is, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(is, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final Reader r) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(r, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedAngle)getTypeLoader().parse(r, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(sr, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(sr, STPositiveFixedAngle.type, options);
        }
        
        public static STPositiveFixedAngle parse(final Node node) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(node, STPositiveFixedAngle.type, null);
        }
        
        public static STPositiveFixedAngle parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveFixedAngle)getTypeLoader().parse(node, STPositiveFixedAngle.type, options);
        }
        
        private Factory() {
        }
    }
}
