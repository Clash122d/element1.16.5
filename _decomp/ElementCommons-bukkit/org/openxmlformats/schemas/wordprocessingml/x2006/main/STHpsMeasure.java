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

public interface STHpsMeasure extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sthpsmeasurec985type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STHpsMeasure newValue(final Object obj) {
            return (STHpsMeasure)STHpsMeasure.type.newValue(obj);
        }
        
        public static STHpsMeasure newInstance() {
            return (STHpsMeasure)getTypeLoader().newInstance(STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure newInstance(final XmlOptions options) {
            return (STHpsMeasure)getTypeLoader().newInstance(STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final String xmlAsString) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(xmlAsString, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(xmlAsString, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final File file) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(file, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(file, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final URL u) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(u, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(u, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(is, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(is, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final Reader r) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(r, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STHpsMeasure)getTypeLoader().parse(r, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(sr, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(sr, STHpsMeasure.type, options);
        }
        
        public static STHpsMeasure parse(final Node node) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(node, STHpsMeasure.type, null);
        }
        
        public static STHpsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (STHpsMeasure)getTypeLoader().parse(node, STHpsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
