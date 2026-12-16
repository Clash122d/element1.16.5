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

public interface CTTrPr extends CTTrPrBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttrpr2848type");
    
    CTTrackChange getIns();
    
    boolean isSetIns();
    
    void setIns(final CTTrackChange p0);
    
    CTTrackChange addNewIns();
    
    void unsetIns();
    
    CTTrackChange getDel();
    
    boolean isSetDel();
    
    void setDel(final CTTrackChange p0);
    
    CTTrackChange addNewDel();
    
    void unsetDel();
    
    CTTrPrChange getTrPrChange();
    
    boolean isSetTrPrChange();
    
    void setTrPrChange(final CTTrPrChange p0);
    
    CTTrPrChange addNewTrPrChange();
    
    void unsetTrPrChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTrPr newInstance() {
            return (CTTrPr)getTypeLoader().newInstance(CTTrPr.type, null);
        }
        
        public static CTTrPr newInstance(final XmlOptions options) {
            return (CTTrPr)getTypeLoader().newInstance(CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final String xmlAsString) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(xmlAsString, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(xmlAsString, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final File file) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(file, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(file, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final URL u) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(u, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(u, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final InputStream is) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(is, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(is, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final Reader r) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(r, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTrPr)getTypeLoader().parse(r, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(sr, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(sr, CTTrPr.type, options);
        }
        
        public static CTTrPr parse(final Node node) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(node, CTTrPr.type, null);
        }
        
        public static CTTrPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTrPr)getTypeLoader().parse(node, CTTrPr.type, options);
        }
        
        private Factory() {
        }
    }
}
