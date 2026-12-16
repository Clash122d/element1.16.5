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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STSignedTwipsMeasure extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsignedtwipsmeasureb227type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSignedTwipsMeasure newValue(final Object obj) {
            return (STSignedTwipsMeasure)STSignedTwipsMeasure.type.newValue(obj);
        }
        
        public static STSignedTwipsMeasure newInstance() {
            return (STSignedTwipsMeasure)getTypeLoader().newInstance(STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure newInstance(final XmlOptions options) {
            return (STSignedTwipsMeasure)getTypeLoader().newInstance(STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final String xmlAsString) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(xmlAsString, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(xmlAsString, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final File file) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(file, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(file, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final URL u) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(u, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(u, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(is, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(is, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final Reader r) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(r, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(r, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(sr, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(sr, STSignedTwipsMeasure.type, options);
        }
        
        public static STSignedTwipsMeasure parse(final Node node) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(node, STSignedTwipsMeasure.type, null);
        }
        
        public static STSignedTwipsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSignedTwipsMeasure)getTypeLoader().parse(node, STSignedTwipsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
