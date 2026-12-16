// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface STGapAmount extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgapamount99a8type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGapAmount newValue(final Object obj) {
            return (STGapAmount)STGapAmount.type.newValue(obj);
        }
        
        public static STGapAmount newInstance() {
            return (STGapAmount)getTypeLoader().newInstance(STGapAmount.type, null);
        }
        
        public static STGapAmount newInstance(final XmlOptions options) {
            return (STGapAmount)getTypeLoader().newInstance(STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final String xmlAsString) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(xmlAsString, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(xmlAsString, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final File file) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(file, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(file, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final URL u) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(u, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(u, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final InputStream is) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(is, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(is, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final Reader r) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(r, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmount)getTypeLoader().parse(r, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final XMLStreamReader sr) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(sr, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(sr, STGapAmount.type, options);
        }
        
        public static STGapAmount parse(final Node node) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(node, STGapAmount.type, null);
        }
        
        public static STGapAmount parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGapAmount)getTypeLoader().parse(node, STGapAmount.type, options);
        }
        
        private Factory() {
        }
    }
}
