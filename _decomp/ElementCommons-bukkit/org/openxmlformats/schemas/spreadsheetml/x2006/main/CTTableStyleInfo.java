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

public interface CTTableStyleInfo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestyleinfo499atype");
    
    String getName();
    
    STXstring xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    void unsetName();
    
    boolean getShowFirstColumn();
    
    XmlBoolean xgetShowFirstColumn();
    
    boolean isSetShowFirstColumn();
    
    void setShowFirstColumn(final boolean p0);
    
    void xsetShowFirstColumn(final XmlBoolean p0);
    
    void unsetShowFirstColumn();
    
    boolean getShowLastColumn();
    
    XmlBoolean xgetShowLastColumn();
    
    boolean isSetShowLastColumn();
    
    void setShowLastColumn(final boolean p0);
    
    void xsetShowLastColumn(final XmlBoolean p0);
    
    void unsetShowLastColumn();
    
    boolean getShowRowStripes();
    
    XmlBoolean xgetShowRowStripes();
    
    boolean isSetShowRowStripes();
    
    void setShowRowStripes(final boolean p0);
    
    void xsetShowRowStripes(final XmlBoolean p0);
    
    void unsetShowRowStripes();
    
    boolean getShowColumnStripes();
    
    XmlBoolean xgetShowColumnStripes();
    
    boolean isSetShowColumnStripes();
    
    void setShowColumnStripes(final boolean p0);
    
    void xsetShowColumnStripes(final XmlBoolean p0);
    
    void unsetShowColumnStripes();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyleInfo newInstance() {
            return (CTTableStyleInfo)getTypeLoader().newInstance(CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo newInstance(final XmlOptions options) {
            return (CTTableStyleInfo)getTypeLoader().newInstance(CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final String xmlAsString) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(xmlAsString, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(xmlAsString, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final File file) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(file, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(file, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final URL u) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(u, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(u, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(is, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(is, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(r, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleInfo)getTypeLoader().parse(r, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(sr, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(sr, CTTableStyleInfo.type, options);
        }
        
        public static CTTableStyleInfo parse(final Node node) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(node, CTTableStyleInfo.type, null);
        }
        
        public static CTTableStyleInfo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyleInfo)getTypeLoader().parse(node, CTTableStyleInfo.type, options);
        }
        
        private Factory() {
        }
    }
}
