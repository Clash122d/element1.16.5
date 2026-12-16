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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPageField extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagefield338atype");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    int getFld();
    
    XmlInt xgetFld();
    
    void setFld(final int p0);
    
    void xsetFld(final XmlInt p0);
    
    long getItem();
    
    XmlUnsignedInt xgetItem();
    
    boolean isSetItem();
    
    void setItem(final long p0);
    
    void xsetItem(final XmlUnsignedInt p0);
    
    void unsetItem();
    
    int getHier();
    
    XmlInt xgetHier();
    
    boolean isSetHier();
    
    void setHier(final int p0);
    
    void xsetHier(final XmlInt p0);
    
    void unsetHier();
    
    String getName();
    
    STXstring xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    void unsetName();
    
    String getCap();
    
    STXstring xgetCap();
    
    boolean isSetCap();
    
    void setCap(final String p0);
    
    void xsetCap(final STXstring p0);
    
    void unsetCap();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPageField newInstance() {
            return (CTPageField)getTypeLoader().newInstance(CTPageField.type, null);
        }
        
        public static CTPageField newInstance(final XmlOptions options) {
            return (CTPageField)getTypeLoader().newInstance(CTPageField.type, options);
        }
        
        public static CTPageField parse(final String xmlAsString) throws XmlException {
            return (CTPageField)getTypeLoader().parse(xmlAsString, CTPageField.type, null);
        }
        
        public static CTPageField parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageField)getTypeLoader().parse(xmlAsString, CTPageField.type, options);
        }
        
        public static CTPageField parse(final File file) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(file, CTPageField.type, null);
        }
        
        public static CTPageField parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(file, CTPageField.type, options);
        }
        
        public static CTPageField parse(final URL u) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(u, CTPageField.type, null);
        }
        
        public static CTPageField parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(u, CTPageField.type, options);
        }
        
        public static CTPageField parse(final InputStream is) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(is, CTPageField.type, null);
        }
        
        public static CTPageField parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(is, CTPageField.type, options);
        }
        
        public static CTPageField parse(final Reader r) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(r, CTPageField.type, null);
        }
        
        public static CTPageField parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageField)getTypeLoader().parse(r, CTPageField.type, options);
        }
        
        public static CTPageField parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageField)getTypeLoader().parse(sr, CTPageField.type, null);
        }
        
        public static CTPageField parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageField)getTypeLoader().parse(sr, CTPageField.type, options);
        }
        
        public static CTPageField parse(final Node node) throws XmlException {
            return (CTPageField)getTypeLoader().parse(node, CTPageField.type, null);
        }
        
        public static CTPageField parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageField)getTypeLoader().parse(node, CTPageField.type, options);
        }
        
        private Factory() {
        }
    }
}
