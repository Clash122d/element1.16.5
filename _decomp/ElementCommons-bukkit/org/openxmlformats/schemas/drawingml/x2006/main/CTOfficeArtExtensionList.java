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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOfficeArtExtensionList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctofficeartextensionlista211type");
    
    List<CTOfficeArtExtension> getExtList();
    
    CTOfficeArtExtension[] getExtArray();
    
    CTOfficeArtExtension getExtArray(final int p0);
    
    int sizeOfExtArray();
    
    void setExtArray(final CTOfficeArtExtension[] p0);
    
    void setExtArray(final int p0, final CTOfficeArtExtension p1);
    
    CTOfficeArtExtension insertNewExt(final int p0);
    
    CTOfficeArtExtension addNewExt();
    
    void removeExt(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOfficeArtExtensionList newInstance() {
            return (CTOfficeArtExtensionList)getTypeLoader().newInstance(CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList newInstance(final XmlOptions options) {
            return (CTOfficeArtExtensionList)getTypeLoader().newInstance(CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final String xmlAsString) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(xmlAsString, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(xmlAsString, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final File file) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(file, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(file, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final URL u) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(u, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(u, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final InputStream is) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(is, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(is, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final Reader r) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(r, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(r, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final XMLStreamReader sr) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(sr, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(sr, CTOfficeArtExtensionList.type, options);
        }
        
        public static CTOfficeArtExtensionList parse(final Node node) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(node, CTOfficeArtExtensionList.type, null);
        }
        
        public static CTOfficeArtExtensionList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOfficeArtExtensionList)getTypeLoader().parse(node, CTOfficeArtExtensionList.type, options);
        }
        
        private Factory() {
        }
    }
}
