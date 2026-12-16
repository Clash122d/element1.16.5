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

public interface CTPPr extends CTPPrBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctppr01c0type");
    
    CTParaRPr getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTParaRPr p0);
    
    CTParaRPr addNewRPr();
    
    void unsetRPr();
    
    CTSectPr getSectPr();
    
    boolean isSetSectPr();
    
    void setSectPr(final CTSectPr p0);
    
    CTSectPr addNewSectPr();
    
    void unsetSectPr();
    
    CTPPrChange getPPrChange();
    
    boolean isSetPPrChange();
    
    void setPPrChange(final CTPPrChange p0);
    
    CTPPrChange addNewPPrChange();
    
    void unsetPPrChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPPr newInstance() {
            return (CTPPr)getTypeLoader().newInstance(CTPPr.type, null);
        }
        
        public static CTPPr newInstance(final XmlOptions options) {
            return (CTPPr)getTypeLoader().newInstance(CTPPr.type, options);
        }
        
        public static CTPPr parse(final String xmlAsString) throws XmlException {
            return (CTPPr)getTypeLoader().parse(xmlAsString, CTPPr.type, null);
        }
        
        public static CTPPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPPr)getTypeLoader().parse(xmlAsString, CTPPr.type, options);
        }
        
        public static CTPPr parse(final File file) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(file, CTPPr.type, null);
        }
        
        public static CTPPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(file, CTPPr.type, options);
        }
        
        public static CTPPr parse(final URL u) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(u, CTPPr.type, null);
        }
        
        public static CTPPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(u, CTPPr.type, options);
        }
        
        public static CTPPr parse(final InputStream is) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(is, CTPPr.type, null);
        }
        
        public static CTPPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(is, CTPPr.type, options);
        }
        
        public static CTPPr parse(final Reader r) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(r, CTPPr.type, null);
        }
        
        public static CTPPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPPr)getTypeLoader().parse(r, CTPPr.type, options);
        }
        
        public static CTPPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTPPr)getTypeLoader().parse(sr, CTPPr.type, null);
        }
        
        public static CTPPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPPr)getTypeLoader().parse(sr, CTPPr.type, options);
        }
        
        public static CTPPr parse(final Node node) throws XmlException {
            return (CTPPr)getTypeLoader().parse(node, CTPPr.type, null);
        }
        
        public static CTPPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPPr)getTypeLoader().parse(node, CTPPr.type, options);
        }
        
        private Factory() {
        }
    }
}
