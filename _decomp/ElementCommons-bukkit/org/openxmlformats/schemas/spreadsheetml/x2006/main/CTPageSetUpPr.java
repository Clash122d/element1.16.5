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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPageSetUpPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagesetuppr24cftype");
    
    boolean getAutoPageBreaks();
    
    XmlBoolean xgetAutoPageBreaks();
    
    boolean isSetAutoPageBreaks();
    
    void setAutoPageBreaks(final boolean p0);
    
    void xsetAutoPageBreaks(final XmlBoolean p0);
    
    void unsetAutoPageBreaks();
    
    boolean getFitToPage();
    
    XmlBoolean xgetFitToPage();
    
    boolean isSetFitToPage();
    
    void setFitToPage(final boolean p0);
    
    void xsetFitToPage(final XmlBoolean p0);
    
    void unsetFitToPage();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPageSetUpPr newInstance() {
            return (CTPageSetUpPr)getTypeLoader().newInstance(CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr newInstance(final XmlOptions options) {
            return (CTPageSetUpPr)getTypeLoader().newInstance(CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final String xmlAsString) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(xmlAsString, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(xmlAsString, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final File file) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(file, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(file, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final URL u) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(u, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(u, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final InputStream is) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(is, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(is, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final Reader r) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(r, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetUpPr)getTypeLoader().parse(r, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(sr, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(sr, CTPageSetUpPr.type, options);
        }
        
        public static CTPageSetUpPr parse(final Node node) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(node, CTPageSetUpPr.type, null);
        }
        
        public static CTPageSetUpPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageSetUpPr)getTypeLoader().parse(node, CTPageSetUpPr.type, options);
        }
        
        private Factory() {
        }
    }
}
