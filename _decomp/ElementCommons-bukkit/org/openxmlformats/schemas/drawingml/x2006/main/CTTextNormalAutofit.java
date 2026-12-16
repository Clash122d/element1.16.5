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

public interface CTTextNormalAutofit extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextnormalautofitbbdftype");
    
    Object getFontScale();
    
    STTextFontScalePercentOrPercentString xgetFontScale();
    
    boolean isSetFontScale();
    
    void setFontScale(final Object p0);
    
    void xsetFontScale(final STTextFontScalePercentOrPercentString p0);
    
    void unsetFontScale();
    
    Object getLnSpcReduction();
    
    STTextSpacingPercentOrPercentString xgetLnSpcReduction();
    
    boolean isSetLnSpcReduction();
    
    void setLnSpcReduction(final Object p0);
    
    void xsetLnSpcReduction(final STTextSpacingPercentOrPercentString p0);
    
    void unsetLnSpcReduction();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextNormalAutofit newInstance() {
            return (CTTextNormalAutofit)getTypeLoader().newInstance(CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit newInstance(final XmlOptions options) {
            return (CTTextNormalAutofit)getTypeLoader().newInstance(CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final String xmlAsString) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(xmlAsString, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(xmlAsString, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final File file) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(file, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(file, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final URL u) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(u, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(u, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final InputStream is) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(is, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(is, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final Reader r) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(r, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextNormalAutofit)getTypeLoader().parse(r, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(sr, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(sr, CTTextNormalAutofit.type, options);
        }
        
        public static CTTextNormalAutofit parse(final Node node) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(node, CTTextNormalAutofit.type, null);
        }
        
        public static CTTextNormalAutofit parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextNormalAutofit)getTypeLoader().parse(node, CTTextNormalAutofit.type, options);
        }
        
        private Factory() {
        }
    }
}
