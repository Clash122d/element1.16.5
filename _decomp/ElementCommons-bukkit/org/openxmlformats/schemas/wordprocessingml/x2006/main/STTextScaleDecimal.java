// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.XmlInteger;

public interface STTextScaleDecimal extends XmlInteger
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextscaledecimaldee4type");
    
    int getIntValue();
    
    void setIntValue(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextScaleDecimal newValue(final Object obj) {
            return (STTextScaleDecimal)STTextScaleDecimal.type.newValue(obj);
        }
        
        public static STTextScaleDecimal newInstance() {
            return (STTextScaleDecimal)getTypeLoader().newInstance(STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal newInstance(final XmlOptions options) {
            return (STTextScaleDecimal)getTypeLoader().newInstance(STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final String xmlAsString) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(xmlAsString, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(xmlAsString, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final File file) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(file, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(file, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final URL u) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(u, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(u, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final InputStream is) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(is, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(is, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final Reader r) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(r, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextScaleDecimal)getTypeLoader().parse(r, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final XMLStreamReader sr) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(sr, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(sr, STTextScaleDecimal.type, options);
        }
        
        public static STTextScaleDecimal parse(final Node node) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(node, STTextScaleDecimal.type, null);
        }
        
        public static STTextScaleDecimal parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextScaleDecimal)getTypeLoader().parse(node, STTextScaleDecimal.type, options);
        }
        
        private Factory() {
        }
    }
}
