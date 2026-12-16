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

public interface CTTextLineBreak extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextlinebreak932ftype");
    
    CTTextCharacterProperties getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTTextCharacterProperties p0);
    
    CTTextCharacterProperties addNewRPr();
    
    void unsetRPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextLineBreak newInstance() {
            return (CTTextLineBreak)getTypeLoader().newInstance(CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak newInstance(final XmlOptions options) {
            return (CTTextLineBreak)getTypeLoader().newInstance(CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final String xmlAsString) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(xmlAsString, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(xmlAsString, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final File file) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(file, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(file, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final URL u) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(u, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(u, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final InputStream is) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(is, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(is, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final Reader r) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(r, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextLineBreak)getTypeLoader().parse(r, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(sr, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(sr, CTTextLineBreak.type, options);
        }
        
        public static CTTextLineBreak parse(final Node node) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(node, CTTextLineBreak.type, null);
        }
        
        public static CTTextLineBreak parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextLineBreak)getTypeLoader().parse(node, CTTextLineBreak.type, options);
        }
        
        private Factory() {
        }
    }
}
