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

public interface CTBackground extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbackground96batype");
    
    CTDrawing getDrawing();
    
    boolean isSetDrawing();
    
    void setDrawing(final CTDrawing p0);
    
    CTDrawing addNewDrawing();
    
    void unsetDrawing();
    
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
        
        public static CTBackground newInstance() {
            return (CTBackground)getTypeLoader().newInstance(CTBackground.type, null);
        }
        
        public static CTBackground newInstance(final XmlOptions options) {
            return (CTBackground)getTypeLoader().newInstance(CTBackground.type, options);
        }
        
        public static CTBackground parse(final String xmlAsString) throws XmlException {
            return (CTBackground)getTypeLoader().parse(xmlAsString, CTBackground.type, null);
        }
        
        public static CTBackground parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBackground)getTypeLoader().parse(xmlAsString, CTBackground.type, options);
        }
        
        public static CTBackground parse(final File file) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(file, CTBackground.type, null);
        }
        
        public static CTBackground parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(file, CTBackground.type, options);
        }
        
        public static CTBackground parse(final URL u) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(u, CTBackground.type, null);
        }
        
        public static CTBackground parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(u, CTBackground.type, options);
        }
        
        public static CTBackground parse(final InputStream is) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(is, CTBackground.type, null);
        }
        
        public static CTBackground parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(is, CTBackground.type, options);
        }
        
        public static CTBackground parse(final Reader r) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(r, CTBackground.type, null);
        }
        
        public static CTBackground parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBackground)getTypeLoader().parse(r, CTBackground.type, options);
        }
        
        public static CTBackground parse(final XMLStreamReader sr) throws XmlException {
            return (CTBackground)getTypeLoader().parse(sr, CTBackground.type, null);
        }
        
        public static CTBackground parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBackground)getTypeLoader().parse(sr, CTBackground.type, options);
        }
        
        public static CTBackground parse(final Node node) throws XmlException {
            return (CTBackground)getTypeLoader().parse(node, CTBackground.type, null);
        }
        
        public static CTBackground parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBackground)getTypeLoader().parse(node, CTBackground.type, options);
        }
        
        private Factory() {
        }
    }
}
