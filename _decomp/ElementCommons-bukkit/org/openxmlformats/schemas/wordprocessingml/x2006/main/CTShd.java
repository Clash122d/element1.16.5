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

public interface CTShd extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshd58c3type");
    
    STShd.Enum getVal();
    
    STShd xgetVal();
    
    void setVal(final STShd.Enum p0);
    
    void xsetVal(final STShd p0);
    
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
    
    Object getFill();
    
    STHexColor xgetFill();
    
    boolean isSetFill();
    
    void setFill(final Object p0);
    
    void xsetFill(final STHexColor p0);
    
    void unsetFill();
    
    STThemeColor.Enum getThemeFill();
    
    STThemeColor xgetThemeFill();
    
    boolean isSetThemeFill();
    
    void setThemeFill(final STThemeColor.Enum p0);
    
    void xsetThemeFill(final STThemeColor p0);
    
    void unsetThemeFill();
    
    byte[] getThemeFillTint();
    
    STUcharHexNumber xgetThemeFillTint();
    
    boolean isSetThemeFillTint();
    
    void setThemeFillTint(final byte[] p0);
    
    void xsetThemeFillTint(final STUcharHexNumber p0);
    
    void unsetThemeFillTint();
    
    byte[] getThemeFillShade();
    
    STUcharHexNumber xgetThemeFillShade();
    
    boolean isSetThemeFillShade();
    
    void setThemeFillShade(final byte[] p0);
    
    void xsetThemeFillShade(final STUcharHexNumber p0);
    
    void unsetThemeFillShade();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShd newInstance() {
            return (CTShd)getTypeLoader().newInstance(CTShd.type, null);
        }
        
        public static CTShd newInstance(final XmlOptions options) {
            return (CTShd)getTypeLoader().newInstance(CTShd.type, options);
        }
        
        public static CTShd parse(final String xmlAsString) throws XmlException {
            return (CTShd)getTypeLoader().parse(xmlAsString, CTShd.type, null);
        }
        
        public static CTShd parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShd)getTypeLoader().parse(xmlAsString, CTShd.type, options);
        }
        
        public static CTShd parse(final File file) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(file, CTShd.type, null);
        }
        
        public static CTShd parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(file, CTShd.type, options);
        }
        
        public static CTShd parse(final URL u) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(u, CTShd.type, null);
        }
        
        public static CTShd parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(u, CTShd.type, options);
        }
        
        public static CTShd parse(final InputStream is) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(is, CTShd.type, null);
        }
        
        public static CTShd parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(is, CTShd.type, options);
        }
        
        public static CTShd parse(final Reader r) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(r, CTShd.type, null);
        }
        
        public static CTShd parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShd)getTypeLoader().parse(r, CTShd.type, options);
        }
        
        public static CTShd parse(final XMLStreamReader sr) throws XmlException {
            return (CTShd)getTypeLoader().parse(sr, CTShd.type, null);
        }
        
        public static CTShd parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShd)getTypeLoader().parse(sr, CTShd.type, options);
        }
        
        public static CTShd parse(final Node node) throws XmlException {
            return (CTShd)getTypeLoader().parse(node, CTShd.type, null);
        }
        
        public static CTShd parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShd)getTypeLoader().parse(node, CTShd.type, options);
        }
        
        private Factory() {
        }
    }
}
