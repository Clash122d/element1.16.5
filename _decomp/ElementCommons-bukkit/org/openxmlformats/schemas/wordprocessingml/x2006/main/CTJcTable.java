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

public interface CTJcTable extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctjctablefa9dtype");
    
    STJcTable.Enum getVal();
    
    STJcTable xgetVal();
    
    void setVal(final STJcTable.Enum p0);
    
    void xsetVal(final STJcTable p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTJcTable newInstance() {
            return (CTJcTable)getTypeLoader().newInstance(CTJcTable.type, null);
        }
        
        public static CTJcTable newInstance(final XmlOptions options) {
            return (CTJcTable)getTypeLoader().newInstance(CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final String xmlAsString) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(xmlAsString, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(xmlAsString, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final File file) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(file, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(file, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final URL u) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(u, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(u, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final InputStream is) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(is, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(is, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final Reader r) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(r, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTJcTable)getTypeLoader().parse(r, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final XMLStreamReader sr) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(sr, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(sr, CTJcTable.type, options);
        }
        
        public static CTJcTable parse(final Node node) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(node, CTJcTable.type, null);
        }
        
        public static CTJcTable parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTJcTable)getTypeLoader().parse(node, CTJcTable.type, options);
        }
        
        private Factory() {
        }
    }
}
