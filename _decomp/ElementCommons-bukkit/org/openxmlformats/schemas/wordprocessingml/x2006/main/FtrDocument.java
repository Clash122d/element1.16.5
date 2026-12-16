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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface FtrDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ftre182doctype");
    
    CTHdrFtr getFtr();
    
    void setFtr(final CTHdrFtr p0);
    
    CTHdrFtr addNewFtr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static FtrDocument newInstance() {
            return (FtrDocument)getTypeLoader().newInstance(FtrDocument.type, null);
        }
        
        public static FtrDocument newInstance(final XmlOptions options) {
            return (FtrDocument)getTypeLoader().newInstance(FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final String xmlAsString) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(xmlAsString, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(xmlAsString, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final File file) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(file, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(file, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final URL u) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(u, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(u, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final InputStream is) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(is, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(is, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final Reader r) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(r, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (FtrDocument)getTypeLoader().parse(r, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final XMLStreamReader sr) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(sr, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(sr, FtrDocument.type, options);
        }
        
        public static FtrDocument parse(final Node node) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(node, FtrDocument.type, null);
        }
        
        public static FtrDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (FtrDocument)getTypeLoader().parse(node, FtrDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
