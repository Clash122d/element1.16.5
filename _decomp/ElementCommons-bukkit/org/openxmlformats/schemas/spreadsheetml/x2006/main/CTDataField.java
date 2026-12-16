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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDataField extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdatafield6f0ftype");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    STXstring xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    void unsetName();
    
    long getFld();
    
    XmlUnsignedInt xgetFld();
    
    void setFld(final long p0);
    
    void xsetFld(final XmlUnsignedInt p0);
    
    STDataConsolidateFunction.Enum getSubtotal();
    
    STDataConsolidateFunction xgetSubtotal();
    
    boolean isSetSubtotal();
    
    void setSubtotal(final STDataConsolidateFunction.Enum p0);
    
    void xsetSubtotal(final STDataConsolidateFunction p0);
    
    void unsetSubtotal();
    
    STShowDataAs.Enum getShowDataAs();
    
    STShowDataAs xgetShowDataAs();
    
    boolean isSetShowDataAs();
    
    void setShowDataAs(final STShowDataAs.Enum p0);
    
    void xsetShowDataAs(final STShowDataAs p0);
    
    void unsetShowDataAs();
    
    int getBaseField();
    
    XmlInt xgetBaseField();
    
    boolean isSetBaseField();
    
    void setBaseField(final int p0);
    
    void xsetBaseField(final XmlInt p0);
    
    void unsetBaseField();
    
    long getBaseItem();
    
    XmlUnsignedInt xgetBaseItem();
    
    boolean isSetBaseItem();
    
    void setBaseItem(final long p0);
    
    void xsetBaseItem(final XmlUnsignedInt p0);
    
    void unsetBaseItem();
    
    long getNumFmtId();
    
    STNumFmtId xgetNumFmtId();
    
    boolean isSetNumFmtId();
    
    void setNumFmtId(final long p0);
    
    void xsetNumFmtId(final STNumFmtId p0);
    
    void unsetNumFmtId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDataField newInstance() {
            return (CTDataField)getTypeLoader().newInstance(CTDataField.type, null);
        }
        
        public static CTDataField newInstance(final XmlOptions options) {
            return (CTDataField)getTypeLoader().newInstance(CTDataField.type, options);
        }
        
        public static CTDataField parse(final String xmlAsString) throws XmlException {
            return (CTDataField)getTypeLoader().parse(xmlAsString, CTDataField.type, null);
        }
        
        public static CTDataField parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDataField)getTypeLoader().parse(xmlAsString, CTDataField.type, options);
        }
        
        public static CTDataField parse(final File file) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(file, CTDataField.type, null);
        }
        
        public static CTDataField parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(file, CTDataField.type, options);
        }
        
        public static CTDataField parse(final URL u) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(u, CTDataField.type, null);
        }
        
        public static CTDataField parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(u, CTDataField.type, options);
        }
        
        public static CTDataField parse(final InputStream is) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(is, CTDataField.type, null);
        }
        
        public static CTDataField parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(is, CTDataField.type, options);
        }
        
        public static CTDataField parse(final Reader r) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(r, CTDataField.type, null);
        }
        
        public static CTDataField parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDataField)getTypeLoader().parse(r, CTDataField.type, options);
        }
        
        public static CTDataField parse(final XMLStreamReader sr) throws XmlException {
            return (CTDataField)getTypeLoader().parse(sr, CTDataField.type, null);
        }
        
        public static CTDataField parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDataField)getTypeLoader().parse(sr, CTDataField.type, options);
        }
        
        public static CTDataField parse(final Node node) throws XmlException {
            return (CTDataField)getTypeLoader().parse(node, CTDataField.type, null);
        }
        
        public static CTDataField parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDataField)getTypeLoader().parse(node, CTDataField.type, options);
        }
        
        private Factory() {
        }
    }
}
