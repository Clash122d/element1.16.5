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

public interface CTPatternFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpatternfillproperties3637type");
    
    CTColor getFgClr();
    
    boolean isSetFgClr();
    
    void setFgClr(final CTColor p0);
    
    CTColor addNewFgClr();
    
    void unsetFgClr();
    
    CTColor getBgClr();
    
    boolean isSetBgClr();
    
    void setBgClr(final CTColor p0);
    
    CTColor addNewBgClr();
    
    void unsetBgClr();
    
    STPresetPatternVal.Enum getPrst();
    
    STPresetPatternVal xgetPrst();
    
    boolean isSetPrst();
    
    void setPrst(final STPresetPatternVal.Enum p0);
    
    void xsetPrst(final STPresetPatternVal p0);
    
    void unsetPrst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPatternFillProperties newInstance() {
            return (CTPatternFillProperties)getTypeLoader().newInstance(CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties newInstance(final XmlOptions options) {
            return (CTPatternFillProperties)getTypeLoader().newInstance(CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(xmlAsString, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(xmlAsString, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final File file) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(file, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(file, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(u, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(u, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(is, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(is, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(r, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFillProperties)getTypeLoader().parse(r, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(sr, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(sr, CTPatternFillProperties.type, options);
        }
        
        public static CTPatternFillProperties parse(final Node node) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(node, CTPatternFillProperties.type, null);
        }
        
        public static CTPatternFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPatternFillProperties)getTypeLoader().parse(node, CTPatternFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
