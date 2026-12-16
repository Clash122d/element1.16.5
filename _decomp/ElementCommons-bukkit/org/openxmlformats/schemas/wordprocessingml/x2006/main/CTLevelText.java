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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLevelText extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctleveltext0621type");
    
    String getVal();
    
    STString xgetVal();
    
    boolean isSetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STString p0);
    
    void unsetVal();
    
    Object getNull();
    
    STOnOff xgetNull();
    
    boolean isSetNull();
    
    void setNull(final Object p0);
    
    void xsetNull(final STOnOff p0);
    
    void unsetNull();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLevelText newInstance() {
            return (CTLevelText)getTypeLoader().newInstance(CTLevelText.type, null);
        }
        
        public static CTLevelText newInstance(final XmlOptions options) {
            return (CTLevelText)getTypeLoader().newInstance(CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final String xmlAsString) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(xmlAsString, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(xmlAsString, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final File file) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(file, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(file, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final URL u) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(u, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(u, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final InputStream is) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(is, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(is, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final Reader r) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(r, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLevelText)getTypeLoader().parse(r, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final XMLStreamReader sr) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(sr, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(sr, CTLevelText.type, options);
        }
        
        public static CTLevelText parse(final Node node) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(node, CTLevelText.type, null);
        }
        
        public static CTLevelText parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLevelText)getTypeLoader().parse(node, CTLevelText.type, options);
        }
        
        private Factory() {
        }
    }
}
