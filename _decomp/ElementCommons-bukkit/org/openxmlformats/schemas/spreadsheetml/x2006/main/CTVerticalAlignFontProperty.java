// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STVerticalAlignRun;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTVerticalAlignFontProperty extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctverticalalignfontproperty89f2type");
    
    STVerticalAlignRun.Enum getVal();
    
    STVerticalAlignRun xgetVal();
    
    void setVal(final STVerticalAlignRun.Enum p0);
    
    void xsetVal(final STVerticalAlignRun p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVerticalAlignFontProperty newInstance() {
            return (CTVerticalAlignFontProperty)getTypeLoader().newInstance(CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty newInstance(final XmlOptions options) {
            return (CTVerticalAlignFontProperty)getTypeLoader().newInstance(CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final String xmlAsString) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(xmlAsString, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(xmlAsString, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final File file) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(file, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(file, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final URL u) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(u, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(u, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final InputStream is) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(is, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(is, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final Reader r) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(r, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(r, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final XMLStreamReader sr) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(sr, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(sr, CTVerticalAlignFontProperty.type, options);
        }
        
        public static CTVerticalAlignFontProperty parse(final Node node) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(node, CTVerticalAlignFontProperty.type, null);
        }
        
        public static CTVerticalAlignFontProperty parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignFontProperty)getTypeLoader().parse(node, CTVerticalAlignFontProperty.type, options);
        }
        
        private Factory() {
        }
    }
}
