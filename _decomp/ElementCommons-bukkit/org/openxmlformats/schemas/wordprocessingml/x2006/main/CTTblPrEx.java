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

public interface CTTblPrEx extends CTTblPrExBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblprex863ftype");
    
    CTTblPrExChange getTblPrExChange();
    
    boolean isSetTblPrExChange();
    
    void setTblPrExChange(final CTTblPrExChange p0);
    
    CTTblPrExChange addNewTblPrExChange();
    
    void unsetTblPrExChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblPrEx newInstance() {
            return (CTTblPrEx)getTypeLoader().newInstance(CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx newInstance(final XmlOptions options) {
            return (CTTblPrEx)getTypeLoader().newInstance(CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final String xmlAsString) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(xmlAsString, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(xmlAsString, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final File file) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(file, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(file, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final URL u) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(u, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(u, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final InputStream is) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(is, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(is, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final Reader r) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(r, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrEx)getTypeLoader().parse(r, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(sr, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(sr, CTTblPrEx.type, options);
        }
        
        public static CTTblPrEx parse(final Node node) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(node, CTTblPrEx.type, null);
        }
        
        public static CTTblPrEx parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblPrEx)getTypeLoader().parse(node, CTTblPrEx.type, options);
        }
        
        private Factory() {
        }
    }
}
