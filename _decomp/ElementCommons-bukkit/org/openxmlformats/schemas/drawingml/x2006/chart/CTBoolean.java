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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBoolean extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbooleancc3etype");
    
    boolean getVal();
    
    XmlBoolean xgetVal();
    
    boolean isSetVal();
    
    void setVal(final boolean p0);
    
    void xsetVal(final XmlBoolean p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBoolean newInstance() {
            return (CTBoolean)getTypeLoader().newInstance(CTBoolean.type, null);
        }
        
        public static CTBoolean newInstance(final XmlOptions options) {
            return (CTBoolean)getTypeLoader().newInstance(CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final String xmlAsString) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(xmlAsString, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(xmlAsString, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final File file) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(file, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(file, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final URL u) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(u, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(u, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final InputStream is) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(is, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(is, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final Reader r) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(r, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBoolean)getTypeLoader().parse(r, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final XMLStreamReader sr) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(sr, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(sr, CTBoolean.type, options);
        }
        
        public static CTBoolean parse(final Node node) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(node, CTBoolean.type, null);
        }
        
        public static CTBoolean parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBoolean)getTypeLoader().parse(node, CTBoolean.type, options);
        }
        
        private Factory() {
        }
    }
}
