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

public interface CTPageFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagefields1db1type");
    
    List<CTPageField> getPageFieldList();
    
    CTPageField[] getPageFieldArray();
    
    CTPageField getPageFieldArray(final int p0);
    
    int sizeOfPageFieldArray();
    
    void setPageFieldArray(final CTPageField[] p0);
    
    void setPageFieldArray(final int p0, final CTPageField p1);
    
    CTPageField insertNewPageField(final int p0);
    
    CTPageField addNewPageField();
    
    void removePageField(final int p0);
    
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
        
        public static CTPageFields newInstance() {
            return (CTPageFields)getTypeLoader().newInstance(CTPageFields.type, null);
        }
        
        public static CTPageFields newInstance(final XmlOptions options) {
            return (CTPageFields)getTypeLoader().newInstance(CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final String xmlAsString) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(xmlAsString, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(xmlAsString, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final File file) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(file, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(file, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final URL u) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(u, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(u, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final InputStream is) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(is, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(is, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final Reader r) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(r, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageFields)getTypeLoader().parse(r, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(sr, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(sr, CTPageFields.type, options);
        }
        
        public static CTPageFields parse(final Node node) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(node, CTPageFields.type, null);
        }
        
        public static CTPageFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageFields)getTypeLoader().parse(node, CTPageFields.type, options);
        }
        
        private Factory() {
        }
    }
}
