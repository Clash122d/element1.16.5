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

public interface CTPath2DMoveTo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2dmovetoa01etype");
    
    CTAdjPoint2D getPt();
    
    void setPt(final CTAdjPoint2D p0);
    
    CTAdjPoint2D addNewPt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2DMoveTo newInstance() {
            return (CTPath2DMoveTo)getTypeLoader().newInstance(CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo newInstance(final XmlOptions options) {
            return (CTPath2DMoveTo)getTypeLoader().newInstance(CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final String xmlAsString) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(xmlAsString, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(xmlAsString, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final File file) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(file, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(file, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final URL u) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(u, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(u, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(is, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(is, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final Reader r) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(r, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DMoveTo)getTypeLoader().parse(r, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(sr, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(sr, CTPath2DMoveTo.type, options);
        }
        
        public static CTPath2DMoveTo parse(final Node node) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(node, CTPath2DMoveTo.type, null);
        }
        
        public static CTPath2DMoveTo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2DMoveTo)getTypeLoader().parse(node, CTPath2DMoveTo.type, options);
        }
        
        private Factory() {
        }
    }
}
