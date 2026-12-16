// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes;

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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTwipsMeasure extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttwipsmeasure9c4ftype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTwipsMeasure newValue(final Object obj) {
            return (STTwipsMeasure)STTwipsMeasure.type.newValue(obj);
        }
        
        public static STTwipsMeasure newInstance() {
            return (STTwipsMeasure)getTypeLoader().newInstance(STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure newInstance(final XmlOptions options) {
            return (STTwipsMeasure)getTypeLoader().newInstance(STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final String xmlAsString) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(xmlAsString, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(xmlAsString, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final File file) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(file, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(file, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final URL u) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(u, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(u, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(is, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(is, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final Reader r) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(r, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTwipsMeasure)getTypeLoader().parse(r, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(sr, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(sr, STTwipsMeasure.type, options);
        }
        
        public static STTwipsMeasure parse(final Node node) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(node, STTwipsMeasure.type, null);
        }
        
        public static STTwipsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTwipsMeasure)getTypeLoader().parse(node, STTwipsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
