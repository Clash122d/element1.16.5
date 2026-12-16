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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSym extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsym0dabtype");
    
    String getFont();
    
    STString xgetFont();
    
    boolean isSetFont();
    
    void setFont(final String p0);
    
    void xsetFont(final STString p0);
    
    void unsetFont();
    
    byte[] getChar();
    
    STShortHexNumber xgetChar();
    
    boolean isSetChar();
    
    void setChar(final byte[] p0);
    
    void xsetChar(final STShortHexNumber p0);
    
    void unsetChar();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSym newInstance() {
            return (CTSym)getTypeLoader().newInstance(CTSym.type, null);
        }
        
        public static CTSym newInstance(final XmlOptions options) {
            return (CTSym)getTypeLoader().newInstance(CTSym.type, options);
        }
        
        public static CTSym parse(final String xmlAsString) throws XmlException {
            return (CTSym)getTypeLoader().parse(xmlAsString, CTSym.type, null);
        }
        
        public static CTSym parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSym)getTypeLoader().parse(xmlAsString, CTSym.type, options);
        }
        
        public static CTSym parse(final File file) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(file, CTSym.type, null);
        }
        
        public static CTSym parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(file, CTSym.type, options);
        }
        
        public static CTSym parse(final URL u) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(u, CTSym.type, null);
        }
        
        public static CTSym parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(u, CTSym.type, options);
        }
        
        public static CTSym parse(final InputStream is) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(is, CTSym.type, null);
        }
        
        public static CTSym parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(is, CTSym.type, options);
        }
        
        public static CTSym parse(final Reader r) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(r, CTSym.type, null);
        }
        
        public static CTSym parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSym)getTypeLoader().parse(r, CTSym.type, options);
        }
        
        public static CTSym parse(final XMLStreamReader sr) throws XmlException {
            return (CTSym)getTypeLoader().parse(sr, CTSym.type, null);
        }
        
        public static CTSym parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSym)getTypeLoader().parse(sr, CTSym.type, options);
        }
        
        public static CTSym parse(final Node node) throws XmlException {
            return (CTSym)getTypeLoader().parse(node, CTSym.type, null);
        }
        
        public static CTSym parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSym)getTypeLoader().parse(node, CTSym.type, options);
        }
        
        private Factory() {
        }
    }
}
