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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHeight extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctheighta2e1type");
    
    Object getVal();
    
    STTwipsMeasure xgetVal();
    
    boolean isSetVal();
    
    void setVal(final Object p0);
    
    void xsetVal(final STTwipsMeasure p0);
    
    void unsetVal();
    
    STHeightRule.Enum getHRule();
    
    STHeightRule xgetHRule();
    
    boolean isSetHRule();
    
    void setHRule(final STHeightRule.Enum p0);
    
    void xsetHRule(final STHeightRule p0);
    
    void unsetHRule();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHeight newInstance() {
            return (CTHeight)getTypeLoader().newInstance(CTHeight.type, null);
        }
        
        public static CTHeight newInstance(final XmlOptions options) {
            return (CTHeight)getTypeLoader().newInstance(CTHeight.type, options);
        }
        
        public static CTHeight parse(final String xmlAsString) throws XmlException {
            return (CTHeight)getTypeLoader().parse(xmlAsString, CTHeight.type, null);
        }
        
        public static CTHeight parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHeight)getTypeLoader().parse(xmlAsString, CTHeight.type, options);
        }
        
        public static CTHeight parse(final File file) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(file, CTHeight.type, null);
        }
        
        public static CTHeight parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(file, CTHeight.type, options);
        }
        
        public static CTHeight parse(final URL u) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(u, CTHeight.type, null);
        }
        
        public static CTHeight parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(u, CTHeight.type, options);
        }
        
        public static CTHeight parse(final InputStream is) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(is, CTHeight.type, null);
        }
        
        public static CTHeight parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(is, CTHeight.type, options);
        }
        
        public static CTHeight parse(final Reader r) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(r, CTHeight.type, null);
        }
        
        public static CTHeight parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHeight)getTypeLoader().parse(r, CTHeight.type, options);
        }
        
        public static CTHeight parse(final XMLStreamReader sr) throws XmlException {
            return (CTHeight)getTypeLoader().parse(sr, CTHeight.type, null);
        }
        
        public static CTHeight parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHeight)getTypeLoader().parse(sr, CTHeight.type, options);
        }
        
        public static CTHeight parse(final Node node) throws XmlException {
            return (CTHeight)getTypeLoader().parse(node, CTHeight.type, null);
        }
        
        public static CTHeight parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHeight)getTypeLoader().parse(node, CTHeight.type, options);
        }
        
        private Factory() {
        }
    }
}
