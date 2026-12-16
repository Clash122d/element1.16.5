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

public interface CTTblLayoutType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttbllayouttype6830type");
    
    STTblLayoutType.Enum getType();
    
    STTblLayoutType xgetType();
    
    boolean isSetType();
    
    void setType(final STTblLayoutType.Enum p0);
    
    void xsetType(final STTblLayoutType p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblLayoutType newInstance() {
            return (CTTblLayoutType)getTypeLoader().newInstance(CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType newInstance(final XmlOptions options) {
            return (CTTblLayoutType)getTypeLoader().newInstance(CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final String xmlAsString) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(xmlAsString, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(xmlAsString, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final File file) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(file, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(file, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final URL u) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(u, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(u, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final InputStream is) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(is, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(is, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final Reader r) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(r, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblLayoutType)getTypeLoader().parse(r, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(sr, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(sr, CTTblLayoutType.type, options);
        }
        
        public static CTTblLayoutType parse(final Node node) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(node, CTTblLayoutType.type, null);
        }
        
        public static CTTblLayoutType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblLayoutType)getTypeLoader().parse(node, CTTblLayoutType.type, options);
        }
        
        private Factory() {
        }
    }
}
