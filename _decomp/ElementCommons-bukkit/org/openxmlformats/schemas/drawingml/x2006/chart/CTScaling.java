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

public interface CTScaling extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctscaling1dfftype");
    
    CTLogBase getLogBase();
    
    boolean isSetLogBase();
    
    void setLogBase(final CTLogBase p0);
    
    CTLogBase addNewLogBase();
    
    void unsetLogBase();
    
    CTOrientation getOrientation();
    
    boolean isSetOrientation();
    
    void setOrientation(final CTOrientation p0);
    
    CTOrientation addNewOrientation();
    
    void unsetOrientation();
    
    CTDouble getMax();
    
    boolean isSetMax();
    
    void setMax(final CTDouble p0);
    
    CTDouble addNewMax();
    
    void unsetMax();
    
    CTDouble getMin();
    
    boolean isSetMin();
    
    void setMin(final CTDouble p0);
    
    CTDouble addNewMin();
    
    void unsetMin();
    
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
        
        public static CTScaling newInstance() {
            return (CTScaling)getTypeLoader().newInstance(CTScaling.type, null);
        }
        
        public static CTScaling newInstance(final XmlOptions options) {
            return (CTScaling)getTypeLoader().newInstance(CTScaling.type, options);
        }
        
        public static CTScaling parse(final String xmlAsString) throws XmlException {
            return (CTScaling)getTypeLoader().parse(xmlAsString, CTScaling.type, null);
        }
        
        public static CTScaling parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTScaling)getTypeLoader().parse(xmlAsString, CTScaling.type, options);
        }
        
        public static CTScaling parse(final File file) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(file, CTScaling.type, null);
        }
        
        public static CTScaling parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(file, CTScaling.type, options);
        }
        
        public static CTScaling parse(final URL u) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(u, CTScaling.type, null);
        }
        
        public static CTScaling parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(u, CTScaling.type, options);
        }
        
        public static CTScaling parse(final InputStream is) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(is, CTScaling.type, null);
        }
        
        public static CTScaling parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(is, CTScaling.type, options);
        }
        
        public static CTScaling parse(final Reader r) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(r, CTScaling.type, null);
        }
        
        public static CTScaling parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTScaling)getTypeLoader().parse(r, CTScaling.type, options);
        }
        
        public static CTScaling parse(final XMLStreamReader sr) throws XmlException {
            return (CTScaling)getTypeLoader().parse(sr, CTScaling.type, null);
        }
        
        public static CTScaling parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTScaling)getTypeLoader().parse(sr, CTScaling.type, options);
        }
        
        public static CTScaling parse(final Node node) throws XmlException {
            return (CTScaling)getTypeLoader().parse(node, CTScaling.type, null);
        }
        
        public static CTScaling parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTScaling)getTypeLoader().parse(node, CTScaling.type, options);
        }
        
        private Factory() {
        }
    }
}
