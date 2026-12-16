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

public interface CTFirstSliceAng extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfirstsliceang0ceetype");
    
    int getVal();
    
    STFirstSliceAng xgetVal();
    
    boolean isSetVal();
    
    void setVal(final int p0);
    
    void xsetVal(final STFirstSliceAng p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFirstSliceAng newInstance() {
            return (CTFirstSliceAng)getTypeLoader().newInstance(CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng newInstance(final XmlOptions options) {
            return (CTFirstSliceAng)getTypeLoader().newInstance(CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final String xmlAsString) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(xmlAsString, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(xmlAsString, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final File file) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(file, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(file, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final URL u) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(u, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(u, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final InputStream is) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(is, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(is, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final Reader r) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(r, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFirstSliceAng)getTypeLoader().parse(r, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final XMLStreamReader sr) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(sr, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(sr, CTFirstSliceAng.type, options);
        }
        
        public static CTFirstSliceAng parse(final Node node) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(node, CTFirstSliceAng.type, null);
        }
        
        public static CTFirstSliceAng parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFirstSliceAng)getTypeLoader().parse(node, CTFirstSliceAng.type, options);
        }
        
        private Factory() {
        }
    }
}
