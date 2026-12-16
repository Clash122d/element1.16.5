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

public interface CTHPercent extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthpercent59dftype");
    
    Object getVal();
    
    STHPercent xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STHPercent p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHPercent newInstance() {
            return (CTHPercent)getTypeLoader().newInstance(CTHPercent.type, null);
        }
        
        public static CTHPercent newInstance(final XmlOptions options) {
            return (CTHPercent)getTypeLoader().newInstance(CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final String xmlAsString) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(xmlAsString, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(xmlAsString, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final File file) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(file, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(file, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final URL u) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(u, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(u, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final InputStream is) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(is, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(is, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final Reader r) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(r, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHPercent)getTypeLoader().parse(r, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final XMLStreamReader sr) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(sr, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(sr, CTHPercent.type, options);
        }
        
        public static CTHPercent parse(final Node node) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(node, CTHPercent.type, null);
        }
        
        public static CTHPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHPercent)getTypeLoader().parse(node, CTHPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
