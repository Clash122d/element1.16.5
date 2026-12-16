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

public interface CTRadarStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctradarstyle77d1type");
    
    STRadarStyle.Enum getVal();
    
    STRadarStyle xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STRadarStyle.Enum p0);
    
    void xsetVal(final STRadarStyle p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRadarStyle newInstance() {
            return (CTRadarStyle)getTypeLoader().newInstance(CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle newInstance(final XmlOptions options) {
            return (CTRadarStyle)getTypeLoader().newInstance(CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final String xmlAsString) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(xmlAsString, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(xmlAsString, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final File file) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(file, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(file, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final URL u) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(u, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(u, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(is, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(is, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final Reader r) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(r, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRadarStyle)getTypeLoader().parse(r, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(sr, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(sr, CTRadarStyle.type, options);
        }
        
        public static CTRadarStyle parse(final Node node) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(node, CTRadarStyle.type, null);
        }
        
        public static CTRadarStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRadarStyle)getTypeLoader().parse(node, CTRadarStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
