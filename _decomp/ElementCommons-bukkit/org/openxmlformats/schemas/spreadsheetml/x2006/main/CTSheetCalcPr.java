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

public interface CTSheetCalcPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetcalcprc6d5type");
    
    boolean getFullCalcOnLoad();
    
    XmlBoolean xgetFullCalcOnLoad();
    
    boolean isSetFullCalcOnLoad();
    
    void setFullCalcOnLoad(final boolean p0);
    
    void xsetFullCalcOnLoad(final XmlBoolean p0);
    
    void unsetFullCalcOnLoad();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetCalcPr newInstance() {
            return (CTSheetCalcPr)getTypeLoader().newInstance(CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr newInstance(final XmlOptions options) {
            return (CTSheetCalcPr)getTypeLoader().newInstance(CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final String xmlAsString) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(xmlAsString, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(xmlAsString, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final File file) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(file, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(file, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final URL u) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(u, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(u, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(is, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(is, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final Reader r) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(r, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetCalcPr)getTypeLoader().parse(r, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(sr, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(sr, CTSheetCalcPr.type, options);
        }
        
        public static CTSheetCalcPr parse(final Node node) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(node, CTSheetCalcPr.type, null);
        }
        
        public static CTSheetCalcPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetCalcPr)getTypeLoader().parse(node, CTSheetCalcPr.type, options);
        }
        
        private Factory() {
        }
    }
}
