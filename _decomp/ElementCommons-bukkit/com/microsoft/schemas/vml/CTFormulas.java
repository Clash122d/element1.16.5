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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFormulas extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctformulas808btype");
    
    List<CTF> getFList();
    
    CTF[] getFArray();
    
    CTF getFArray(final int p0);
    
    int sizeOfFArray();
    
    void setFArray(final CTF[] p0);
    
    void setFArray(final int p0, final CTF p1);
    
    CTF insertNewF(final int p0);
    
    CTF addNewF();
    
    void removeF(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFormulas newInstance() {
            return (CTFormulas)getTypeLoader().newInstance(CTFormulas.type, null);
        }
        
        public static CTFormulas newInstance(final XmlOptions options) {
            return (CTFormulas)getTypeLoader().newInstance(CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final String xmlAsString) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(xmlAsString, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(xmlAsString, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final File file) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(file, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(file, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final URL u) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(u, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(u, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final InputStream is) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(is, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(is, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final Reader r) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(r, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFormulas)getTypeLoader().parse(r, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final XMLStreamReader sr) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(sr, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(sr, CTFormulas.type, options);
        }
        
        public static CTFormulas parse(final Node node) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(node, CTFormulas.type, null);
        }
        
        public static CTFormulas parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFormulas)getTypeLoader().parse(node, CTFormulas.type, options);
        }
        
        private Factory() {
        }
    }
}
