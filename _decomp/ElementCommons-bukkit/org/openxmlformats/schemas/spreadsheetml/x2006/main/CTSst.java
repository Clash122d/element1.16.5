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

public interface CTSst extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsst44f3type");
    
    List<CTRst> getSiList();
    
    CTRst[] getSiArray();
    
    CTRst getSiArray(final int p0);
    
    int sizeOfSiArray();
    
    void setSiArray(final CTRst[] p0);
    
    void setSiArray(final int p0, final CTRst p1);
    
    CTRst insertNewSi(final int p0);
    
    CTRst addNewSi();
    
    void removeSi(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    long getUniqueCount();
    
    XmlUnsignedInt xgetUniqueCount();
    
    boolean isSetUniqueCount();
    
    void setUniqueCount(final long p0);
    
    void xsetUniqueCount(final XmlUnsignedInt p0);
    
    void unsetUniqueCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSst newInstance() {
            return (CTSst)getTypeLoader().newInstance(CTSst.type, null);
        }
        
        public static CTSst newInstance(final XmlOptions options) {
            return (CTSst)getTypeLoader().newInstance(CTSst.type, options);
        }
        
        public static CTSst parse(final String xmlAsString) throws XmlException {
            return (CTSst)getTypeLoader().parse(xmlAsString, CTSst.type, null);
        }
        
        public static CTSst parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSst)getTypeLoader().parse(xmlAsString, CTSst.type, options);
        }
        
        public static CTSst parse(final File file) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(file, CTSst.type, null);
        }
        
        public static CTSst parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(file, CTSst.type, options);
        }
        
        public static CTSst parse(final URL u) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(u, CTSst.type, null);
        }
        
        public static CTSst parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(u, CTSst.type, options);
        }
        
        public static CTSst parse(final InputStream is) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(is, CTSst.type, null);
        }
        
        public static CTSst parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(is, CTSst.type, options);
        }
        
        public static CTSst parse(final Reader r) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(r, CTSst.type, null);
        }
        
        public static CTSst parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSst)getTypeLoader().parse(r, CTSst.type, options);
        }
        
        public static CTSst parse(final XMLStreamReader sr) throws XmlException {
            return (CTSst)getTypeLoader().parse(sr, CTSst.type, null);
        }
        
        public static CTSst parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSst)getTypeLoader().parse(sr, CTSst.type, options);
        }
        
        public static CTSst parse(final Node node) throws XmlException {
            return (CTSst)getTypeLoader().parse(node, CTSst.type, null);
        }
        
        public static CTSst parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSst)getTypeLoader().parse(node, CTSst.type, options);
        }
        
        private Factory() {
        }
    }
}
