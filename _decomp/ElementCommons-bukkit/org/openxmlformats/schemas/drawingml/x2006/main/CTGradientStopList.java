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

public interface CTGradientStopList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgradientstoplist7eabtype");
    
    List<CTGradientStop> getGsList();
    
    CTGradientStop[] getGsArray();
    
    CTGradientStop getGsArray(final int p0);
    
    int sizeOfGsArray();
    
    void setGsArray(final CTGradientStop[] p0);
    
    void setGsArray(final int p0, final CTGradientStop p1);
    
    CTGradientStop insertNewGs(final int p0);
    
    CTGradientStop addNewGs();
    
    void removeGs(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGradientStopList newInstance() {
            return (CTGradientStopList)getTypeLoader().newInstance(CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList newInstance(final XmlOptions options) {
            return (CTGradientStopList)getTypeLoader().newInstance(CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final String xmlAsString) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(xmlAsString, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(xmlAsString, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final File file) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(file, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(file, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final URL u) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(u, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(u, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final InputStream is) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(is, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(is, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final Reader r) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(r, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGradientStopList)getTypeLoader().parse(r, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final XMLStreamReader sr) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(sr, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(sr, CTGradientStopList.type, options);
        }
        
        public static CTGradientStopList parse(final Node node) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(node, CTGradientStopList.type, null);
        }
        
        public static CTGradientStopList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGradientStopList)getTypeLoader().parse(node, CTGradientStopList.type, options);
        }
        
        private Factory() {
        }
    }
}
