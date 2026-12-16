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
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmbeddedWAVAudioFile;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLTimeTargetElement extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttltimetargetelementdca9type");
    
    CTEmpty getSldTgt();
    
    boolean isSetSldTgt();
    
    void setSldTgt(final CTEmpty p0);
    
    CTEmpty addNewSldTgt();
    
    void unsetSldTgt();
    
    CTEmbeddedWAVAudioFile getSndTgt();
    
    boolean isSetSndTgt();
    
    void setSndTgt(final CTEmbeddedWAVAudioFile p0);
    
    CTEmbeddedWAVAudioFile addNewSndTgt();
    
    void unsetSndTgt();
    
    CTTLShapeTargetElement getSpTgt();
    
    boolean isSetSpTgt();
    
    void setSpTgt(final CTTLShapeTargetElement p0);
    
    CTTLShapeTargetElement addNewSpTgt();
    
    void unsetSpTgt();
    
    CTTLSubShapeId getInkTgt();
    
    boolean isSetInkTgt();
    
    void setInkTgt(final CTTLSubShapeId p0);
    
    CTTLSubShapeId addNewInkTgt();
    
    void unsetInkTgt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLTimeTargetElement newInstance() {
            return (CTTLTimeTargetElement)getTypeLoader().newInstance(CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement newInstance(final XmlOptions options) {
            return (CTTLTimeTargetElement)getTypeLoader().newInstance(CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final String xmlAsString) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(xmlAsString, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(xmlAsString, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final File file) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(file, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(file, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final URL u) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(u, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(u, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final InputStream is) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(is, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(is, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final Reader r) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(r, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(r, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(sr, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(sr, CTTLTimeTargetElement.type, options);
        }
        
        public static CTTLTimeTargetElement parse(final Node node) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(node, CTTLTimeTargetElement.type, null);
        }
        
        public static CTTLTimeTargetElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLTimeTargetElement)getTypeLoader().parse(node, CTTLTimeTargetElement.type, options);
        }
        
        private Factory() {
        }
    }
}
