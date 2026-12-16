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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STTextSpacingPercentOrPercentString extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextspacingpercentorpercentstringd0e5type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextSpacingPercentOrPercentString newValue(final Object obj) {
            return (STTextSpacingPercentOrPercentString)STTextSpacingPercentOrPercentString.type.newValue(obj);
        }
        
        public static STTextSpacingPercentOrPercentString newInstance() {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().newInstance(STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString newInstance(final XmlOptions options) {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().newInstance(STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final String xmlAsString) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(xmlAsString, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(xmlAsString, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final File file) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(file, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(file, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final URL u) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(u, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(u, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final InputStream is) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(is, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(is, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final Reader r) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(r, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(r, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final XMLStreamReader sr) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(sr, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(sr, STTextSpacingPercentOrPercentString.type, options);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final Node node) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(node, STTextSpacingPercentOrPercentString.type, null);
        }
        
        public static STTextSpacingPercentOrPercentString parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextSpacingPercentOrPercentString)getTypeLoader().parse(node, STTextSpacingPercentOrPercentString.type, options);
        }
        
        private Factory() {
        }
    }
}
