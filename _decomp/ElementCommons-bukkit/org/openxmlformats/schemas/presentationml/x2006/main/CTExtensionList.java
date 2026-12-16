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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExtensionList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctextensionlist4772type");
    
    List<CTExtension> getExtList();
    
    CTExtension[] getExtArray();
    
    CTExtension getExtArray(final int p0);
    
    int sizeOfExtArray();
    
    void setExtArray(final CTExtension[] p0);
    
    void setExtArray(final int p0, final CTExtension p1);
    
    CTExtension insertNewExt(final int p0);
    
    CTExtension addNewExt();
    
    void removeExt(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExtensionList newInstance() {
            return (CTExtensionList)getTypeLoader().newInstance(CTExtensionList.type, null);
        }
        
        public static CTExtensionList newInstance(final XmlOptions options) {
            return (CTExtensionList)getTypeLoader().newInstance(CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final String xmlAsString) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(xmlAsString, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(xmlAsString, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final File file) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(file, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(file, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final URL u) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(u, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(u, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final InputStream is) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(is, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(is, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final Reader r) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(r, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExtensionList)getTypeLoader().parse(r, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final XMLStreamReader sr) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(sr, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(sr, CTExtensionList.type, options);
        }
        
        public static CTExtensionList parse(final Node node) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(node, CTExtensionList.type, null);
        }
        
        public static CTExtensionList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExtensionList)getTypeLoader().parse(node, CTExtensionList.type, options);
        }
        
        private Factory() {
        }
    }
}
