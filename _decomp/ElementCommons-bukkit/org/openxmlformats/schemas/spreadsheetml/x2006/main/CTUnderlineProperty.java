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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTUnderlineProperty extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctunderlineproperty8e20type");
    
    STUnderlineValues.Enum getVal();
    
    STUnderlineValues xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STUnderlineValues.Enum p0);
    
    void xsetVal(final STUnderlineValues p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTUnderlineProperty newInstance() {
            return (CTUnderlineProperty)getTypeLoader().newInstance(CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty newInstance(final XmlOptions options) {
            return (CTUnderlineProperty)getTypeLoader().newInstance(CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final String xmlAsString) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(xmlAsString, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(xmlAsString, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final File file) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(file, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(file, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final URL u) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(u, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(u, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final InputStream is) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(is, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(is, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final Reader r) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(r, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderlineProperty)getTypeLoader().parse(r, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final XMLStreamReader sr) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(sr, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(sr, CTUnderlineProperty.type, options);
        }
        
        public static CTUnderlineProperty parse(final Node node) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(node, CTUnderlineProperty.type, null);
        }
        
        public static CTUnderlineProperty parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTUnderlineProperty)getTypeLoader().parse(node, CTUnderlineProperty.type, options);
        }
        
        private Factory() {
        }
    }
}
