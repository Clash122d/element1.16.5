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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTConnection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconnection7fb9type");
    
    long getId();
    
    STDrawingElementId xgetId();
    
    void setId(final long p0);
    
    void xsetId(final STDrawingElementId p0);
    
    long getIdx();
    
    XmlUnsignedInt xgetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final XmlUnsignedInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTConnection newInstance() {
            return (CTConnection)getTypeLoader().newInstance(CTConnection.type, null);
        }
        
        public static CTConnection newInstance(final XmlOptions options) {
            return (CTConnection)getTypeLoader().newInstance(CTConnection.type, options);
        }
        
        public static CTConnection parse(final String xmlAsString) throws XmlException {
            return (CTConnection)getTypeLoader().parse(xmlAsString, CTConnection.type, null);
        }
        
        public static CTConnection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConnection)getTypeLoader().parse(xmlAsString, CTConnection.type, options);
        }
        
        public static CTConnection parse(final File file) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(file, CTConnection.type, null);
        }
        
        public static CTConnection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(file, CTConnection.type, options);
        }
        
        public static CTConnection parse(final URL u) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(u, CTConnection.type, null);
        }
        
        public static CTConnection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(u, CTConnection.type, options);
        }
        
        public static CTConnection parse(final InputStream is) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(is, CTConnection.type, null);
        }
        
        public static CTConnection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(is, CTConnection.type, options);
        }
        
        public static CTConnection parse(final Reader r) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(r, CTConnection.type, null);
        }
        
        public static CTConnection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConnection)getTypeLoader().parse(r, CTConnection.type, options);
        }
        
        public static CTConnection parse(final XMLStreamReader sr) throws XmlException {
            return (CTConnection)getTypeLoader().parse(sr, CTConnection.type, null);
        }
        
        public static CTConnection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConnection)getTypeLoader().parse(sr, CTConnection.type, options);
        }
        
        public static CTConnection parse(final Node node) throws XmlException {
            return (CTConnection)getTypeLoader().parse(node, CTConnection.type, null);
        }
        
        public static CTConnection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConnection)getTypeLoader().parse(node, CTConnection.type, options);
        }
        
        private Factory() {
        }
    }
}
