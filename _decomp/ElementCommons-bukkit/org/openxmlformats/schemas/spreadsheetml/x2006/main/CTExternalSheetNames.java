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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalSheetNames extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternalsheetnames7eddtype");
    
    List<CTExternalSheetName> getSheetNameList();
    
    CTExternalSheetName[] getSheetNameArray();
    
    CTExternalSheetName getSheetNameArray(final int p0);
    
    int sizeOfSheetNameArray();
    
    void setSheetNameArray(final CTExternalSheetName[] p0);
    
    void setSheetNameArray(final int p0, final CTExternalSheetName p1);
    
    CTExternalSheetName insertNewSheetName(final int p0);
    
    CTExternalSheetName addNewSheetName();
    
    void removeSheetName(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalSheetNames newInstance() {
            return (CTExternalSheetNames)getTypeLoader().newInstance(CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames newInstance(final XmlOptions options) {
            return (CTExternalSheetNames)getTypeLoader().newInstance(CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final String xmlAsString) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(xmlAsString, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(xmlAsString, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final File file) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(file, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(file, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final URL u) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(u, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(u, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(is, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(is, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final Reader r) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(r, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalSheetNames)getTypeLoader().parse(r, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(sr, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(sr, CTExternalSheetNames.type, options);
        }
        
        public static CTExternalSheetNames parse(final Node node) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(node, CTExternalSheetNames.type, null);
        }
        
        public static CTExternalSheetNames parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalSheetNames)getTypeLoader().parse(node, CTExternalSheetNames.type, options);
        }
        
        private Factory() {
        }
    }
}
