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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRegularTextRun extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctregulartextrun7e3dtype");
    
    CTTextCharacterProperties getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTTextCharacterProperties p0);
    
    CTTextCharacterProperties addNewRPr();
    
    void unsetRPr();
    
    String getT();
    
    XmlString xgetT();
    
    void setT(final String p0);
    
    void xsetT(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRegularTextRun newInstance() {
            return (CTRegularTextRun)getTypeLoader().newInstance(CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun newInstance(final XmlOptions options) {
            return (CTRegularTextRun)getTypeLoader().newInstance(CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final String xmlAsString) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(xmlAsString, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(xmlAsString, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final File file) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(file, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(file, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final URL u) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(u, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(u, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final InputStream is) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(is, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(is, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final Reader r) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(r, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRegularTextRun)getTypeLoader().parse(r, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final XMLStreamReader sr) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(sr, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(sr, CTRegularTextRun.type, options);
        }
        
        public static CTRegularTextRun parse(final Node node) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(node, CTRegularTextRun.type, null);
        }
        
        public static CTRegularTextRun parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRegularTextRun)getTypeLoader().parse(node, CTRegularTextRun.type, options);
        }
        
        private Factory() {
        }
    }
}
