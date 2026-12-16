// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface MastersDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("masters0341doctype");
    
    MastersType getMasters();
    
    void setMasters(final MastersType p0);
    
    MastersType addNewMasters();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MastersDocument newInstance() {
            return (MastersDocument)getTypeLoader().newInstance(MastersDocument.type, null);
        }
        
        public static MastersDocument newInstance(final XmlOptions options) {
            return (MastersDocument)getTypeLoader().newInstance(MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final String xmlAsString) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(xmlAsString, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(xmlAsString, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final File file) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(file, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(file, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final URL u) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(u, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(u, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final InputStream is) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(is, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(is, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final Reader r) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(r, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MastersDocument)getTypeLoader().parse(r, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final XMLStreamReader sr) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(sr, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(sr, MastersDocument.type, options);
        }
        
        public static MastersDocument parse(final Node node) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(node, MastersDocument.type, null);
        }
        
        public static MastersDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (MastersDocument)getTypeLoader().parse(node, MastersDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
