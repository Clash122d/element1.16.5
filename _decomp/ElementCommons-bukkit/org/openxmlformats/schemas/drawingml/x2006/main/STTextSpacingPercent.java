// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface STTextSpacingPercent extends STPercentageDecimal
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextspacingpercentde3atype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextSpacingPercent newValue(final Object obj) {
            return (STTextSpacingPercent)STTextSpacingPercent.type.newValue(obj);
        }
        
        public static STTextSpacingPercent newInstance() {
            return (STTextSpacingPercent)getTypeLoader().newInstance(STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent newInstance(final XmlOptions options) {
            return (STTextSpacingPercent)getTypeLoader().newInstance(STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final String xmlAsString) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(xmlAsString, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(xmlAsString, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final File file) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(file, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(file, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final URL u) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(u, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(u, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final InputStream is) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(is, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(is, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final Reader r) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(r, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercent)getTypeLoader().parse(r, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final XMLStreamReader sr) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(sr, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(sr, STTextSpacingPercent.type, options);
        }
        
        public static STTextSpacingPercent parse(final Node node) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(node, STTextSpacingPercent.type, null);
        }
        
        public static STTextSpacingPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercent)getTypeLoader().parse(node, STTextSpacingPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
