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

public interface CTErrDir extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cterrdirc214type");
    
    STErrDir.Enum getVal();
    
    STErrDir xgetVal();
    
    void setVal(final STErrDir.Enum p0);
    
    void xsetVal(final STErrDir p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTErrDir newInstance() {
            return (CTErrDir)getTypeLoader().newInstance(CTErrDir.type, null);
        }
        
        public static CTErrDir newInstance(final XmlOptions options) {
            return (CTErrDir)getTypeLoader().newInstance(CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final String xmlAsString) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(xmlAsString, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(xmlAsString, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final File file) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(file, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(file, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final URL u) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(u, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(u, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final InputStream is) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(is, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(is, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final Reader r) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(r, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTErrDir)getTypeLoader().parse(r, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final XMLStreamReader sr) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(sr, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(sr, CTErrDir.type, options);
        }
        
        public static CTErrDir parse(final Node node) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(node, CTErrDir.type, null);
        }
        
        public static CTErrDir parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTErrDir)getTypeLoader().parse(node, CTErrDir.type, options);
        }
        
        private Factory() {
        }
    }
}
