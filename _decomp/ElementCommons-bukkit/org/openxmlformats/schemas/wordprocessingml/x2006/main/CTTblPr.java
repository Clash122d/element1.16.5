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

public interface CTTblPr extends CTTblPrBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblpr5b72type");
    
    CTTblPrChange getTblPrChange();
    
    boolean isSetTblPrChange();
    
    void setTblPrChange(final CTTblPrChange p0);
    
    CTTblPrChange addNewTblPrChange();
    
    void unsetTblPrChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblPr newInstance() {
            return (CTTblPr)getTypeLoader().newInstance(CTTblPr.type, null);
        }
        
        public static CTTblPr newInstance(final XmlOptions options) {
            return (CTTblPr)getTypeLoader().newInstance(CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final String xmlAsString) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(xmlAsString, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(xmlAsString, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final File file) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(file, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(file, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final URL u) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(u, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(u, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final InputStream is) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(is, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(is, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final Reader r) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(r, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPr)getTypeLoader().parse(r, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(sr, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(sr, CTTblPr.type, options);
        }
        
        public static CTTblPr parse(final Node node) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(node, CTTblPr.type, null);
        }
        
        public static CTTblPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblPr)getTypeLoader().parse(node, CTTblPr.type, options);
        }
        
        private Factory() {
        }
    }
}
