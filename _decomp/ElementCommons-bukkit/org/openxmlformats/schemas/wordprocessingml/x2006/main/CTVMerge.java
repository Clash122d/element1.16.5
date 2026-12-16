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

public interface CTVMerge extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctvmergee086type");
    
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
        
        public static CTVMerge newInstance() {
            return (CTVMerge)getTypeLoader().newInstance(CTVMerge.type, null);
        }
        
        public static CTVMerge newInstance(final XmlOptions options) {
            return (CTVMerge)getTypeLoader().newInstance(CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final String xmlAsString) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(xmlAsString, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(xmlAsString, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final File file) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(file, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(file, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final URL u) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(u, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(u, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final InputStream is) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(is, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(is, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final Reader r) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(r, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVMerge)getTypeLoader().parse(r, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final XMLStreamReader sr) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(sr, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(sr, CTVMerge.type, options);
        }
        
        public static CTVMerge parse(final Node node) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(node, CTVMerge.type, null);
        }
        
        public static CTVMerge parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVMerge)getTypeLoader().parse(node, CTVMerge.type, options);
        }
        
        private Factory() {
        }
    }
}
