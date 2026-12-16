// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface SstDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sstf81fdoctype");
    
    CTSst getSst();
    
    void setSst(final CTSst p0);
    
    CTSst addNewSst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SstDocument newInstance() {
            return (SstDocument)getTypeLoader().newInstance(SstDocument.type, null);
        }
        
        public static SstDocument newInstance(final XmlOptions options) {
            return (SstDocument)getTypeLoader().newInstance(SstDocument.type, options);
        }
        
        public static SstDocument parse(final String xmlAsString) throws XmlException {
            return (SstDocument)getTypeLoader().parse(xmlAsString, SstDocument.type, null);
        }
        
        public static SstDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SstDocument)getTypeLoader().parse(xmlAsString, SstDocument.type, options);
        }
        
        public static SstDocument parse(final File file) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(file, SstDocument.type, null);
        }
        
        public static SstDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(file, SstDocument.type, options);
        }
        
        public static SstDocument parse(final URL u) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(u, SstDocument.type, null);
        }
        
        public static SstDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(u, SstDocument.type, options);
        }
        
        public static SstDocument parse(final InputStream is) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(is, SstDocument.type, null);
        }
        
        public static SstDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(is, SstDocument.type, options);
        }
        
        public static SstDocument parse(final Reader r) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(r, SstDocument.type, null);
        }
        
        public static SstDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SstDocument)getTypeLoader().parse(r, SstDocument.type, options);
        }
        
        public static SstDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SstDocument)getTypeLoader().parse(sr, SstDocument.type, null);
        }
        
        public static SstDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SstDocument)getTypeLoader().parse(sr, SstDocument.type, options);
        }
        
        public static SstDocument parse(final Node node) throws XmlException {
            return (SstDocument)getTypeLoader().parse(node, SstDocument.type, null);
        }
        
        public static SstDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SstDocument)getTypeLoader().parse(node, SstDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
