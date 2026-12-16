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

public interface CTNumDataSource extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumdatasourcef0bbtype");
    
    CTNumRef getNumRef();
    
    boolean isSetNumRef();
    
    void setNumRef(final CTNumRef p0);
    
    CTNumRef addNewNumRef();
    
    void unsetNumRef();
    
    CTNumData getNumLit();
    
    boolean isSetNumLit();
    
    void setNumLit(final CTNumData p0);
    
    CTNumData addNewNumLit();
    
    void unsetNumLit();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumDataSource newInstance() {
            return (CTNumDataSource)getTypeLoader().newInstance(CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource newInstance(final XmlOptions options) {
            return (CTNumDataSource)getTypeLoader().newInstance(CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final String xmlAsString) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(xmlAsString, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(xmlAsString, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final File file) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(file, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(file, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final URL u) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(u, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(u, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final InputStream is) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(is, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(is, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final Reader r) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(r, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumDataSource)getTypeLoader().parse(r, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(sr, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(sr, CTNumDataSource.type, options);
        }
        
        public static CTNumDataSource parse(final Node node) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(node, CTNumDataSource.type, null);
        }
        
        public static CTNumDataSource parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumDataSource)getTypeLoader().parse(node, CTNumDataSource.type, options);
        }
        
        private Factory() {
        }
    }
}
