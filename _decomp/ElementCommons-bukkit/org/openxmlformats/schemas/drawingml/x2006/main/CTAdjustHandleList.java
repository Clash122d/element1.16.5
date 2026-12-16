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

public interface CTAdjustHandleList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctadjusthandlelistfdb0type");
    
    List<CTXYAdjustHandle> getAhXYList();
    
    CTXYAdjustHandle[] getAhXYArray();
    
    CTXYAdjustHandle getAhXYArray(final int p0);
    
    int sizeOfAhXYArray();
    
    void setAhXYArray(final CTXYAdjustHandle[] p0);
    
    void setAhXYArray(final int p0, final CTXYAdjustHandle p1);
    
    CTXYAdjustHandle insertNewAhXY(final int p0);
    
    CTXYAdjustHandle addNewAhXY();
    
    void removeAhXY(final int p0);
    
    List<CTPolarAdjustHandle> getAhPolarList();
    
    CTPolarAdjustHandle[] getAhPolarArray();
    
    CTPolarAdjustHandle getAhPolarArray(final int p0);
    
    int sizeOfAhPolarArray();
    
    void setAhPolarArray(final CTPolarAdjustHandle[] p0);
    
    void setAhPolarArray(final int p0, final CTPolarAdjustHandle p1);
    
    CTPolarAdjustHandle insertNewAhPolar(final int p0);
    
    CTPolarAdjustHandle addNewAhPolar();
    
    void removeAhPolar(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAdjustHandleList newInstance() {
            return (CTAdjustHandleList)getTypeLoader().newInstance(CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList newInstance(final XmlOptions options) {
            return (CTAdjustHandleList)getTypeLoader().newInstance(CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final String xmlAsString) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(xmlAsString, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(xmlAsString, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final File file) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(file, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(file, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final URL u) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(u, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(u, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final InputStream is) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(is, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(is, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final Reader r) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(r, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjustHandleList)getTypeLoader().parse(r, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final XMLStreamReader sr) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(sr, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(sr, CTAdjustHandleList.type, options);
        }
        
        public static CTAdjustHandleList parse(final Node node) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(node, CTAdjustHandleList.type, null);
        }
        
        public static CTAdjustHandleList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAdjustHandleList)getTypeLoader().parse(node, CTAdjustHandleList.type, options);
        }
        
        private Factory() {
        }
    }
}
