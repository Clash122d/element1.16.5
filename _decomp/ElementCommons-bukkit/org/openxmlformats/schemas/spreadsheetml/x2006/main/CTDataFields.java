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
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDataFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdatafields52cctype");
    
    List<CTDataField> getDataFieldList();
    
    CTDataField[] getDataFieldArray();
    
    CTDataField getDataFieldArray(final int p0);
    
    int sizeOfDataFieldArray();
    
    void setDataFieldArray(final CTDataField[] p0);
    
    void setDataFieldArray(final int p0, final CTDataField p1);
    
    CTDataField insertNewDataField(final int p0);
    
    CTDataField addNewDataField();
    
    void removeDataField(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDataFields newInstance() {
            return (CTDataFields)getTypeLoader().newInstance(CTDataFields.type, null);
        }
        
        public static CTDataFields newInstance(final XmlOptions options) {
            return (CTDataFields)getTypeLoader().newInstance(CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final String xmlAsString) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(xmlAsString, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(xmlAsString, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final File file) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(file, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(file, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final URL u) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(u, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(u, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final InputStream is) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(is, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(is, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final Reader r) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(r, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDataFields)getTypeLoader().parse(r, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(sr, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(sr, CTDataFields.type, options);
        }
        
        public static CTDataFields parse(final Node node) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(node, CTDataFields.type, null);
        }
        
        public static CTDataFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDataFields)getTypeLoader().parse(node, CTDataFields.type, options);
        }
        
        private Factory() {
        }
    }
}
