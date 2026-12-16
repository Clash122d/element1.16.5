// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office;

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
import org.apache.xmlbeans.XmlString;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTIdMap extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctidmap63fatype");
    
    STExt.Enum getExt();
    
    STExt xgetExt();
    
    boolean isSetExt();
    
    void setExt(final STExt.Enum p0);
    
    void xsetExt(final STExt p0);
    
    void unsetExt();
    
    String getData();
    
    XmlString xgetData();
    
    boolean isSetData();
    
    void setData(final String p0);
    
    void xsetData(final XmlString p0);
    
    void unsetData();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTIdMap newInstance() {
            return (CTIdMap)getTypeLoader().newInstance(CTIdMap.type, null);
        }
        
        public static CTIdMap newInstance(final XmlOptions options) {
            return (CTIdMap)getTypeLoader().newInstance(CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final String xmlAsString) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(xmlAsString, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(xmlAsString, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final File file) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(file, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(file, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final URL u) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(u, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(u, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final InputStream is) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(is, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(is, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final Reader r) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(r, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIdMap)getTypeLoader().parse(r, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final XMLStreamReader sr) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(sr, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(sr, CTIdMap.type, options);
        }
        
        public static CTIdMap parse(final Node node) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(node, CTIdMap.type, null);
        }
        
        public static CTIdMap parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIdMap)getTypeLoader().parse(node, CTIdMap.type, options);
        }
        
        private Factory() {
        }
    }
}
