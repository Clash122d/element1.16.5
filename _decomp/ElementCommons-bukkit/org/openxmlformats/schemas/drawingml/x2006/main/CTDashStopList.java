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

public interface CTDashStopList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdashstoplist920dtype");
    
    List<CTDashStop> getDsList();
    
    CTDashStop[] getDsArray();
    
    CTDashStop getDsArray(final int p0);
    
    int sizeOfDsArray();
    
    void setDsArray(final CTDashStop[] p0);
    
    void setDsArray(final int p0, final CTDashStop p1);
    
    CTDashStop insertNewDs(final int p0);
    
    CTDashStop addNewDs();
    
    void removeDs(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDashStopList newInstance() {
            return (CTDashStopList)getTypeLoader().newInstance(CTDashStopList.type, null);
        }
        
        public static CTDashStopList newInstance(final XmlOptions options) {
            return (CTDashStopList)getTypeLoader().newInstance(CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final String xmlAsString) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(xmlAsString, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(xmlAsString, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final File file) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(file, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(file, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final URL u) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(u, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(u, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final InputStream is) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(is, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(is, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final Reader r) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(r, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStopList)getTypeLoader().parse(r, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final XMLStreamReader sr) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(sr, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(sr, CTDashStopList.type, options);
        }
        
        public static CTDashStopList parse(final Node node) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(node, CTDashStopList.type, null);
        }
        
        public static CTDashStopList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDashStopList)getTypeLoader().parse(node, CTDashStopList.type, options);
        }
        
        private Factory() {
        }
    }
}
