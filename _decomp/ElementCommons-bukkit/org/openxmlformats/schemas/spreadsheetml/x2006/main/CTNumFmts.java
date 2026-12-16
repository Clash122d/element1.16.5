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
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumFmts extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumfmtsb58btype");
    
    List<CTNumFmt> getNumFmtList();
    
    CTNumFmt[] getNumFmtArray();
    
    CTNumFmt getNumFmtArray(final int p0);
    
    int sizeOfNumFmtArray();
    
    void setNumFmtArray(final CTNumFmt[] p0);
    
    void setNumFmtArray(final int p0, final CTNumFmt p1);
    
    CTNumFmt insertNewNumFmt(final int p0);
    
    CTNumFmt addNewNumFmt();
    
    void removeNumFmt(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumFmts newInstance() {
            return (CTNumFmts)getTypeLoader().newInstance(CTNumFmts.type, null);
        }
        
        public static CTNumFmts newInstance(final XmlOptions options) {
            return (CTNumFmts)getTypeLoader().newInstance(CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final String xmlAsString) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(xmlAsString, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(xmlAsString, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final File file) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(file, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(file, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final URL u) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(u, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(u, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final InputStream is) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(is, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(is, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final Reader r) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(r, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumFmts)getTypeLoader().parse(r, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(sr, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(sr, CTNumFmts.type, options);
        }
        
        public static CTNumFmts parse(final Node node) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(node, CTNumFmts.type, null);
        }
        
        public static CTNumFmts parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumFmts)getTypeLoader().parse(node, CTNumFmts.type, options);
        }
        
        private Factory() {
        }
    }
}
