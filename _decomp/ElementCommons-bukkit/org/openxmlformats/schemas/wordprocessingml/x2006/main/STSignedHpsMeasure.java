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

public interface STSignedHpsMeasure extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stsignedhpsmeasure8e89type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSignedHpsMeasure newValue(final Object obj) {
            return (STSignedHpsMeasure)STSignedHpsMeasure.type.newValue(obj);
        }
        
        public static STSignedHpsMeasure newInstance() {
            return (STSignedHpsMeasure)getTypeLoader().newInstance(STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure newInstance(final XmlOptions options) {
            return (STSignedHpsMeasure)getTypeLoader().newInstance(STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final String xmlAsString) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(xmlAsString, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(xmlAsString, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final File file) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(file, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(file, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final URL u) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(u, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(u, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(is, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(is, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final Reader r) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(r, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSignedHpsMeasure)getTypeLoader().parse(r, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(sr, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(sr, STSignedHpsMeasure.type, options);
        }
        
        public static STSignedHpsMeasure parse(final Node node) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(node, STSignedHpsMeasure.type, null);
        }
        
        public static STSignedHpsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSignedHpsMeasure)getTypeLoader().parse(node, STSignedHpsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
