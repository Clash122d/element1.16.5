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

public interface CTLayoutTarget extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlayouttarget1001type");
    
    STLayoutTarget.Enum getVal();
    
    STLayoutTarget xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STLayoutTarget.Enum p0);
    
    void xsetVal(final STLayoutTarget p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLayoutTarget newInstance() {
            return (CTLayoutTarget)getTypeLoader().newInstance(CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget newInstance(final XmlOptions options) {
            return (CTLayoutTarget)getTypeLoader().newInstance(CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final String xmlAsString) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(xmlAsString, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(xmlAsString, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final File file) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(file, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(file, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final URL u) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(u, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(u, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final InputStream is) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(is, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(is, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final Reader r) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(r, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLayoutTarget)getTypeLoader().parse(r, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final XMLStreamReader sr) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(sr, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(sr, CTLayoutTarget.type, options);
        }
        
        public static CTLayoutTarget parse(final Node node) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(node, CTLayoutTarget.type, null);
        }
        
        public static CTLayoutTarget parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLayoutTarget)getTypeLoader().parse(node, CTLayoutTarget.type, options);
        }
        
        private Factory() {
        }
    }
}
