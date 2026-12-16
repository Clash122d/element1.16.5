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

public interface CTColFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolfields9ab8type");
    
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
        
        public static CTColFields newInstance() {
            return (CTColFields)getTypeLoader().newInstance(CTColFields.type, null);
        }
        
        public static CTColFields newInstance(final XmlOptions options) {
            return (CTColFields)getTypeLoader().newInstance(CTColFields.type, options);
        }
        
        public static CTColFields parse(final String xmlAsString) throws XmlException {
            return (CTColFields)getTypeLoader().parse(xmlAsString, CTColFields.type, null);
        }
        
        public static CTColFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColFields)getTypeLoader().parse(xmlAsString, CTColFields.type, options);
        }
        
        public static CTColFields parse(final File file) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(file, CTColFields.type, null);
        }
        
        public static CTColFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(file, CTColFields.type, options);
        }
        
        public static CTColFields parse(final URL u) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(u, CTColFields.type, null);
        }
        
        public static CTColFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(u, CTColFields.type, options);
        }
        
        public static CTColFields parse(final InputStream is) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(is, CTColFields.type, null);
        }
        
        public static CTColFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(is, CTColFields.type, options);
        }
        
        public static CTColFields parse(final Reader r) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(r, CTColFields.type, null);
        }
        
        public static CTColFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColFields)getTypeLoader().parse(r, CTColFields.type, options);
        }
        
        public static CTColFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTColFields)getTypeLoader().parse(sr, CTColFields.type, null);
        }
        
        public static CTColFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColFields)getTypeLoader().parse(sr, CTColFields.type, options);
        }
        
        public static CTColFields parse(final Node node) throws XmlException {
            return (CTColFields)getTypeLoader().parse(node, CTColFields.type, null);
        }
        
        public static CTColFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColFields)getTypeLoader().parse(node, CTColFields.type, options);
        }
        
        private Factory() {
        }
    }
}
