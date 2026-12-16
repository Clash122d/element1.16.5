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

public interface CTPresetLineDashProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpresetlinedashproperties4553type");
    
    STPresetLineDashVal.Enum getVal();
    
    STPresetLineDashVal xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STPresetLineDashVal.Enum p0);
    
    void xsetVal(final STPresetLineDashVal p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPresetLineDashProperties newInstance() {
            return (CTPresetLineDashProperties)getTypeLoader().newInstance(CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties newInstance(final XmlOptions options) {
            return (CTPresetLineDashProperties)getTypeLoader().newInstance(CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final String xmlAsString) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(xmlAsString, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(xmlAsString, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final File file) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(file, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(file, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final URL u) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(u, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(u, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(is, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(is, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final Reader r) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(r, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(r, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(sr, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(sr, CTPresetLineDashProperties.type, options);
        }
        
        public static CTPresetLineDashProperties parse(final Node node) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(node, CTPresetLineDashProperties.type, null);
        }
        
        public static CTPresetLineDashProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPresetLineDashProperties)getTypeLoader().parse(node, CTPresetLineDashProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
