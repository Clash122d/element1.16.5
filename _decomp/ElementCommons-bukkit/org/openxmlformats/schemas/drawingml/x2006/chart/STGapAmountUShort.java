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
import org.apache.xmlbeans.XmlUnsignedShort;

public interface STGapAmountUShort extends XmlUnsignedShort
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgapamountushort3f61type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGapAmountUShort newValue(final Object obj) {
            return (STGapAmountUShort)STGapAmountUShort.type.newValue(obj);
        }
        
        public static STGapAmountUShort newInstance() {
            return (STGapAmountUShort)getTypeLoader().newInstance(STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort newInstance(final XmlOptions options) {
            return (STGapAmountUShort)getTypeLoader().newInstance(STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final String xmlAsString) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(xmlAsString, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(xmlAsString, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final File file) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(file, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(file, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final URL u) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(u, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(u, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final InputStream is) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(is, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(is, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final Reader r) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(r, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountUShort)getTypeLoader().parse(r, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final XMLStreamReader sr) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(sr, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(sr, STGapAmountUShort.type, options);
        }
        
        public static STGapAmountUShort parse(final Node node) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(node, STGapAmountUShort.type, null);
        }
        
        public static STGapAmountUShort parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGapAmountUShort)getTypeLoader().parse(node, STGapAmountUShort.type, options);
        }
        
        private Factory() {
        }
    }
}
