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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTColor extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolord2c2type");
    
    boolean getAuto();
    
    XmlBoolean xgetAuto();
    
    boolean isSetAuto();
    
    void setAuto(final boolean p0);
    
    void xsetAuto(final XmlBoolean p0);
    
    void unsetAuto();
    
    long getIndexed();
    
    XmlUnsignedInt xgetIndexed();
    
    boolean isSetIndexed();
    
    void setIndexed(final long p0);
    
    void xsetIndexed(final XmlUnsignedInt p0);
    
    void unsetIndexed();
    
    byte[] getRgb();
    
    STUnsignedIntHex xgetRgb();
    
    boolean isSetRgb();
    
    void setRgb(final byte[] p0);
    
    void xsetRgb(final STUnsignedIntHex p0);
    
    void unsetRgb();
    
    long getTheme();
    
    XmlUnsignedInt xgetTheme();
    
    boolean isSetTheme();
    
    void setTheme(final long p0);
    
    void xsetTheme(final XmlUnsignedInt p0);
    
    void unsetTheme();
    
    double getTint();
    
    XmlDouble xgetTint();
    
    boolean isSetTint();
    
    void setTint(final double p0);
    
    void xsetTint(final XmlDouble p0);
    
    void unsetTint();
    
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
