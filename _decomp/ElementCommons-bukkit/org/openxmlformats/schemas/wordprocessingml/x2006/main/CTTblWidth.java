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

public interface CTTblWidth extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblwidthec40type");
    
    Object getW();
    
    STMeasurementOrPercent xgetW();
    
    boolean isSetW();
    
    void setW(final Object p0);
    
    void xsetW(final STMeasurementOrPercent p0);
    
    void unsetW();
    
    STTblWidth.Enum getType();
    
    STTblWidth xgetType();
    
    boolean isSetType();
    
    void setType(final STTblWidth.Enum p0);
    
    void xsetType(final STTblWidth p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblWidth newInstance() {
            return (CTTblWidth)getTypeLoader().newInstance(CTTblWidth.type, null);
        }
        
        public static CTTblWidth newInstance(final XmlOptions options) {
            return (CTTblWidth)getTypeLoader().newInstance(CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final String xmlAsString) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(xmlAsString, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(xmlAsString, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final File file) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(file, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(file, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final URL u) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(u, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(u, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final InputStream is) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(is, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(is, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final Reader r) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(r, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblWidth)getTypeLoader().parse(r, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(sr, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(sr, CTTblWidth.type, options);
        }
        
        public static CTTblWidth parse(final Node node) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(node, CTTblWidth.type, null);
        }
        
        public static CTTblWidth parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblWidth)getTypeLoader().parse(node, CTTblWidth.type, options);
        }
        
        private Factory() {
        }
    }
}
