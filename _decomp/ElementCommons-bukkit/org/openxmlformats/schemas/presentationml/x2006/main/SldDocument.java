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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SldDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sld1b98doctype");
    
    CTSlide getSld();
    
    void setSld(final CTSlide p0);
    
    CTSlide addNewSld();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SldDocument newInstance() {
            return (SldDocument)getTypeLoader().newInstance(SldDocument.type, null);
        }
        
        public static SldDocument newInstance(final XmlOptions options) {
            return (SldDocument)getTypeLoader().newInstance(SldDocument.type, options);
        }
        
        public static SldDocument parse(final String xmlAsString) throws XmlException {
            return (SldDocument)getTypeLoader().parse(xmlAsString, SldDocument.type, null);
        }
        
        public static SldDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SldDocument)getTypeLoader().parse(xmlAsString, SldDocument.type, options);
        }
        
        public static SldDocument parse(final File file) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(file, SldDocument.type, null);
        }
        
        public static SldDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(file, SldDocument.type, options);
        }
        
        public static SldDocument parse(final URL u) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(u, SldDocument.type, null);
        }
        
        public static SldDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(u, SldDocument.type, options);
        }
        
        public static SldDocument parse(final InputStream is) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(is, SldDocument.type, null);
        }
        
        public static SldDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(is, SldDocument.type, options);
        }
        
        public static SldDocument parse(final Reader r) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(r, SldDocument.type, null);
        }
        
        public static SldDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SldDocument)getTypeLoader().parse(r, SldDocument.type, options);
        }
        
        public static SldDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SldDocument)getTypeLoader().parse(sr, SldDocument.type, null);
        }
        
        public static SldDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SldDocument)getTypeLoader().parse(sr, SldDocument.type, options);
        }
        
        public static SldDocument parse(final Node node) throws XmlException {
            return (SldDocument)getTypeLoader().parse(node, SldDocument.type, null);
        }
        
        public static SldDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SldDocument)getTypeLoader().parse(node, SldDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
