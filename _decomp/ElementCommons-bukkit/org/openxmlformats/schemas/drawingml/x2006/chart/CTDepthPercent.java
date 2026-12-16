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

public interface CTDepthPercent extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdepthpercent117atype");
    
    Object getVal();
    
    STDepthPercent xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STDepthPercent p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDepthPercent newInstance() {
            return (CTDepthPercent)getTypeLoader().newInstance(CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent newInstance(final XmlOptions options) {
            return (CTDepthPercent)getTypeLoader().newInstance(CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final String xmlAsString) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(xmlAsString, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(xmlAsString, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final File file) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(file, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(file, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final URL u) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(u, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(u, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final InputStream is) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(is, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(is, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final Reader r) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(r, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDepthPercent)getTypeLoader().parse(r, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final XMLStreamReader sr) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(sr, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(sr, CTDepthPercent.type, options);
        }
        
        public static CTDepthPercent parse(final Node node) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(node, CTDepthPercent.type, null);
        }
        
        public static CTDepthPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDepthPercent)getTypeLoader().parse(node, CTDepthPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
