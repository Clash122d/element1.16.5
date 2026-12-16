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
import org.apache.xmlbeans.XmlInt;

public interface STTextPointUnqualified extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextpointunqualifiedc6ebtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextPointUnqualified newValue(final Object obj) {
            return (STTextPointUnqualified)STTextPointUnqualified.type.newValue(obj);
        }
        
        public static STTextPointUnqualified newInstance() {
            return (STTextPointUnqualified)getTypeLoader().newInstance(STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified newInstance(final XmlOptions options) {
            return (STTextPointUnqualified)getTypeLoader().newInstance(STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final String xmlAsString) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(xmlAsString, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(xmlAsString, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final File file) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(file, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(file, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final URL u) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(u, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(u, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final InputStream is) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(is, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(is, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final Reader r) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(r, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextPointUnqualified)getTypeLoader().parse(r, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final XMLStreamReader sr) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(sr, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(sr, STTextPointUnqualified.type, options);
        }
        
        public static STTextPointUnqualified parse(final Node node) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(node, STTextPointUnqualified.type, null);
        }
        
        public static STTextPointUnqualified parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextPointUnqualified)getTypeLoader().parse(node, STTextPointUnqualified.type, options);
        }
        
        private Factory() {
        }
    }
}
