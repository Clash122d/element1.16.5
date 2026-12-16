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

public interface CTBorderPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctborderpre497type");
    
    CTColor getColor();
    
    boolean isSetColor();
    
    void setColor(final CTColor p0);
    
    CTColor addNewColor();
    
    void unsetColor();
    
    STBorderStyle.Enum getStyle();
    
    STBorderStyle xgetStyle();
    
    boolean isSetStyle();
    
    void setStyle(final STBorderStyle.Enum p0);
    
    void xsetStyle(final STBorderStyle p0);
    
    void unsetStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBorderPr newInstance() {
            return (CTBorderPr)getTypeLoader().newInstance(CTBorderPr.type, null);
        }
        
        public static CTBorderPr newInstance(final XmlOptions options) {
            return (CTBorderPr)getTypeLoader().newInstance(CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final String xmlAsString) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(xmlAsString, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(xmlAsString, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final File file) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(file, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(file, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final URL u) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(u, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(u, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final InputStream is) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(is, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(is, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final Reader r) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(r, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBorderPr)getTypeLoader().parse(r, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(sr, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(sr, CTBorderPr.type, options);
        }
        
        public static CTBorderPr parse(final Node node) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(node, CTBorderPr.type, null);
        }
        
        public static CTBorderPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBorderPr)getTypeLoader().parse(node, CTBorderPr.type, options);
        }
        
        private Factory() {
        }
    }
}
