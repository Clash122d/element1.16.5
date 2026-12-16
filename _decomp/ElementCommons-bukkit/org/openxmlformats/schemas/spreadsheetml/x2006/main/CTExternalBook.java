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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalBook extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternalbookc89dtype");
    
    CTExternalSheetNames getSheetNames();
    
    boolean isSetSheetNames();
    
    void setSheetNames(final CTExternalSheetNames p0);
    
    CTExternalSheetNames addNewSheetNames();
    
    void unsetSheetNames();
    
    CTExternalDefinedNames getDefinedNames();
    
    boolean isSetDefinedNames();
    
    void setDefinedNames(final CTExternalDefinedNames p0);
    
    CTExternalDefinedNames addNewDefinedNames();
    
    void unsetDefinedNames();
    
    CTExternalSheetDataSet getSheetDataSet();
    
    boolean isSetSheetDataSet();
    
    void setSheetDataSet(final CTExternalSheetDataSet p0);
    
    CTExternalSheetDataSet addNewSheetDataSet();
    
    void unsetSheetDataSet();
    
    String getId();
    
    STRelationshipId xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalBook newInstance() {
            return (CTExternalBook)getTypeLoader().newInstance(CTExternalBook.type, null);
        }
        
        public static CTExternalBook newInstance(final XmlOptions options) {
            return (CTExternalBook)getTypeLoader().newInstance(CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final String xmlAsString) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(xmlAsString, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(xmlAsString, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final File file) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(file, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(file, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final URL u) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(u, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(u, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(is, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(is, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final Reader r) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(r, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalBook)getTypeLoader().parse(r, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(sr, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(sr, CTExternalBook.type, options);
        }
        
        public static CTExternalBook parse(final Node node) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(node, CTExternalBook.type, null);
        }
        
        public static CTExternalBook parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalBook)getTypeLoader().parse(node, CTExternalBook.type, options);
        }
        
        private Factory() {
        }
    }
}
