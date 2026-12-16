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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STVerticalAlignRun;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTVerticalAlignRun extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctverticalalignruncb8ctype");
    
    STVerticalAlignRun.Enum getVal();
    
    STVerticalAlignRun xgetVal();
    
    void setVal(final STVerticalAlignRun.Enum p0);
    
    void xsetVal(final STVerticalAlignRun p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVerticalAlignRun newInstance() {
            return (CTVerticalAlignRun)getTypeLoader().newInstance(CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun newInstance(final XmlOptions options) {
            return (CTVerticalAlignRun)getTypeLoader().newInstance(CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final String xmlAsString) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(xmlAsString, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(xmlAsString, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final File file) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(file, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(file, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final URL u) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(u, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(u, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final InputStream is) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(is, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(is, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final Reader r) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(r, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVerticalAlignRun)getTypeLoader().parse(r, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final XMLStreamReader sr) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(sr, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(sr, CTVerticalAlignRun.type, options);
        }
        
        public static CTVerticalAlignRun parse(final Node node) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(node, CTVerticalAlignRun.type, null);
        }
        
        public static CTVerticalAlignRun parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVerticalAlignRun)getTypeLoader().parse(node, CTVerticalAlignRun.type, options);
        }
        
        private Factory() {
        }
    }
}
