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
import org.apache.xmlbeans.XmlObject;

public interface CTDocDefaults extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdocdefaults2ea8type");
    
    CTRPrDefault getRPrDefault();
    
    boolean isSetRPrDefault();
    
    void setRPrDefault(final CTRPrDefault p0);
    
    CTRPrDefault addNewRPrDefault();
    
    void unsetRPrDefault();
    
    CTPPrDefault getPPrDefault();
    
    boolean isSetPPrDefault();
    
    void setPPrDefault(final CTPPrDefault p0);
    
    CTPPrDefault addNewPPrDefault();
    
    void unsetPPrDefault();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDocDefaults newInstance() {
            return (CTDocDefaults)getTypeLoader().newInstance(CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults newInstance(final XmlOptions options) {
            return (CTDocDefaults)getTypeLoader().newInstance(CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final String xmlAsString) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(xmlAsString, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(xmlAsString, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final File file) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(file, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(file, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final URL u) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(u, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(u, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final InputStream is) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(is, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(is, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final Reader r) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(r, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDocDefaults)getTypeLoader().parse(r, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final XMLStreamReader sr) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(sr, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(sr, CTDocDefaults.type, options);
        }
        
        public static CTDocDefaults parse(final Node node) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(node, CTDocDefaults.type, null);
        }
        
        public static CTDocDefaults parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDocDefaults)getTypeLoader().parse(node, CTDocDefaults.type, options);
        }
        
        private Factory() {
        }
    }
}
