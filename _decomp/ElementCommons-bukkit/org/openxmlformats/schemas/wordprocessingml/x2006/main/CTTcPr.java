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

public interface CTTcPr extends CTTcPrInner
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttcpree37type");
    
    CTTcPrChange getTcPrChange();
    
    boolean isSetTcPrChange();
    
    void setTcPrChange(final CTTcPrChange p0);
    
    CTTcPrChange addNewTcPrChange();
    
    void unsetTcPrChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTcPr newInstance() {
            return (CTTcPr)getTypeLoader().newInstance(CTTcPr.type, null);
        }
        
        public static CTTcPr newInstance(final XmlOptions options) {
            return (CTTcPr)getTypeLoader().newInstance(CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final String xmlAsString) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(xmlAsString, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(xmlAsString, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final File file) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(file, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(file, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final URL u) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(u, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(u, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final InputStream is) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(is, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(is, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final Reader r) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(r, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPr)getTypeLoader().parse(r, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(sr, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(sr, CTTcPr.type, options);
        }
        
        public static CTTcPr parse(final Node node) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(node, CTTcPr.type, null);
        }
        
        public static CTTcPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTcPr)getTypeLoader().parse(node, CTTcPr.type, options);
        }
        
        private Factory() {
        }
    }
}
