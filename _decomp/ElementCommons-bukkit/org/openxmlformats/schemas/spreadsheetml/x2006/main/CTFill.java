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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFill extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfill550ctype");
    
    CTPatternFill getPatternFill();
    
    boolean isSetPatternFill();
    
    void setPatternFill(final CTPatternFill p0);
    
    CTPatternFill addNewPatternFill();
    
    void unsetPatternFill();
    
    CTGradientFill getGradientFill();
    
    boolean isSetGradientFill();
    
    void setGradientFill(final CTGradientFill p0);
    
    CTGradientFill addNewGradientFill();
    
    void unsetGradientFill();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFill newInstance() {
            return (CTFill)getTypeLoader().newInstance(CTFill.type, null);
        }
        
        public static CTFill newInstance(final XmlOptions options) {
            return (CTFill)getTypeLoader().newInstance(CTFill.type, options);
        }
        
        public static CTFill parse(final String xmlAsString) throws XmlException {
            return (CTFill)getTypeLoader().parse(xmlAsString, CTFill.type, null);
        }
        
        public static CTFill parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(xmlAsString, CTFill.type, options);
        }
        
        public static CTFill parse(final File file) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(file, CTFill.type, null);
        }
        
        public static CTFill parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(file, CTFill.type, options);
        }
        
        public static CTFill parse(final URL u) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(u, CTFill.type, null);
        }
        
        public static CTFill parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(u, CTFill.type, options);
        }
        
        public static CTFill parse(final InputStream is) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(is, CTFill.type, null);
        }
        
        public static CTFill parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(is, CTFill.type, options);
        }
        
        public static CTFill parse(final Reader r) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(r, CTFill.type, null);
        }
        
        public static CTFill parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFill)getTypeLoader().parse(r, CTFill.type, options);
        }
        
        public static CTFill parse(final XMLStreamReader sr) throws XmlException {
            return (CTFill)getTypeLoader().parse(sr, CTFill.type, null);
        }
        
        public static CTFill parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(sr, CTFill.type, options);
        }
        
        public static CTFill parse(final Node node) throws XmlException {
            return (CTFill)getTypeLoader().parse(node, CTFill.type, null);
        }
        
        public static CTFill parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFill)getTypeLoader().parse(node, CTFill.type, options);
        }
        
        private Factory() {
        }
    }
}
