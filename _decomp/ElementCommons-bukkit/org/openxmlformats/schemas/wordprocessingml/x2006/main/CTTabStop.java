// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTTabStop extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttabstop5ebbtype");
    
    STTabJc.Enum getVal();
    
    STTabJc xgetVal();
    
    void setVal(final STTabJc.Enum p0);
    
    void xsetVal(final STTabJc p0);
    
    STTabTlc.Enum getLeader();
    
    STTabTlc xgetLeader();
    
    boolean isSetLeader();
    
    void setLeader(final STTabTlc.Enum p0);
    
    void xsetLeader(final STTabTlc p0);
    
    void unsetLeader();
    
    Object getPos();
    
    STSignedTwipsMeasure xgetPos();
    
    void setPos(final Object p0);
    
    void xsetPos(final STSignedTwipsMeasure p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTabStop newInstance() {
            return (CTTabStop)getTypeLoader().newInstance(CTTabStop.type, null);
        }
        
        public static CTTabStop newInstance(final XmlOptions options) {
            return (CTTabStop)getTypeLoader().newInstance(CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final String xmlAsString) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(xmlAsString, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(xmlAsString, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final File file) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(file, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(file, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final URL u) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(u, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(u, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final InputStream is) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(is, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(is, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final Reader r) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(r, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTabStop)getTypeLoader().parse(r, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final XMLStreamReader sr) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(sr, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(sr, CTTabStop.type, options);
        }
        
        public static CTTabStop parse(final Node node) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(node, CTTabStop.type, null);
        }
        
        public static CTTabStop parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTabStop)getTypeLoader().parse(node, CTTabStop.type, options);
        }
        
        private Factory() {
        }
    }
}
