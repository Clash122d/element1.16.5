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

public interface CTPivotFields extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpivotfields12batype");
    
    List<CTPivotField> getPivotFieldList();
    
    CTPivotField[] getPivotFieldArray();
    
    CTPivotField getPivotFieldArray(final int p0);
    
    int sizeOfPivotFieldArray();
    
    void setPivotFieldArray(final CTPivotField[] p0);
    
    void setPivotFieldArray(final int p0, final CTPivotField p1);
    
    CTPivotField insertNewPivotField(final int p0);
    
    CTPivotField addNewPivotField();
    
    void removePivotField(final int p0);
    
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
        
        public static CTPivotFields newInstance() {
            return (CTPivotFields)getTypeLoader().newInstance(CTPivotFields.type, null);
        }
        
        public static CTPivotFields newInstance(final XmlOptions options) {
            return (CTPivotFields)getTypeLoader().newInstance(CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final String xmlAsString) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(xmlAsString, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(xmlAsString, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final File file) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(file, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(file, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final URL u) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(u, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(u, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final InputStream is) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(is, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(is, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final Reader r) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(r, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotFields)getTypeLoader().parse(r, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final XMLStreamReader sr) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(sr, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(sr, CTPivotFields.type, options);
        }
        
        public static CTPivotFields parse(final Node node) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(node, CTPivotFields.type, null);
        }
        
        public static CTPivotFields parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPivotFields)getTypeLoader().parse(node, CTPivotFields.type, options);
        }
        
        private Factory() {
        }
    }
}
