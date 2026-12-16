// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTPrintSettings extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctprintsettings61b6type");
    
    CTHeaderFooter getHeaderFooter();
    
    boolean isSetHeaderFooter();
    
    void setHeaderFooter(final CTHeaderFooter p0);
    
    CTHeaderFooter addNewHeaderFooter();
    
    void unsetHeaderFooter();
    
    CTPageMargins getPageMargins();
    
    boolean isSetPageMargins();
    
    void setPageMargins(final CTPageMargins p0);
    
    CTPageMargins addNewPageMargins();
    
    void unsetPageMargins();
    
    CTPageSetup getPageSetup();
    
    boolean isSetPageSetup();
    
    void setPageSetup(final CTPageSetup p0);
    
    CTPageSetup addNewPageSetup();
    
    void unsetPageSetup();
    
    CTRelId getLegacyDrawingHF();
    
    boolean isSetLegacyDrawingHF();
    
    void setLegacyDrawingHF(final CTRelId p0);
    
    CTRelId addNewLegacyDrawingHF();
    
    void unsetLegacyDrawingHF();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPrintSettings newInstance() {
            return (CTPrintSettings)getTypeLoader().newInstance(CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings newInstance(final XmlOptions options) {
            return (CTPrintSettings)getTypeLoader().newInstance(CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final String xmlAsString) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(xmlAsString, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(xmlAsString, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final File file) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(file, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(file, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final URL u) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(u, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(u, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final InputStream is) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(is, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(is, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final Reader r) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(r, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintSettings)getTypeLoader().parse(r, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final XMLStreamReader sr) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(sr, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(sr, CTPrintSettings.type, options);
        }
        
        public static CTPrintSettings parse(final Node node) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(node, CTPrintSettings.type, null);
        }
        
        public static CTPrintSettings parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPrintSettings)getTypeLoader().parse(node, CTPrintSettings.type, options);
        }
        
        private Factory() {
        }
    }
}
