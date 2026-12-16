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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumVal extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumval2fe1type");
    
    String getV();
    
    STXstring xgetV();
    
    void setV(final String p0);
    
    void xsetV(final STXstring p0);
    
    long getIdx();
    
    XmlUnsignedInt xgetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final XmlUnsignedInt p0);
    
    String getFormatCode();
    
    STXstring xgetFormatCode();
    
    boolean isSetFormatCode();
    
    void setFormatCode(final String p0);
    
    void xsetFormatCode(final STXstring p0);
    
    void unsetFormatCode();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumVal newInstance() {
            return (CTNumVal)getTypeLoader().newInstance(CTNumVal.type, null);
        }
        
        public static CTNumVal newInstance(final XmlOptions options) {
            return (CTNumVal)getTypeLoader().newInstance(CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final String xmlAsString) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(xmlAsString, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(xmlAsString, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final File file) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(file, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(file, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final URL u) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(u, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(u, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final InputStream is) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(is, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(is, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final Reader r) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(r, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumVal)getTypeLoader().parse(r, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(sr, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(sr, CTNumVal.type, options);
        }
        
        public static CTNumVal parse(final Node node) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(node, CTNumVal.type, null);
        }
        
        public static CTNumVal parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumVal)getTypeLoader().parse(node, CTNumVal.type, options);
        }
        
        private Factory() {
        }
    }
}
