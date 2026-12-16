// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHeaderFooter extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctheaderfooterb29dtype");
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    boolean getSldNum();
    
    XmlBoolean xgetSldNum();
    
    boolean isSetSldNum();
    
    void setSldNum(final boolean p0);
    
    void xsetSldNum(final XmlBoolean p0);
    
    void unsetSldNum();
    
    boolean getHdr();
    
    XmlBoolean xgetHdr();
    
    boolean isSetHdr();
    
    void setHdr(final boolean p0);
    
    void xsetHdr(final XmlBoolean p0);
    
    void unsetHdr();
    
    boolean getFtr();
    
    XmlBoolean xgetFtr();
    
    boolean isSetFtr();
    
    void setFtr(final boolean p0);
    
    void xsetFtr(final XmlBoolean p0);
    
    void unsetFtr();
    
    boolean getDt();
    
    XmlBoolean xgetDt();
    
    boolean isSetDt();
    
    void setDt(final boolean p0);
    
    void xsetDt(final XmlBoolean p0);
    
    void unsetDt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHeaderFooter newInstance() {
            return (CTHeaderFooter)getTypeLoader().newInstance(CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter newInstance(final XmlOptions options) {
            return (CTHeaderFooter)getTypeLoader().newInstance(CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final String xmlAsString) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(xmlAsString, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(xmlAsString, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final File file) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(file, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(file, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final URL u) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(u, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(u, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final InputStream is) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(is, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(is, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final Reader r) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(r, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(r, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final XMLStreamReader sr) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(sr, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(sr, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final Node node) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(node, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(node, CTHeaderFooter.type, options);
        }
        
        private Factory() {
        }
    }
}
