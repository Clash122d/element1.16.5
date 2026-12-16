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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableCol extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablecol19edtype");
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    Object getW();
    
    STCoordinate xgetW();
    
    void setW(final Object p0);
    
    void xsetW(final STCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableCol newInstance() {
            return (CTTableCol)getTypeLoader().newInstance(CTTableCol.type, null);
        }
        
        public static CTTableCol newInstance(final XmlOptions options) {
            return (CTTableCol)getTypeLoader().newInstance(CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final String xmlAsString) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(xmlAsString, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(xmlAsString, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final File file) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(file, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(file, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final URL u) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(u, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(u, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final InputStream is) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(is, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(is, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final Reader r) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(r, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCol)getTypeLoader().parse(r, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(sr, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(sr, CTTableCol.type, options);
        }
        
        public static CTTableCol parse(final Node node) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(node, CTTableCol.type, null);
        }
        
        public static CTTableCol parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableCol)getTypeLoader().parse(node, CTTableCol.type, options);
        }
        
        private Factory() {
        }
    }
}
