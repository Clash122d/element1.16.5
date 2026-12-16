// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLMediaNodeVideo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttlmedianodevideoe3f8type");
    
    CTTLCommonMediaNodeData getCMediaNode();
    
    void setCMediaNode(final CTTLCommonMediaNodeData p0);
    
    CTTLCommonMediaNodeData addNewCMediaNode();
    
    boolean getFullScrn();
    
    XmlBoolean xgetFullScrn();
    
    boolean isSetFullScrn();
    
    void setFullScrn(final boolean p0);
    
    void xsetFullScrn(final XmlBoolean p0);
    
    void unsetFullScrn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLMediaNodeVideo newInstance() {
            return (CTTLMediaNodeVideo)getTypeLoader().newInstance(CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo newInstance(final XmlOptions options) {
            return (CTTLMediaNodeVideo)getTypeLoader().newInstance(CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final String xmlAsString) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(xmlAsString, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(xmlAsString, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final File file) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(file, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(file, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final URL u) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(u, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(u, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final InputStream is) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(is, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(is, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final Reader r) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(r, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(r, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(sr, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(sr, CTTLMediaNodeVideo.type, options);
        }
        
        public static CTTLMediaNodeVideo parse(final Node node) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(node, CTTLMediaNodeVideo.type, null);
        }
        
        public static CTTLMediaNodeVideo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLMediaNodeVideo)getTypeLoader().parse(node, CTTLMediaNodeVideo.type, options);
        }
        
        private Factory() {
        }
    }
}
