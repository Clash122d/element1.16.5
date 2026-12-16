// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.apache.xmlbeans.XmlDouble;

public interface STLogBase extends XmlDouble
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stlogbase11a1type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STLogBase newValue(final Object obj) {
            return (STLogBase)STLogBase.type.newValue(obj);
        }
        
        public static STLogBase newInstance() {
            return (STLogBase)getTypeLoader().newInstance(STLogBase.type, null);
        }
        
        public static STLogBase newInstance(final XmlOptions options) {
            return (STLogBase)getTypeLoader().newInstance(STLogBase.type, options);
        }
        
        public static STLogBase parse(final String xmlAsString) throws XmlException {
            return (STLogBase)getTypeLoader().parse(xmlAsString, STLogBase.type, null);
        }
        
        public static STLogBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STLogBase)getTypeLoader().parse(xmlAsString, STLogBase.type, options);
        }
        
        public static STLogBase parse(final File file) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(file, STLogBase.type, null);
        }
        
        public static STLogBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(file, STLogBase.type, options);
        }
        
        public static STLogBase parse(final URL u) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(u, STLogBase.type, null);
        }
        
        public static STLogBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(u, STLogBase.type, options);
        }
        
        public static STLogBase parse(final InputStream is) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(is, STLogBase.type, null);
        }
        
        public static STLogBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(is, STLogBase.type, options);
        }
        
        public static STLogBase parse(final Reader r) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(r, STLogBase.type, null);
        }
        
        public static STLogBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STLogBase)getTypeLoader().parse(r, STLogBase.type, options);
        }
        
        public static STLogBase parse(final XMLStreamReader sr) throws XmlException {
            return (STLogBase)getTypeLoader().parse(sr, STLogBase.type, null);
        }
        
        public static STLogBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STLogBase)getTypeLoader().parse(sr, STLogBase.type, options);
        }
        
        public static STLogBase parse(final Node node) throws XmlException {
            return (STLogBase)getTypeLoader().parse(node, STLogBase.type, null);
        }
        
        public static STLogBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (STLogBase)getTypeLoader().parse(node, STLogBase.type, options);
        }
        
        private Factory() {
        }
    }
}
