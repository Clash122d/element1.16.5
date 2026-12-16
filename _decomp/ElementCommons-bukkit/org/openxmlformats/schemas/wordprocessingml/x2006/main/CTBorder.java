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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBorder extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbordercdfctype");
    
    STBorder.Enum getVal();
    
    STBorder xgetVal();
    
    void setVal(final STBorder.Enum p0);
    
    void xsetVal(final STBorder p0);
    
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
    
    BigInteger getSz();
    
    STEighthPointMeasure xgetSz();
    
    boolean isSetSz();
    
    void setSz(final BigInteger p0);
    
    void xsetSz(final STEighthPointMeasure p0);
    
    void unsetSz();
    
    BigInteger getSpace();
    
    STPointMeasure xgetSpace();
    
    boolean isSetSpace();
    
    void setSpace(final BigInteger p0);
    
    void xsetSpace(final STPointMeasure p0);
    
    void unsetSpace();
    
    Object getShadow();
    
    STOnOff xgetShadow();
    
    boolean isSetShadow();
    
    void setShadow(final Object p0);
    
    void xsetShadow(final STOnOff p0);
    
    void unsetShadow();
    
    Object getFrame();
    
    STOnOff xgetFrame();
    
    boolean isSetFrame();
    
    void setFrame(final Object p0);
    
    void xsetFrame(final STOnOff p0);
    
    void unsetFrame();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBorder newInstance() {
            return (CTBorder)getTypeLoader().newInstance(CTBorder.type, null);
        }
        
        public static CTBorder newInstance(final XmlOptions options) {
            return (CTBorder)getTypeLoader().newInstance(CTBorder.type, options);
        }
        
        public static CTBorder parse(final String xmlAsString) throws XmlException {
            return (CTBorder)getTypeLoader().parse(xmlAsString, CTBorder.type, null);
        }
        
        public static CTBorder parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(xmlAsString, CTBorder.type, options);
        }
        
        public static CTBorder parse(final File file) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(file, CTBorder.type, null);
        }
        
        public static CTBorder parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(file, CTBorder.type, options);
        }
        
        public static CTBorder parse(final URL u) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(u, CTBorder.type, null);
        }
        
        public static CTBorder parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(u, CTBorder.type, options);
        }
        
        public static CTBorder parse(final InputStream is) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(is, CTBorder.type, null);
        }
        
        public static CTBorder parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(is, CTBorder.type, options);
        }
        
        public static CTBorder parse(final Reader r) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(r, CTBorder.type, null);
        }
        
        public static CTBorder parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(r, CTBorder.type, options);
        }
        
        public static CTBorder parse(final XMLStreamReader sr) throws XmlException {
            return (CTBorder)getTypeLoader().parse(sr, CTBorder.type, null);
        }
        
        public static CTBorder parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(sr, CTBorder.type, options);
        }
        
        public static CTBorder parse(final Node node) throws XmlException {
            return (CTBorder)getTypeLoader().parse(node, CTBorder.type, null);
        }
        
        public static CTBorder parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(node, CTBorder.type, options);
        }
        
        private Factory() {
        }
    }
}
