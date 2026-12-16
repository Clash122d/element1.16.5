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
import org.apache.xmlbeans.XmlString;

public interface STGapAmountPercent extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgapamountpercent84b5type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGapAmountPercent newValue(final Object obj) {
            return (STGapAmountPercent)STGapAmountPercent.type.newValue(obj);
        }
        
        public static STGapAmountPercent newInstance() {
            return (STGapAmountPercent)getTypeLoader().newInstance(STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent newInstance(final XmlOptions options) {
            return (STGapAmountPercent)getTypeLoader().newInstance(STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final String xmlAsString) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(xmlAsString, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(xmlAsString, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final File file) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(file, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(file, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final URL u) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(u, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(u, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final InputStream is) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(is, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(is, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final Reader r) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(r, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGapAmountPercent)getTypeLoader().parse(r, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final XMLStreamReader sr) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(sr, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(sr, STGapAmountPercent.type, options);
        }
        
        public static STGapAmountPercent parse(final Node node) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(node, STGapAmountPercent.type, null);
        }
        
        public static STGapAmountPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGapAmountPercent)getTypeLoader().parse(node, STGapAmountPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
