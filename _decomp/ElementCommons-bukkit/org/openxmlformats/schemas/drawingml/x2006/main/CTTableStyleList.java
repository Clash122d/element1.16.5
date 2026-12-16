// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableStyleList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestylelist4bdctype");
    
    List<CTTableStyle> getTblStyleList();
    
    CTTableStyle[] getTblStyleArray();
    
    CTTableStyle getTblStyleArray(final int p0);
    
    int sizeOfTblStyleArray();
    
    void setTblStyleArray(final CTTableStyle[] p0);
    
    void setTblStyleArray(final int p0, final CTTableStyle p1);
    
    CTTableStyle insertNewTblStyle(final int p0);
    
    CTTableStyle addNewTblStyle();
    
    void removeTblStyle(final int p0);
    
    String getDef();
    
    STGuid xgetDef();
    
    void setDef(final String p0);
    
    void xsetDef(final STGuid p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyleList newInstance() {
            return (CTTableStyleList)getTypeLoader().newInstance(CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList newInstance(final XmlOptions options) {
            return (CTTableStyleList)getTypeLoader().newInstance(CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final String xmlAsString) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(xmlAsString, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(xmlAsString, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final File file) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(file, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(file, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final URL u) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(u, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(u, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(is, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(is, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(r, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleList)getTypeLoader().parse(r, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(sr, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(sr, CTTableStyleList.type, options);
        }
        
        public static CTTableStyleList parse(final Node node) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(node, CTTableStyleList.type, null);
        }
        
        public static CTTableStyleList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyleList)getTypeLoader().parse(node, CTTableStyleList.type, options);
        }
        
        private Factory() {
        }
    }
}
