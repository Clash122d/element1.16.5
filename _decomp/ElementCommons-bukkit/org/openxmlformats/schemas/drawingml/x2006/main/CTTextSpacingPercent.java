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

public interface CTTextSpacingPercent extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextspacingpercent322atype");
    
    Object getVal();
    
    STTextSpacingPercentOrPercentString xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STTextSpacingPercentOrPercentString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextSpacingPercent newInstance() {
            return (CTTextSpacingPercent)getTypeLoader().newInstance(CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent newInstance(final XmlOptions options) {
            return (CTTextSpacingPercent)getTypeLoader().newInstance(CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final String xmlAsString) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(xmlAsString, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(xmlAsString, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final File file) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(file, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(file, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final URL u) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(u, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(u, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final InputStream is) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(is, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(is, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final Reader r) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(r, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacingPercent)getTypeLoader().parse(r, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(sr, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(sr, CTTextSpacingPercent.type, options);
        }
        
        public static CTTextSpacingPercent parse(final Node node) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(node, CTTextSpacingPercent.type, null);
        }
        
        public static CTTextSpacingPercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextSpacingPercent)getTypeLoader().parse(node, CTTextSpacingPercent.type, options);
        }
        
        private Factory() {
        }
    }
}
