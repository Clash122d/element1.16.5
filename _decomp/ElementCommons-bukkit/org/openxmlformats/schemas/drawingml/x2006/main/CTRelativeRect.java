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

public interface CTRelativeRect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrelativerecta4ebtype");
    
    Object getL();
    
    STPercentage xgetL();
    
    boolean isSetL();
    
    void setL(final Object p0);
    
    void xsetL(final STPercentage p0);
    
    void unsetL();
    
    Object getT();
    
    STPercentage xgetT();
    
    boolean isSetT();
    
    void setT(final Object p0);
    
    void xsetT(final STPercentage p0);
    
    void unsetT();
    
    Object getR();
    
    STPercentage xgetR();
    
    boolean isSetR();
    
    void setR(final Object p0);
    
    void xsetR(final STPercentage p0);
    
    void unsetR();
    
    Object getB();
    
    STPercentage xgetB();
    
    boolean isSetB();
    
    void setB(final Object p0);
    
    void xsetB(final STPercentage p0);
    
    void unsetB();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRelativeRect newInstance() {
            return (CTRelativeRect)getTypeLoader().newInstance(CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect newInstance(final XmlOptions options) {
            return (CTRelativeRect)getTypeLoader().newInstance(CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final String xmlAsString) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(xmlAsString, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(xmlAsString, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final File file) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(file, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(file, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final URL u) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(u, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(u, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final InputStream is) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(is, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(is, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final Reader r) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(r, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRelativeRect)getTypeLoader().parse(r, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final XMLStreamReader sr) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(sr, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(sr, CTRelativeRect.type, options);
        }
        
        public static CTRelativeRect parse(final Node node) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(node, CTRelativeRect.type, null);
        }
        
        public static CTRelativeRect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRelativeRect)getTypeLoader().parse(node, CTRelativeRect.type, options);
        }
        
        private Factory() {
        }
    }
}
