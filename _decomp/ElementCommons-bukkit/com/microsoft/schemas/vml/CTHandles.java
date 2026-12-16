// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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

public interface CTHandles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthandles5c1ftype");
    
    List<CTH> getHList();
    
    CTH[] getHArray();
    
    CTH getHArray(final int p0);
    
    int sizeOfHArray();
    
    void setHArray(final CTH[] p0);
    
    void setHArray(final int p0, final CTH p1);
    
    CTH insertNewH(final int p0);
    
    CTH addNewH();
    
    void removeH(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHandles newInstance() {
            return (CTHandles)getTypeLoader().newInstance(CTHandles.type, null);
        }
        
        public static CTHandles newInstance(final XmlOptions options) {
            return (CTHandles)getTypeLoader().newInstance(CTHandles.type, options);
        }
        
        public static CTHandles parse(final String xmlAsString) throws XmlException {
            return (CTHandles)getTypeLoader().parse(xmlAsString, CTHandles.type, null);
        }
        
        public static CTHandles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHandles)getTypeLoader().parse(xmlAsString, CTHandles.type, options);
        }
        
        public static CTHandles parse(final File file) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(file, CTHandles.type, null);
        }
        
        public static CTHandles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(file, CTHandles.type, options);
        }
        
        public static CTHandles parse(final URL u) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(u, CTHandles.type, null);
        }
        
        public static CTHandles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(u, CTHandles.type, options);
        }
        
        public static CTHandles parse(final InputStream is) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(is, CTHandles.type, null);
        }
        
        public static CTHandles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(is, CTHandles.type, options);
        }
        
        public static CTHandles parse(final Reader r) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(r, CTHandles.type, null);
        }
        
        public static CTHandles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHandles)getTypeLoader().parse(r, CTHandles.type, options);
        }
        
        public static CTHandles parse(final XMLStreamReader sr) throws XmlException {
            return (CTHandles)getTypeLoader().parse(sr, CTHandles.type, null);
        }
        
        public static CTHandles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHandles)getTypeLoader().parse(sr, CTHandles.type, options);
        }
        
        public static CTHandles parse(final Node node) throws XmlException {
            return (CTHandles)getTypeLoader().parse(node, CTHandles.type, null);
        }
        
        public static CTHandles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHandles)getTypeLoader().parse(node, CTHandles.type, options);
        }
        
        private Factory() {
        }
    }
}
