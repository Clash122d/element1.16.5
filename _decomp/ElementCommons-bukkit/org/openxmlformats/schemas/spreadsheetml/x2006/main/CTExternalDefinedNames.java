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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalDefinedNames extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternaldefinednamesccf3type");
    
    List<CTExternalDefinedName> getDefinedNameList();
    
    CTExternalDefinedName[] getDefinedNameArray();
    
    CTExternalDefinedName getDefinedNameArray(final int p0);
    
    int sizeOfDefinedNameArray();
    
    void setDefinedNameArray(final CTExternalDefinedName[] p0);
    
    void setDefinedNameArray(final int p0, final CTExternalDefinedName p1);
    
    CTExternalDefinedName insertNewDefinedName(final int p0);
    
    CTExternalDefinedName addNewDefinedName();
    
    void removeDefinedName(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalDefinedNames newInstance() {
            return (CTExternalDefinedNames)getTypeLoader().newInstance(CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames newInstance(final XmlOptions options) {
            return (CTExternalDefinedNames)getTypeLoader().newInstance(CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final String xmlAsString) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(xmlAsString, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(xmlAsString, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final File file) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(file, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(file, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final URL u) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(u, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(u, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(is, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(is, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final Reader r) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(r, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedNames)getTypeLoader().parse(r, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(sr, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(sr, CTExternalDefinedNames.type, options);
        }
        
        public static CTExternalDefinedNames parse(final Node node) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(node, CTExternalDefinedNames.type, null);
        }
        
        public static CTExternalDefinedNames parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedNames)getTypeLoader().parse(node, CTExternalDefinedNames.type, options);
        }
        
        private Factory() {
        }
    }
}
