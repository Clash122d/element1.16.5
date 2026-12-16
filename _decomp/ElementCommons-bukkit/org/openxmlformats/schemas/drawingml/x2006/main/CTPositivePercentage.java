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

public interface CTPositivePercentage extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpositivepercentage2f8etype");
    
    Object getVal();
    
    STPositivePercentage xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STPositivePercentage p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPositivePercentage newInstance() {
            return (CTPositivePercentage)getTypeLoader().newInstance(CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage newInstance(final XmlOptions options) {
            return (CTPositivePercentage)getTypeLoader().newInstance(CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final String xmlAsString) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(xmlAsString, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(xmlAsString, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final File file) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(file, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(file, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final URL u) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(u, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(u, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final InputStream is) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(is, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(is, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final Reader r) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(r, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPositivePercentage)getTypeLoader().parse(r, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final XMLStreamReader sr) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(sr, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(sr, CTPositivePercentage.type, options);
        }
        
        public static CTPositivePercentage parse(final Node node) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(node, CTPositivePercentage.type, null);
        }
        
        public static CTPositivePercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPositivePercentage)getTypeLoader().parse(node, CTPositivePercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
