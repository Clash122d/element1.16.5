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

public interface CTSheetDimension extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetdimensiond310type");
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetDimension newInstance() {
            return (CTSheetDimension)getTypeLoader().newInstance(CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension newInstance(final XmlOptions options) {
            return (CTSheetDimension)getTypeLoader().newInstance(CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final String xmlAsString) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(xmlAsString, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(xmlAsString, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final File file) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(file, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(file, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final URL u) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(u, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(u, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(is, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(is, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final Reader r) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(r, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetDimension)getTypeLoader().parse(r, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(sr, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(sr, CTSheetDimension.type, options);
        }
        
        public static CTSheetDimension parse(final Node node) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(node, CTSheetDimension.type, null);
        }
        
        public static CTSheetDimension parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetDimension)getTypeLoader().parse(node, CTSheetDimension.type, options);
        }
        
        private Factory() {
        }
    }
}
