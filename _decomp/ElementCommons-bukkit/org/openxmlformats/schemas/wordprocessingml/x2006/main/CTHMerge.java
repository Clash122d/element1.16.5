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

public interface CTHMerge extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthmerge1bf8type");
    
    STMerge.Enum getVal();
    
    STMerge xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STMerge.Enum p0);
    
    void xsetVal(final STMerge p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHMerge newInstance() {
            return (CTHMerge)getTypeLoader().newInstance(CTHMerge.type, null);
        }
        
        public static CTHMerge newInstance(final XmlOptions options) {
            return (CTHMerge)getTypeLoader().newInstance(CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final String xmlAsString) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(xmlAsString, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(xmlAsString, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final File file) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(file, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(file, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final URL u) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(u, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(u, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final InputStream is) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(is, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(is, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final Reader r) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(r, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHMerge)getTypeLoader().parse(r, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final XMLStreamReader sr) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(sr, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(sr, CTHMerge.type, options);
        }
        
        public static CTHMerge parse(final Node node) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(node, CTHMerge.type, null);
        }
        
        public static CTHMerge parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHMerge)getTypeLoader().parse(node, CTHMerge.type, options);
        }
        
        private Factory() {
        }
    }
}
