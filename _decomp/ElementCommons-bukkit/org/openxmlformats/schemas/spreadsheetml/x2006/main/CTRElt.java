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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRElt extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrelt6464type");
    
    CTRPrElt getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTRPrElt p0);
    
    CTRPrElt addNewRPr();
    
    void unsetRPr();
    
    String getT();
    
    STXstring xgetT();
    
    void setT(final String p0);
    
    void xsetT(final STXstring p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRElt newInstance() {
            return (CTRElt)getTypeLoader().newInstance(CTRElt.type, null);
        }
        
        public static CTRElt newInstance(final XmlOptions options) {
            return (CTRElt)getTypeLoader().newInstance(CTRElt.type, options);
        }
        
        public static CTRElt parse(final String xmlAsString) throws XmlException {
            return (CTRElt)getTypeLoader().parse(xmlAsString, CTRElt.type, null);
        }
        
        public static CTRElt parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRElt)getTypeLoader().parse(xmlAsString, CTRElt.type, options);
        }
        
        public static CTRElt parse(final File file) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(file, CTRElt.type, null);
        }
        
        public static CTRElt parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(file, CTRElt.type, options);
        }
        
        public static CTRElt parse(final URL u) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(u, CTRElt.type, null);
        }
        
        public static CTRElt parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(u, CTRElt.type, options);
        }
        
        public static CTRElt parse(final InputStream is) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(is, CTRElt.type, null);
        }
        
        public static CTRElt parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(is, CTRElt.type, options);
        }
        
        public static CTRElt parse(final Reader r) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(r, CTRElt.type, null);
        }
        
        public static CTRElt parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRElt)getTypeLoader().parse(r, CTRElt.type, options);
        }
        
        public static CTRElt parse(final XMLStreamReader sr) throws XmlException {
            return (CTRElt)getTypeLoader().parse(sr, CTRElt.type, null);
        }
        
        public static CTRElt parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRElt)getTypeLoader().parse(sr, CTRElt.type, options);
        }
        
        public static CTRElt parse(final Node node) throws XmlException {
            return (CTRElt)getTypeLoader().parse(node, CTRElt.type, null);
        }
        
        public static CTRElt parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRElt)getTypeLoader().parse(node, CTRElt.type, options);
        }
        
        private Factory() {
        }
    }
}
