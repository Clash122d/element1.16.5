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

public interface CTDefinedNames extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdefinednamesce48type");
    
    List<CTDefinedName> getDefinedNameList();
    
    CTDefinedName[] getDefinedNameArray();
    
    CTDefinedName getDefinedNameArray(final int p0);
    
    int sizeOfDefinedNameArray();
    
    void setDefinedNameArray(final CTDefinedName[] p0);
    
    void setDefinedNameArray(final int p0, final CTDefinedName p1);
    
    CTDefinedName insertNewDefinedName(final int p0);
    
    CTDefinedName addNewDefinedName();
    
    void removeDefinedName(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDefinedNames newInstance() {
            return (CTDefinedNames)getTypeLoader().newInstance(CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames newInstance(final XmlOptions options) {
            return (CTDefinedNames)getTypeLoader().newInstance(CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final String xmlAsString) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(xmlAsString, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(xmlAsString, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final File file) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(file, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(file, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final URL u) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(u, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(u, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final InputStream is) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(is, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(is, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final Reader r) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(r, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedNames)getTypeLoader().parse(r, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final XMLStreamReader sr) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(sr, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(sr, CTDefinedNames.type, options);
        }
        
        public static CTDefinedNames parse(final Node node) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(node, CTDefinedNames.type, null);
        }
        
        public static CTDefinedNames parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDefinedNames)getTypeLoader().parse(node, CTDefinedNames.type, options);
        }
        
        private Factory() {
        }
    }
}
