// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTHpsMeasure extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthpsmeasure3795type");
    
    Object getVal();
    
    STHpsMeasure xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STHpsMeasure p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHpsMeasure newInstance() {
            return (CTHpsMeasure)getTypeLoader().newInstance(CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure newInstance(final XmlOptions options) {
            return (CTHpsMeasure)getTypeLoader().newInstance(CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final String xmlAsString) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(xmlAsString, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(xmlAsString, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final File file) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(file, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(file, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final URL u) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(u, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(u, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final InputStream is) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(is, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(is, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final Reader r) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(r, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHpsMeasure)getTypeLoader().parse(r, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final XMLStreamReader sr) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(sr, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(sr, CTHpsMeasure.type, options);
        }
        
        public static CTHpsMeasure parse(final Node node) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(node, CTHpsMeasure.type, null);
        }
        
        public static CTHpsMeasure parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHpsMeasure)getTypeLoader().parse(node, CTHpsMeasure.type, options);
        }
        
        private Factory() {
        }
    }
}
