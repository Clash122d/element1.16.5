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

public interface CTTextTabStop extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttexttabstopb57btype");
    
    Object getPos();
    
    STCoordinate32 xgetPos();
    
    boolean isSetPos();
    
    void setPos(final Object p0);
    
    void xsetPos(final STCoordinate32 p0);
    
    void unsetPos();
    
    STTextTabAlignType.Enum getAlgn();
    
    STTextTabAlignType xgetAlgn();
    
    boolean isSetAlgn();
    
    void setAlgn(final STTextTabAlignType.Enum p0);
    
    void xsetAlgn(final STTextTabAlignType p0);
    
    void unsetAlgn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextTabStop newInstance() {
            return (CTTextTabStop)getTypeLoader().newInstance(CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop newInstance(final XmlOptions options) {
            return (CTTextTabStop)getTypeLoader().newInstance(CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final String xmlAsString) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(xmlAsString, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(xmlAsString, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final File file) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(file, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(file, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final URL u) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(u, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(u, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final InputStream is) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(is, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(is, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final Reader r) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(r, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextTabStop)getTypeLoader().parse(r, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(sr, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(sr, CTTextTabStop.type, options);
        }
        
        public static CTTextTabStop parse(final Node node) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(node, CTTextTabStop.type, null);
        }
        
        public static CTTextTabStop parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextTabStop)getTypeLoader().parse(node, CTTextTabStop.type, options);
        }
        
        private Factory() {
        }
    }
}
