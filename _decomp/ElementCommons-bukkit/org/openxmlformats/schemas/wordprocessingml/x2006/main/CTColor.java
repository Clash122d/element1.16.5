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

public interface CTColor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolor6d4ftype");
    
    Object getVal();
    
    STHexColor xgetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STHexColor p0);
    
    STThemeColor.Enum getThemeColor();
    
    STThemeColor xgetThemeColor();
    
    boolean isSetThemeColor();
    
    void setThemeColor(final STThemeColor.Enum p0);
    
    void xsetThemeColor(final STThemeColor p0);
    
    void unsetThemeColor();
    
    byte[] getThemeTint();
    
    STUcharHexNumber xgetThemeTint();
    
    boolean isSetThemeTint();
    
    void setThemeTint(final byte[] p0);
    
    void xsetThemeTint(final STUcharHexNumber p0);
    
    void unsetThemeTint();
    
    byte[] getThemeShade();
    
    STUcharHexNumber xgetThemeShade();
    
    boolean isSetThemeShade();
    
    void setThemeShade(final byte[] p0);
    
    void xsetThemeShade(final STUcharHexNumber p0);
    
    void unsetThemeShade();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColor newInstance() {
            return (CTColor)getTypeLoader().newInstance(CTColor.type, null);
        }
        
        public static CTColor newInstance(final XmlOptions options) {
            return (CTColor)getTypeLoader().newInstance(CTColor.type, options);
        }
        
        public static CTColor parse(final String xmlAsString) throws XmlException {
            return (CTColor)getTypeLoader().parse(xmlAsString, CTColor.type, null);
        }
        
        public static CTColor parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(xmlAsString, CTColor.type, options);
        }
        
        public static CTColor parse(final File file) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(file, CTColor.type, null);
        }
        
        public static CTColor parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(file, CTColor.type, options);
        }
        
        public static CTColor parse(final URL u) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(u, CTColor.type, null);
        }
        
        public static CTColor parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(u, CTColor.type, options);
        }
        
        public static CTColor parse(final InputStream is) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(is, CTColor.type, null);
        }
        
        public static CTColor parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(is, CTColor.type, options);
        }
        
        public static CTColor parse(final Reader r) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(r, CTColor.type, null);
        }
        
        public static CTColor parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColor)getTypeLoader().parse(r, CTColor.type, options);
        }
        
        public static CTColor parse(final XMLStreamReader sr) throws XmlException {
            return (CTColor)getTypeLoader().parse(sr, CTColor.type, null);
        }
        
        public static CTColor parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(sr, CTColor.type, options);
        }
        
        public static CTColor parse(final Node node) throws XmlException {
            return (CTColor)getTypeLoader().parse(node, CTColor.type, null);
        }
        
        public static CTColor parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColor)getTypeLoader().parse(node, CTColor.type, options);
        }
        
        private Factory() {
        }
    }
}
