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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUnsignedDecimalNumber;

public interface STPointMeasure extends STUnsignedDecimalNumber
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpointmeasurea96atype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPointMeasure newValue(final Object obj) {
            return (STPointMeasure)STPointMeasure.type.newValue(obj);
        }
        
        public static STPointMeasure newInstance() {
            return (STPointMeasure)getTypeLoader().newInstance(STPointMeasure.type, null);
        }
        
        public static STPointMeasure newInstance(final XmlOptions options) {
            return (STPointMeasure)getTypeLoader().newInstance(STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final String xmlAsString) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(xmlAsString, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(xmlAsString, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final File file) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(file, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(file, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final URL u) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(u, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(u, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(is, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(is, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final Reader r) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(r, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPointMeasure)getTypeLoader().parse(r, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(sr, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(sr, STPointMeasure.type, options);
        }
        
        public static STPointMeasure parse(final Node node) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(node, STPointMeasure.type, null);
        }
        
        public static STPointMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPointMeasure)getTypeLoader().parse(node, STPointMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
