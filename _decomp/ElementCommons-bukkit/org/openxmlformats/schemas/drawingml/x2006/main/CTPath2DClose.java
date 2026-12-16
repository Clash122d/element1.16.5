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
import org.apache.xmlbeans.XmlObject;

public interface CTPath2DClose extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2dclose09f2type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2DClose newInstance() {
            return (CTPath2DClose)getTypeLoader().newInstance(CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose newInstance(final XmlOptions options) {
            return (CTPath2DClose)getTypeLoader().newInstance(CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final String xmlAsString) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(xmlAsString, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(xmlAsString, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final File file) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(file, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(file, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final URL u) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(u, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(u, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(is, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(is, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final Reader r) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(r, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DClose)getTypeLoader().parse(r, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(sr, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(sr, CTPath2DClose.type, options);
        }
        
        public static CTPath2DClose parse(final Node node) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(node, CTPath2DClose.type, null);
        }
        
        public static CTPath2DClose parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2DClose)getTypeLoader().parse(node, CTPath2DClose.type, options);
        }
        
        private Factory() {
        }
    }
}
