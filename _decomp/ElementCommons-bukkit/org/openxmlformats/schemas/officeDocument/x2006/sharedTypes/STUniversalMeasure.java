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
import org.apache.xmlbeans.XmlString;

public interface STUniversalMeasure extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stuniversalmeasure148dtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUniversalMeasure newValue(final Object obj) {
            return (STUniversalMeasure)STUniversalMeasure.type.newValue(obj);
        }
        
        public static STUniversalMeasure newInstance() {
            return (STUniversalMeasure)getTypeLoader().newInstance(STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure newInstance(final XmlOptions options) {
            return (STUniversalMeasure)getTypeLoader().newInstance(STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final String xmlAsString) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(xmlAsString, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(xmlAsString, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final File file) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(file, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(file, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final URL u) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(u, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(u, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(is, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(is, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final Reader r) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(r, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUniversalMeasure)getTypeLoader().parse(r, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(sr, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(sr, STUniversalMeasure.type, options);
        }
        
        public static STUniversalMeasure parse(final Node node) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(node, STUniversalMeasure.type, null);
        }
        
        public static STUniversalMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUniversalMeasure)getTypeLoader().parse(node, STUniversalMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
