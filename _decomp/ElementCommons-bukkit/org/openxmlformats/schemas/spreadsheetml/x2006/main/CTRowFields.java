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

public interface CTRowFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrowfields0312type");
    
    List<CTField> getFieldList();
    
    CTField[] getFieldArray();
    
    CTField getFieldArray(final int p0);
    
    int sizeOfFieldArray();
    
    void setFieldArray(final CTField[] p0);
    
    void setFieldArray(final int p0, final CTField p1);
    
    CTField insertNewField(final int p0);
    
    CTField addNewField();
    
    void removeField(final int p0);
    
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
        
        public static CTRowFields newInstance() {
            return (CTRowFields)getTypeLoader().newInstance(CTRowFields.type, null);
        }
        
        public static CTRowFields newInstance(final XmlOptions options) {
            return (CTRowFields)getTypeLoader().newInstance(CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final String xmlAsString) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(xmlAsString, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(xmlAsString, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final File file) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(file, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(file, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final URL u) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(u, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(u, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final InputStream is) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(is, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(is, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final Reader r) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(r, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRowFields)getTypeLoader().parse(r, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(sr, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(sr, CTRowFields.type, options);
        }
        
        public static CTRowFields parse(final Node node) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(node, CTRowFields.type, null);
        }
        
        public static CTRowFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRowFields)getTypeLoader().parse(node, CTRowFields.type, options);
        }
        
        private Factory() {
        }
    }
}
