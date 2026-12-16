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

public interface STTextIndent extends STCoordinate32Unqualified
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextindent16e4type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextIndent newValue(final Object obj) {
            return (STTextIndent)STTextIndent.type.newValue(obj);
        }
        
        public static STTextIndent newInstance() {
            return (STTextIndent)getTypeLoader().newInstance(STTextIndent.type, null);
        }
        
        public static STTextIndent newInstance(final XmlOptions options) {
            return (STTextIndent)getTypeLoader().newInstance(STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final String xmlAsString) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(xmlAsString, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(xmlAsString, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final File file) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(file, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(file, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final URL u) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(u, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(u, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final InputStream is) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(is, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(is, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final Reader r) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(r, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextIndent)getTypeLoader().parse(r, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final XMLStreamReader sr) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(sr, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(sr, STTextIndent.type, options);
        }
        
        public static STTextIndent parse(final Node node) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(node, STTextIndent.type, null);
        }
        
        public static STTextIndent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextIndent)getTypeLoader().parse(node, STTextIndent.type, options);
        }
        
        private Factory() {
        }
    }
}
