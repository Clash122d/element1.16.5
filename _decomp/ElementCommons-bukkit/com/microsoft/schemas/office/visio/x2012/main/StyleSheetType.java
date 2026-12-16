// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;

public interface StyleSheetType extends SheetType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stylesheettypeebcbtype");
    
    long getID();
    
    XmlUnsignedInt xgetID();
    
    void setID(final long p0);
    
    void xsetID(final XmlUnsignedInt p0);
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    String getNameU();
    
    XmlString xgetNameU();
    
    boolean isSetNameU();
    
    void setNameU(final String p0);
    
    void xsetNameU(final XmlString p0);
    
    void unsetNameU();
    
    boolean getIsCustomName();
    
    XmlBoolean xgetIsCustomName();
    
    boolean isSetIsCustomName();
    
    void setIsCustomName(final boolean p0);
    
    void xsetIsCustomName(final XmlBoolean p0);
    
    void unsetIsCustomName();
    
    boolean getIsCustomNameU();
    
    XmlBoolean xgetIsCustomNameU();
    
    boolean isSetIsCustomNameU();
    
    void setIsCustomNameU(final boolean p0);
    
    void xsetIsCustomNameU(final XmlBoolean p0);
    
    void unsetIsCustomNameU();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static StyleSheetType newInstance() {
            return (StyleSheetType)getTypeLoader().newInstance(StyleSheetType.type, null);
        }
        
        public static StyleSheetType newInstance(final XmlOptions options) {
            return (StyleSheetType)getTypeLoader().newInstance(StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final String xmlAsString) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(xmlAsString, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(xmlAsString, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final File file) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(file, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(file, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final URL u) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(u, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(u, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final InputStream is) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(is, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(is, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final Reader r) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(r, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (StyleSheetType)getTypeLoader().parse(r, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final XMLStreamReader sr) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(sr, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(sr, StyleSheetType.type, options);
        }
        
        public static StyleSheetType parse(final Node node) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(node, StyleSheetType.type, null);
        }
        
        public static StyleSheetType parse(final Node node, final XmlOptions options) throws XmlException {
            return (StyleSheetType)getTypeLoader().parse(node, StyleSheetType.type, options);
        }
        
        private Factory() {
        }
    }
}
