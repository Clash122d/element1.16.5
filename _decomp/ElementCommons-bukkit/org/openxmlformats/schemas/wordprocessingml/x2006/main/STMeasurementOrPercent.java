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

public interface STMeasurementOrPercent extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stmeasurementorpercent3292type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STMeasurementOrPercent newValue(final Object obj) {
            return (STMeasurementOrPercent)STMeasurementOrPercent.type.newValue(obj);
        }
        
        public static STMeasurementOrPercent newInstance() {
            return (STMeasurementOrPercent)getTypeLoader().newInstance(STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent newInstance(final XmlOptions options) {
            return (STMeasurementOrPercent)getTypeLoader().newInstance(STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final String xmlAsString) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(xmlAsString, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(xmlAsString, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final File file) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(file, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(file, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final URL u) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(u, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(u, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final InputStream is) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(is, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(is, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final Reader r) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(r, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STMeasurementOrPercent)getTypeLoader().parse(r, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final XMLStreamReader sr) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(sr, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(sr, STMeasurementOrPercent.type, options);
        }
        
        public static STMeasurementOrPercent parse(final Node node) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(node, STMeasurementOrPercent.type, null);
        }
        
        public static STMeasurementOrPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STMeasurementOrPercent)getTypeLoader().parse(node, STMeasurementOrPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
