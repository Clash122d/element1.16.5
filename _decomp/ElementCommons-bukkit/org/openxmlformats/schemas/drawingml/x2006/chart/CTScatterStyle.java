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
import org.apache.xmlbeans.XmlObject;

public interface CTScatterStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctscatterstyle94c9type");
    
    STScatterStyle.Enum getVal();
    
    STScatterStyle xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STScatterStyle.Enum p0);
    
    void xsetVal(final STScatterStyle p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTScatterStyle newInstance() {
            return (CTScatterStyle)getTypeLoader().newInstance(CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle newInstance(final XmlOptions options) {
            return (CTScatterStyle)getTypeLoader().newInstance(CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final String xmlAsString) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(xmlAsString, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(xmlAsString, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final File file) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(file, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(file, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final URL u) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(u, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(u, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(is, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(is, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final Reader r) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(r, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterStyle)getTypeLoader().parse(r, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(sr, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(sr, CTScatterStyle.type, options);
        }
        
        public static CTScatterStyle parse(final Node node) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(node, CTScatterStyle.type, null);
        }
        
        public static CTScatterStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTScatterStyle)getTypeLoader().parse(node, CTScatterStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
