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

public interface STEighthPointMeasure extends STUnsignedDecimalNumber
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("steighthpointmeasure3371type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STEighthPointMeasure newValue(final Object obj) {
            return (STEighthPointMeasure)STEighthPointMeasure.type.newValue(obj);
        }
        
        public static STEighthPointMeasure newInstance() {
            return (STEighthPointMeasure)getTypeLoader().newInstance(STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure newInstance(final XmlOptions options) {
            return (STEighthPointMeasure)getTypeLoader().newInstance(STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final String xmlAsString) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(xmlAsString, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(xmlAsString, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final File file) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(file, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(file, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final URL u) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(u, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(u, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(is, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(is, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final Reader r) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(r, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STEighthPointMeasure)getTypeLoader().parse(r, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(sr, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(sr, STEighthPointMeasure.type, options);
        }
        
        public static STEighthPointMeasure parse(final Node node) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(node, STEighthPointMeasure.type, null);
        }
        
        public static STEighthPointMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STEighthPointMeasure)getTypeLoader().parse(node, STEighthPointMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
