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
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumFmt extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumfmtc0f5type");
    
    String getFormatCode();
    
    STXstring xgetFormatCode();
    
    void setFormatCode(final String p0);
    
    void xsetFormatCode(final STXstring p0);
    
    boolean getSourceLinked();
    
    XmlBoolean xgetSourceLinked();
    
    boolean isSetSourceLinked();
    
    void setSourceLinked(final boolean p0);
    
    void xsetSourceLinked(final XmlBoolean p0);
    
    void unsetSourceLinked();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumFmt newInstance() {
            return (CTNumFmt)getTypeLoader().newInstance(CTNumFmt.type, null);
        }
        
        public static CTNumFmt newInstance(final XmlOptions options) {
            return (CTNumFmt)getTypeLoader().newInstance(CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final String xmlAsString) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(xmlAsString, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(xmlAsString, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final File file) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(file, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(file, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final URL u) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(u, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(u, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final InputStream is) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(is, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(is, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final Reader r) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(r, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmt)getTypeLoader().parse(r, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(sr, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(sr, CTNumFmt.type, options);
        }
        
        public static CTNumFmt parse(final Node node) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(node, CTNumFmt.type, null);
        }
        
        public static CTNumFmt parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumFmt)getTypeLoader().parse(node, CTNumFmt.type, options);
        }
        
        private Factory() {
        }
    }
}
