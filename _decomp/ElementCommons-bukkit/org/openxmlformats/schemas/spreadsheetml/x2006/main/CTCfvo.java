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
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCfvo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcfvo7ca5type");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STCfvoType.Enum getType();
    
    STCfvoType xgetType();
    
    void setType(final STCfvoType.Enum p0);
    
    void xsetType(final STCfvoType p0);
    
    String getVal();
    
    STXstring xgetVal();
    
    boolean isSetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STXstring p0);
    
    void unsetVal();
    
    boolean getGte();
    
    XmlBoolean xgetGte();
    
    boolean isSetGte();
    
    void setGte(final boolean p0);
    
    void xsetGte(final XmlBoolean p0);
    
    void unsetGte();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCfvo newInstance() {
            return (CTCfvo)getTypeLoader().newInstance(CTCfvo.type, null);
        }
        
        public static CTCfvo newInstance(final XmlOptions options) {
            return (CTCfvo)getTypeLoader().newInstance(CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final String xmlAsString) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(xmlAsString, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(xmlAsString, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final File file) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(file, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(file, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final URL u) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(u, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(u, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final InputStream is) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(is, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(is, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final Reader r) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(r, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCfvo)getTypeLoader().parse(r, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final XMLStreamReader sr) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(sr, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(sr, CTCfvo.type, options);
        }
        
        public static CTCfvo parse(final Node node) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(node, CTCfvo.type, null);
        }
        
        public static CTCfvo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCfvo)getTypeLoader().parse(node, CTCfvo.type, options);
        }
        
        private Factory() {
        }
    }
}
