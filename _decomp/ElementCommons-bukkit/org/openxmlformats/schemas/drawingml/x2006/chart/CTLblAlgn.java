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

public interface CTLblAlgn extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlblalgn133etype");
    
    STLblAlgn.Enum getVal();
    
    STLblAlgn xgetVal();
    
    void setVal(final STLblAlgn.Enum p0);
    
    void xsetVal(final STLblAlgn p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLblAlgn newInstance() {
            return (CTLblAlgn)getTypeLoader().newInstance(CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn newInstance(final XmlOptions options) {
            return (CTLblAlgn)getTypeLoader().newInstance(CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final String xmlAsString) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(xmlAsString, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(xmlAsString, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final File file) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(file, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(file, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final URL u) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(u, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(u, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final InputStream is) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(is, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(is, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final Reader r) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(r, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLblAlgn)getTypeLoader().parse(r, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final XMLStreamReader sr) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(sr, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(sr, CTLblAlgn.type, options);
        }
        
        public static CTLblAlgn parse(final Node node) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(node, CTLblAlgn.type, null);
        }
        
        public static CTLblAlgn parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLblAlgn)getTypeLoader().parse(node, CTLblAlgn.type, options);
        }
        
        private Factory() {
        }
    }
}
