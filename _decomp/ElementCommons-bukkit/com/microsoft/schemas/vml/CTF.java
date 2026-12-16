// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTF extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfbc3atype");
    
    String getEqn();
    
    XmlString xgetEqn();
    
    boolean isSetEqn();
    
    void setEqn(final String p0);
    
    void xsetEqn(final XmlString p0);
    
    void unsetEqn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTF newInstance() {
            return (CTF)getTypeLoader().newInstance(CTF.type, null);
        }
        
        public static CTF newInstance(final XmlOptions options) {
            return (CTF)getTypeLoader().newInstance(CTF.type, options);
        }
        
        public static CTF parse(final String xmlAsString) throws XmlException {
            return (CTF)getTypeLoader().parse(xmlAsString, CTF.type, null);
        }
        
        public static CTF parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTF)getTypeLoader().parse(xmlAsString, CTF.type, options);
        }
        
        public static CTF parse(final File file) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(file, CTF.type, null);
        }
        
        public static CTF parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(file, CTF.type, options);
        }
        
        public static CTF parse(final URL u) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(u, CTF.type, null);
        }
        
        public static CTF parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(u, CTF.type, options);
        }
        
        public static CTF parse(final InputStream is) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(is, CTF.type, null);
        }
        
        public static CTF parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(is, CTF.type, options);
        }
        
        public static CTF parse(final Reader r) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(r, CTF.type, null);
        }
        
        public static CTF parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTF)getTypeLoader().parse(r, CTF.type, options);
        }
        
        public static CTF parse(final XMLStreamReader sr) throws XmlException {
            return (CTF)getTypeLoader().parse(sr, CTF.type, null);
        }
        
        public static CTF parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTF)getTypeLoader().parse(sr, CTF.type, options);
        }
        
        public static CTF parse(final Node node) throws XmlException {
            return (CTF)getTypeLoader().parse(node, CTF.type, null);
        }
        
        public static CTF parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTF)getTypeLoader().parse(node, CTF.type, options);
        }
        
        private Factory() {
        }
    }
}
