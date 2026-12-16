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

public interface STPositiveUniversalMeasure extends STUniversalMeasure
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositiveuniversalmeasure3166type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveUniversalMeasure newValue(final Object obj) {
            return (STPositiveUniversalMeasure)STPositiveUniversalMeasure.type.newValue(obj);
        }
        
        public static STPositiveUniversalMeasure newInstance() {
            return (STPositiveUniversalMeasure)getTypeLoader().newInstance(STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure newInstance(final XmlOptions options) {
            return (STPositiveUniversalMeasure)getTypeLoader().newInstance(STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final String xmlAsString) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(xmlAsString, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(xmlAsString, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final File file) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(file, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(file, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final URL u) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(u, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(u, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(is, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(is, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final Reader r) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(r, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(r, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(sr, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(sr, STPositiveUniversalMeasure.type, options);
        }
        
        public static STPositiveUniversalMeasure parse(final Node node) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(node, STPositiveUniversalMeasure.type, null);
        }
        
        public static STPositiveUniversalMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveUniversalMeasure)getTypeLoader().parse(node, STPositiveUniversalMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
