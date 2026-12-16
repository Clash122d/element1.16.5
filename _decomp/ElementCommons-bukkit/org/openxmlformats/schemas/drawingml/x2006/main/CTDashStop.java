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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDashStop extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdashstopdc4ftype");
    
    Object getD();
    
    STPositivePercentage xgetD();
    
    void setD(final Object p0);
    
    void xsetD(final STPositivePercentage p0);
    
    Object getSp();
    
    STPositivePercentage xgetSp();
    
    void setSp(final Object p0);
    
    void xsetSp(final STPositivePercentage p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDashStop newInstance() {
            return (CTDashStop)getTypeLoader().newInstance(CTDashStop.type, null);
        }
        
        public static CTDashStop newInstance(final XmlOptions options) {
            return (CTDashStop)getTypeLoader().newInstance(CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final String xmlAsString) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(xmlAsString, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(xmlAsString, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final File file) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(file, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(file, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final URL u) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(u, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(u, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final InputStream is) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(is, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(is, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final Reader r) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(r, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDashStop)getTypeLoader().parse(r, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final XMLStreamReader sr) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(sr, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(sr, CTDashStop.type, options);
        }
        
        public static CTDashStop parse(final Node node) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(node, CTDashStop.type, null);
        }
        
        public static CTDashStop parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDashStop)getTypeLoader().parse(node, CTDashStop.type, options);
        }
        
        private Factory() {
        }
    }
}
