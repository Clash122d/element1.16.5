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

public interface CTUnderline extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctunderline8406type");
    
    STUnderline.Enum getVal();
    
    STUnderline xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STUnderline.Enum p0);
    
    void xsetVal(final STUnderline p0);
    
    void unsetVal();
    
    Object getColor();
    
    STHexColor xgetColor();
    
    boolean isSetColor();
    
    void setColor(final Object p0);
    
    void xsetColor(final STHexColor p0);
    
    void unsetColor();
    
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
        
        public static CTUnderline newInstance() {
            return (CTUnderline)getTypeLoader().newInstance(CTUnderline.type, null);
        }
        
        public static CTUnderline newInstance(final XmlOptions options) {
            return (CTUnderline)getTypeLoader().newInstance(CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final String xmlAsString) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(xmlAsString, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(xmlAsString, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final File file) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(file, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(file, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final URL u) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(u, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(u, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final InputStream is) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(is, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(is, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final Reader r) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(r, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTUnderline)getTypeLoader().parse(r, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final XMLStreamReader sr) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(sr, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(sr, CTUnderline.type, options);
        }
        
        public static CTUnderline parse(final Node node) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(node, CTUnderline.type, null);
        }
        
        public static CTUnderline parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTUnderline)getTypeLoader().parse(node, CTUnderline.type, options);
        }
        
        private Factory() {
        }
    }
}
