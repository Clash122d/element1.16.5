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

public interface CTDxf extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdxfa3b1type");
    
    CTFont getFont();
    
    boolean isSetFont();
    
    void setFont(final CTFont p0);
    
    CTFont addNewFont();
    
    void unsetFont();
    
    CTNumFmt getNumFmt();
    
    boolean isSetNumFmt();
    
    void setNumFmt(final CTNumFmt p0);
    
    CTNumFmt addNewNumFmt();
    
    void unsetNumFmt();
    
    CTFill getFill();
    
    boolean isSetFill();
    
    void setFill(final CTFill p0);
    
    CTFill addNewFill();
    
    void unsetFill();
    
    CTCellAlignment getAlignment();
    
    boolean isSetAlignment();
    
    void setAlignment(final CTCellAlignment p0);
    
    CTCellAlignment addNewAlignment();
    
    void unsetAlignment();
    
    CTBorder getBorder();
    
    boolean isSetBorder();
    
    void setBorder(final CTBorder p0);
    
    CTBorder addNewBorder();
    
    void unsetBorder();
    
    CTCellProtection getProtection();
    
    boolean isSetProtection();
    
    void setProtection(final CTCellProtection p0);
    
    CTCellProtection addNewProtection();
    
    void unsetProtection();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDxf newInstance() {
            return (CTDxf)getTypeLoader().newInstance(CTDxf.type, null);
        }
        
        public static CTDxf newInstance(final XmlOptions options) {
            return (CTDxf)getTypeLoader().newInstance(CTDxf.type, options);
        }
        
        public static CTDxf parse(final String xmlAsString) throws XmlException {
            return (CTDxf)getTypeLoader().parse(xmlAsString, CTDxf.type, null);
        }
        
        public static CTDxf parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDxf)getTypeLoader().parse(xmlAsString, CTDxf.type, options);
        }
        
        public static CTDxf parse(final File file) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(file, CTDxf.type, null);
        }
        
        public static CTDxf parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(file, CTDxf.type, options);
        }
        
        public static CTDxf parse(final URL u) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(u, CTDxf.type, null);
        }
        
        public static CTDxf parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(u, CTDxf.type, options);
        }
        
        public static CTDxf parse(final InputStream is) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(is, CTDxf.type, null);
        }
        
        public static CTDxf parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(is, CTDxf.type, options);
        }
        
        public static CTDxf parse(final Reader r) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(r, CTDxf.type, null);
        }
        
        public static CTDxf parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDxf)getTypeLoader().parse(r, CTDxf.type, options);
        }
        
        public static CTDxf parse(final XMLStreamReader sr) throws XmlException {
            return (CTDxf)getTypeLoader().parse(sr, CTDxf.type, null);
        }
        
        public static CTDxf parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDxf)getTypeLoader().parse(sr, CTDxf.type, options);
        }
        
        public static CTDxf parse(final Node node) throws XmlException {
            return (CTDxf)getTypeLoader().parse(node, CTDxf.type, null);
        }
        
        public static CTDxf parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDxf)getTypeLoader().parse(node, CTDxf.type, options);
        }
        
        private Factory() {
        }
    }
}
