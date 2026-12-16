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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStrData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstrdatad58btype");
    
    CTUnsignedInt getPtCount();
    
    boolean isSetPtCount();
    
    void setPtCount(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewPtCount();
    
    void unsetPtCount();
    
    List<CTStrVal> getPtList();
    
    CTStrVal[] getPtArray();
    
    CTStrVal getPtArray(final int p0);
    
    int sizeOfPtArray();
    
    void setPtArray(final CTStrVal[] p0);
    
    void setPtArray(final int p0, final CTStrVal p1);
    
    CTStrVal insertNewPt(final int p0);
    
    CTStrVal addNewPt();
    
    void removePt(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStrData newInstance() {
            return (CTStrData)getTypeLoader().newInstance(CTStrData.type, null);
        }
        
        public static CTStrData newInstance(final XmlOptions options) {
            return (CTStrData)getTypeLoader().newInstance(CTStrData.type, options);
        }
        
        public static CTStrData parse(final String xmlAsString) throws XmlException {
            return (CTStrData)getTypeLoader().parse(xmlAsString, CTStrData.type, null);
        }
        
        public static CTStrData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStrData)getTypeLoader().parse(xmlAsString, CTStrData.type, options);
        }
        
        public static CTStrData parse(final File file) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(file, CTStrData.type, null);
        }
        
        public static CTStrData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(file, CTStrData.type, options);
        }
        
        public static CTStrData parse(final URL u) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(u, CTStrData.type, null);
        }
        
        public static CTStrData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(u, CTStrData.type, options);
        }
        
        public static CTStrData parse(final InputStream is) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(is, CTStrData.type, null);
        }
        
        public static CTStrData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(is, CTStrData.type, options);
        }
        
        public static CTStrData parse(final Reader r) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(r, CTStrData.type, null);
        }
        
        public static CTStrData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStrData)getTypeLoader().parse(r, CTStrData.type, options);
        }
        
        public static CTStrData parse(final XMLStreamReader sr) throws XmlException {
            return (CTStrData)getTypeLoader().parse(sr, CTStrData.type, null);
        }
        
        public static CTStrData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStrData)getTypeLoader().parse(sr, CTStrData.type, options);
        }
        
        public static CTStrData parse(final Node node) throws XmlException {
            return (CTStrData)getTypeLoader().parse(node, CTStrData.type, null);
        }
        
        public static CTStrData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStrData)getTypeLoader().parse(node, CTStrData.type, options);
        }
        
        private Factory() {
        }
    }
}
