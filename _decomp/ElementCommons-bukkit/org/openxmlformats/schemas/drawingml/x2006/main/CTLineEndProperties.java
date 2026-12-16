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

public interface CTLineEndProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlineendproperties8acbtype");
    
    STLineEndType.Enum getType();
    
    STLineEndType xgetType();
    
    boolean isSetType();
    
    void setType(final STLineEndType.Enum p0);
    
    void xsetType(final STLineEndType p0);
    
    void unsetType();
    
    STLineEndWidth.Enum getW();
    
    STLineEndWidth xgetW();
    
    boolean isSetW();
    
    void setW(final STLineEndWidth.Enum p0);
    
    void xsetW(final STLineEndWidth p0);
    
    void unsetW();
    
    STLineEndLength.Enum getLen();
    
    STLineEndLength xgetLen();
    
    boolean isSetLen();
    
    void setLen(final STLineEndLength.Enum p0);
    
    void xsetLen(final STLineEndLength p0);
    
    void unsetLen();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineEndProperties newInstance() {
            return (CTLineEndProperties)getTypeLoader().newInstance(CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties newInstance(final XmlOptions options) {
            return (CTLineEndProperties)getTypeLoader().newInstance(CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final String xmlAsString) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(xmlAsString, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(xmlAsString, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final File file) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(file, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(file, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final URL u) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(u, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(u, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(is, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(is, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final Reader r) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(r, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineEndProperties)getTypeLoader().parse(r, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(sr, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(sr, CTLineEndProperties.type, options);
        }
        
        public static CTLineEndProperties parse(final Node node) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(node, CTLineEndProperties.type, null);
        }
        
        public static CTLineEndProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineEndProperties)getTypeLoader().parse(node, CTLineEndProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
