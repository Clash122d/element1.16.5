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

public interface CTPositiveFixedPercentage extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpositivefixedpercentage8966type");
    
    Object getVal();
    
    STPositiveFixedPercentage xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STPositiveFixedPercentage p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPositiveFixedPercentage newInstance() {
            return (CTPositiveFixedPercentage)getTypeLoader().newInstance(CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage newInstance(final XmlOptions options) {
            return (CTPositiveFixedPercentage)getTypeLoader().newInstance(CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final String xmlAsString) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(xmlAsString, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(xmlAsString, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final File file) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(file, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(file, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final URL u) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(u, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(u, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final InputStream is) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(is, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(is, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final Reader r) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(r, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(r, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final XMLStreamReader sr) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(sr, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(sr, CTPositiveFixedPercentage.type, options);
        }
        
        public static CTPositiveFixedPercentage parse(final Node node) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(node, CTPositiveFixedPercentage.type, null);
        }
        
        public static CTPositiveFixedPercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPositiveFixedPercentage)getTypeLoader().parse(node, CTPositiveFixedPercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
