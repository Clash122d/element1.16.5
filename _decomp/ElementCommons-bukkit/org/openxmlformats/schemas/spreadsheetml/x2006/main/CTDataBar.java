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
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDataBar extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdatabar4128type");
    
    List<CTCfvo> getCfvoList();
    
    CTCfvo[] getCfvoArray();
    
    CTCfvo getCfvoArray(final int p0);
    
    int sizeOfCfvoArray();
    
    void setCfvoArray(final CTCfvo[] p0);
    
    void setCfvoArray(final int p0, final CTCfvo p1);
    
    CTCfvo insertNewCfvo(final int p0);
    
    CTCfvo addNewCfvo();
    
    void removeCfvo(final int p0);
    
    CTColor getColor();
    
    void setColor(final CTColor p0);
    
    CTColor addNewColor();
    
    long getMinLength();
    
    XmlUnsignedInt xgetMinLength();
    
    boolean isSetMinLength();
    
    void setMinLength(final long p0);
    
    void xsetMinLength(final XmlUnsignedInt p0);
    
    void unsetMinLength();
    
    long getMaxLength();
    
    XmlUnsignedInt xgetMaxLength();
    
    boolean isSetMaxLength();
    
    void setMaxLength(final long p0);
    
    void xsetMaxLength(final XmlUnsignedInt p0);
    
    void unsetMaxLength();
    
    boolean getShowValue();
    
    XmlBoolean xgetShowValue();
    
    boolean isSetShowValue();
    
    void setShowValue(final boolean p0);
    
    void xsetShowValue(final XmlBoolean p0);
    
    void unsetShowValue();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDataBar newInstance() {
            return (CTDataBar)getTypeLoader().newInstance(CTDataBar.type, null);
        }
        
        public static CTDataBar newInstance(final XmlOptions options) {
            return (CTDataBar)getTypeLoader().newInstance(CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final String xmlAsString) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(xmlAsString, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(xmlAsString, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final File file) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(file, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(file, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final URL u) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(u, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(u, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final InputStream is) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(is, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(is, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final Reader r) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(r, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDataBar)getTypeLoader().parse(r, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final XMLStreamReader sr) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(sr, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(sr, CTDataBar.type, options);
        }
        
        public static CTDataBar parse(final Node node) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(node, CTDataBar.type, null);
        }
        
        public static CTDataBar parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDataBar)getTypeLoader().parse(node, CTDataBar.type, options);
        }
        
        private Factory() {
        }
    }
}
