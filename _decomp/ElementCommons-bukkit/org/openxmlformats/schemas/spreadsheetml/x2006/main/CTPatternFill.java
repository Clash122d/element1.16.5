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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPatternFill extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpatternfill7452type");
    
    CTColor getFgColor();
    
    boolean isSetFgColor();
    
    void setFgColor(final CTColor p0);
    
    CTColor addNewFgColor();
    
    void unsetFgColor();
    
    CTColor getBgColor();
    
    boolean isSetBgColor();
    
    void setBgColor(final CTColor p0);
    
    CTColor addNewBgColor();
    
    void unsetBgColor();
    
    STPatternType.Enum getPatternType();
    
    STPatternType xgetPatternType();
    
    boolean isSetPatternType();
    
    void setPatternType(final STPatternType.Enum p0);
    
    void xsetPatternType(final STPatternType p0);
    
    void unsetPatternType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPatternFill newInstance() {
            return (CTPatternFill)getTypeLoader().newInstance(CTPatternFill.type, null);
        }
        
        public static CTPatternFill newInstance(final XmlOptions options) {
            return (CTPatternFill)getTypeLoader().newInstance(CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final String xmlAsString) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(xmlAsString, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(xmlAsString, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final File file) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(file, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(file, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final URL u) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(u, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(u, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final InputStream is) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(is, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(is, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final Reader r) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(r, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPatternFill)getTypeLoader().parse(r, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final XMLStreamReader sr) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(sr, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(sr, CTPatternFill.type, options);
        }
        
        public static CTPatternFill parse(final Node node) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(node, CTPatternFill.type, null);
        }
        
        public static CTPatternFill parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPatternFill)getTypeLoader().parse(node, CTPatternFill.type, options);
        }
        
        private Factory() {
        }
    }
}
