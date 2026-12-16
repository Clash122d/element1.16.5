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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSingleXmlCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsinglexmlcell7790type");
    
    CTXmlCellPr getXmlCellPr();
    
    void setXmlCellPr(final CTXmlCellPr p0);
    
    CTXmlCellPr addNewXmlCellPr();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    String getR();
    
    STCellRef xgetR();
    
    void setR(final String p0);
    
    void xsetR(final STCellRef p0);
    
    long getConnectionId();
    
    XmlUnsignedInt xgetConnectionId();
    
    void setConnectionId(final long p0);
    
    void xsetConnectionId(final XmlUnsignedInt p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSingleXmlCell newInstance() {
            return (CTSingleXmlCell)getTypeLoader().newInstance(CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell newInstance(final XmlOptions options) {
            return (CTSingleXmlCell)getTypeLoader().newInstance(CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final String xmlAsString) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(xmlAsString, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(xmlAsString, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final File file) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(file, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(file, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final URL u) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(u, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(u, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final InputStream is) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(is, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(is, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final Reader r) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(r, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCell)getTypeLoader().parse(r, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(sr, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(sr, CTSingleXmlCell.type, options);
        }
        
        public static CTSingleXmlCell parse(final Node node) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(node, CTSingleXmlCell.type, null);
        }
        
        public static CTSingleXmlCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCell)getTypeLoader().parse(node, CTSingleXmlCell.type, options);
        }
        
        private Factory() {
        }
    }
}
