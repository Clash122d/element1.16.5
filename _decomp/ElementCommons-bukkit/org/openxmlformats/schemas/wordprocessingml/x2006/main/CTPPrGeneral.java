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

public interface CTPPrGeneral extends CTPPrBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpprgenerald6f2type");
    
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
        
        public static CTPPrGeneral newInstance() {
            return (CTPPrGeneral)getTypeLoader().newInstance(CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral newInstance(final XmlOptions options) {
            return (CTPPrGeneral)getTypeLoader().newInstance(CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final String xmlAsString) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(xmlAsString, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(xmlAsString, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final File file) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(file, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(file, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final URL u) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(u, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(u, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final InputStream is) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(is, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(is, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final Reader r) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(r, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrGeneral)getTypeLoader().parse(r, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final XMLStreamReader sr) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(sr, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(sr, CTPPrGeneral.type, options);
        }
        
        public static CTPPrGeneral parse(final Node node) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(node, CTPPrGeneral.type, null);
        }
        
        public static CTPPrGeneral parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPPrGeneral)getTypeLoader().parse(node, CTPPrGeneral.type, options);
        }
        
        private Factory() {
        }
    }
}
