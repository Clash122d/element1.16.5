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
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;

public interface CTBookmarkRange extends CTMarkupRange
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbookmarkranged88btype");
    
    BigInteger getColFirst();
    
    STDecimalNumber xgetColFirst();
    
    boolean isSetColFirst();
    
    void setColFirst(final BigInteger p0);
    
    void xsetColFirst(final STDecimalNumber p0);
    
    void unsetColFirst();
    
    BigInteger getColLast();
    
    STDecimalNumber xgetColLast();
    
    boolean isSetColLast();
    
    void setColLast(final BigInteger p0);
    
    void xsetColLast(final STDecimalNumber p0);
    
    void unsetColLast();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBookmarkRange newInstance() {
            return (CTBookmarkRange)getTypeLoader().newInstance(CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange newInstance(final XmlOptions options) {
            return (CTBookmarkRange)getTypeLoader().newInstance(CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final String xmlAsString) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(xmlAsString, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(xmlAsString, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final File file) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(file, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(file, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final URL u) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(u, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(u, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final InputStream is) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(is, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(is, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final Reader r) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(r, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBookmarkRange)getTypeLoader().parse(r, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final XMLStreamReader sr) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(sr, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(sr, CTBookmarkRange.type, options);
        }
        
        public static CTBookmarkRange parse(final Node node) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(node, CTBookmarkRange.type, null);
        }
        
        public static CTBookmarkRange parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBookmarkRange)getTypeLoader().parse(node, CTBookmarkRange.type, options);
        }
        
        private Factory() {
        }
    }
}
