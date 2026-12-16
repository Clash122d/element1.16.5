// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface CTAxDataSource extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctaxdatasource1440type");
    
    CTMultiLvlStrRef getMultiLvlStrRef();
    
    boolean isSetMultiLvlStrRef();
    
    void setMultiLvlStrRef(final CTMultiLvlStrRef p0);
    
    CTMultiLvlStrRef addNewMultiLvlStrRef();
    
    void unsetMultiLvlStrRef();
    
    CTNumRef getNumRef();
    
    boolean isSetNumRef();
    
    void setNumRef(final CTNumRef p0);
    
    CTNumRef addNewNumRef();
    
    void unsetNumRef();
    
    CTNumData getNumLit();
    
    boolean isSetNumLit();
    
    void setNumLit(final CTNumData p0);
    
    CTNumData addNewNumLit();
    
    void unsetNumLit();
    
    CTStrRef getStrRef();
    
    boolean isSetStrRef();
    
    void setStrRef(final CTStrRef p0);
    
    CTStrRef addNewStrRef();
    
    void unsetStrRef();
    
    CTStrData getStrLit();
    
    boolean isSetStrLit();
    
    void setStrLit(final CTStrData p0);
    
    CTStrData addNewStrLit();
    
    void unsetStrLit();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAxDataSource newInstance() {
            return (CTAxDataSource)getTypeLoader().newInstance(CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource newInstance(final XmlOptions options) {
            return (CTAxDataSource)getTypeLoader().newInstance(CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final String xmlAsString) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(xmlAsString, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(xmlAsString, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final File file) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(file, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(file, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final URL u) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(u, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(u, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final InputStream is) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(is, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(is, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final Reader r) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(r, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAxDataSource)getTypeLoader().parse(r, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final XMLStreamReader sr) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(sr, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(sr, CTAxDataSource.type, options);
        }
        
        public static CTAxDataSource parse(final Node node) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(node, CTAxDataSource.type, null);
        }
        
        public static CTAxDataSource parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAxDataSource)getTypeLoader().parse(node, CTAxDataSource.type, options);
        }
        
        private Factory() {
        }
    }
}
