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
import org.apache.xmlbeans.impl.xb.xmlschema.SpaceAttribute;
import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;

public interface CTText extends STString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttext7f5btype");
    
    SpaceAttribute.Space.Enum getSpace();
    
    SpaceAttribute.Space xgetSpace();
    
    boolean isSetSpace();
    
    void setSpace(final SpaceAttribute.Space.Enum p0);
    
    void xsetSpace(final SpaceAttribute.Space p0);
    
    void unsetSpace();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTText newInstance() {
            return (CTText)getTypeLoader().newInstance(CTText.type, null);
        }
        
        public static CTText newInstance(final XmlOptions options) {
            return (CTText)getTypeLoader().newInstance(CTText.type, options);
        }
        
        public static CTText parse(final String xmlAsString) throws XmlException {
            return (CTText)getTypeLoader().parse(xmlAsString, CTText.type, null);
        }
        
        public static CTText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTText)getTypeLoader().parse(xmlAsString, CTText.type, options);
        }
        
        public static CTText parse(final File file) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(file, CTText.type, null);
        }
        
        public static CTText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(file, CTText.type, options);
        }
        
        public static CTText parse(final URL u) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(u, CTText.type, null);
        }
        
        public static CTText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(u, CTText.type, options);
        }
        
        public static CTText parse(final InputStream is) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(is, CTText.type, null);
        }
        
        public static CTText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(is, CTText.type, options);
        }
        
        public static CTText parse(final Reader r) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(r, CTText.type, null);
        }
        
        public static CTText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTText)getTypeLoader().parse(r, CTText.type, options);
        }
        
        public static CTText parse(final XMLStreamReader sr) throws XmlException {
            return (CTText)getTypeLoader().parse(sr, CTText.type, null);
        }
        
        public static CTText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTText)getTypeLoader().parse(sr, CTText.type, options);
        }
        
        public static CTText parse(final Node node) throws XmlException {
            return (CTText)getTypeLoader().parse(node, CTText.type, null);
        }
        
        public static CTText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTText)getTypeLoader().parse(node, CTText.type, options);
        }
        
        private Factory() {
        }
    }
}
