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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTIconSet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cticonset2648type");
    
    List<CTCfvo> getCfvoList();
    
    CTCfvo[] getCfvoArray();
    
    CTCfvo getCfvoArray(final int p0);
    
    int sizeOfCfvoArray();
    
    void setCfvoArray(final CTCfvo[] p0);
    
    void setCfvoArray(final int p0, final CTCfvo p1);
    
    CTCfvo insertNewCfvo(final int p0);
    
    CTCfvo addNewCfvo();
    
    void removeCfvo(final int p0);
    
    STIconSetType.Enum getIconSet();
    
    STIconSetType xgetIconSet();
    
    boolean isSetIconSet();
    
    void setIconSet(final STIconSetType.Enum p0);
    
    void xsetIconSet(final STIconSetType p0);
    
    void unsetIconSet();
    
    boolean getShowValue();
    
    XmlBoolean xgetShowValue();
    
    boolean isSetShowValue();
    
    void setShowValue(final boolean p0);
    
    void xsetShowValue(final XmlBoolean p0);
    
    void unsetShowValue();
    
    boolean getPercent();
    
    XmlBoolean xgetPercent();
    
    boolean isSetPercent();
    
    void setPercent(final boolean p0);
    
    void xsetPercent(final XmlBoolean p0);
    
    void unsetPercent();
    
    boolean getReverse();
    
    XmlBoolean xgetReverse();
    
    boolean isSetReverse();
    
    void setReverse(final boolean p0);
    
    void xsetReverse(final XmlBoolean p0);
    
    void unsetReverse();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTIconSet newInstance() {
            return (CTIconSet)getTypeLoader().newInstance(CTIconSet.type, null);
        }
        
        public static CTIconSet newInstance(final XmlOptions options) {
            return (CTIconSet)getTypeLoader().newInstance(CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final String xmlAsString) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(xmlAsString, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(xmlAsString, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final File file) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(file, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(file, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final URL u) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(u, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(u, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final InputStream is) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(is, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(is, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final Reader r) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(r, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIconSet)getTypeLoader().parse(r, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final XMLStreamReader sr) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(sr, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(sr, CTIconSet.type, options);
        }
        
        public static CTIconSet parse(final Node node) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(node, CTIconSet.type, null);
        }
        
        public static CTIconSet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIconSet)getTypeLoader().parse(node, CTIconSet.type, options);
        }
        
        private Factory() {
        }
    }
}
