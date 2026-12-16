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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalSheetName extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternalsheetnamefcdetype");
    
    String getVal();
    
    STXstring xgetVal();
    
    boolean isSetVal();
    
    void setVal(final String p0);
    
    void xsetVal(final STXstring p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalSheetName newInstance() {
            return (CTExternalSheetName)getTypeLoader().newInstance(CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName newInstance(final XmlOptions options) {
            return (CTExternalSheetName)getTypeLoader().newInstance(CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final String xmlAsString) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(xmlAsString, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(xmlAsString, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final File file) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(file, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(file, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final URL u) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(u, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(u, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(is, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(is, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final Reader r) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(r, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetName)getTypeLoader().parse(r, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(sr, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(sr, CTExternalSheetName.type, options);
        }
        
        public static CTExternalSheetName parse(final Node node) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(node, CTExternalSheetName.type, null);
        }
        
        public static CTExternalSheetName parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalSheetName)getTypeLoader().parse(node, CTExternalSheetName.type, options);
        }
        
        private Factory() {
        }
    }
}
