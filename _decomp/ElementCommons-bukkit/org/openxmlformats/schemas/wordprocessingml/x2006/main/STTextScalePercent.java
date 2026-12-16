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
import org.apache.xmlbeans.XmlString;

public interface STTextScalePercent extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextscalepercentf270type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextScalePercent newValue(final Object obj) {
            return (STTextScalePercent)STTextScalePercent.type.newValue(obj);
        }
        
        public static STTextScalePercent newInstance() {
            return (STTextScalePercent)getTypeLoader().newInstance(STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent newInstance(final XmlOptions options) {
            return (STTextScalePercent)getTypeLoader().newInstance(STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final String xmlAsString) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(xmlAsString, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(xmlAsString, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final File file) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(file, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(file, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final URL u) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(u, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(u, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final InputStream is) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(is, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(is, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final Reader r) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(r, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextScalePercent)getTypeLoader().parse(r, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final XMLStreamReader sr) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(sr, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(sr, STTextScalePercent.type, options);
        }
        
        public static STTextScalePercent parse(final Node node) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(node, STTextScalePercent.type, null);
        }
        
        public static STTextScalePercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextScalePercent)getTypeLoader().parse(node, STTextScalePercent.type, options);
        }
        
        private Factory() {
        }
    }
}
