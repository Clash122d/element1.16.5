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

public interface CTLineJoinBevel extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinejoinbevel91cdtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineJoinBevel newInstance() {
            return (CTLineJoinBevel)getTypeLoader().newInstance(CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel newInstance(final XmlOptions options) {
            return (CTLineJoinBevel)getTypeLoader().newInstance(CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final String xmlAsString) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(xmlAsString, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(xmlAsString, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final File file) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(file, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(file, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final URL u) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(u, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(u, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final InputStream is) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(is, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(is, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final Reader r) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(r, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinBevel)getTypeLoader().parse(r, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(sr, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(sr, CTLineJoinBevel.type, options);
        }
        
        public static CTLineJoinBevel parse(final Node node) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(node, CTLineJoinBevel.type, null);
        }
        
        public static CTLineJoinBevel parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineJoinBevel)getTypeLoader().parse(node, CTLineJoinBevel.type, options);
        }
        
        private Factory() {
        }
    }
}
