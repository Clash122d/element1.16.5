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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTMap extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmap023btype");
    
    CTDataBinding getDataBinding();
    
    boolean isSetDataBinding();
    
    void setDataBinding(final CTDataBinding p0);
    
    CTDataBinding addNewDataBinding();
    
    void unsetDataBinding();
    
    long getID();
    
    XmlUnsignedInt xgetID();
    
    void setID(final long p0);
    
    void xsetID(final XmlUnsignedInt p0);
    
    String getName();
    
    XmlString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    String getRootElement();
    
    XmlString xgetRootElement();
    
    void setRootElement(final String p0);
    
    void xsetRootElement(final XmlString p0);
    
    String getSchemaID();
    
    XmlString xgetSchemaID();
    
    void setSchemaID(final String p0);
    
    void xsetSchemaID(final XmlString p0);
    
    boolean getShowImportExportValidationErrors();
    
    XmlBoolean xgetShowImportExportValidationErrors();
    
    void setShowImportExportValidationErrors(final boolean p0);
    
    void xsetShowImportExportValidationErrors(final XmlBoolean p0);
    
    boolean getAutoFit();
    
    XmlBoolean xgetAutoFit();
    
    void setAutoFit(final boolean p0);
    
    void xsetAutoFit(final XmlBoolean p0);
    
    boolean getAppend();
    
    XmlBoolean xgetAppend();
    
    void setAppend(final boolean p0);
    
    void xsetAppend(final XmlBoolean p0);
    
    boolean getPreserveSortAFLayout();
    
    XmlBoolean xgetPreserveSortAFLayout();
    
    void setPreserveSortAFLayout(final boolean p0);
    
    void xsetPreserveSortAFLayout(final XmlBoolean p0);
    
    boolean getPreserveFormat();
    
    XmlBoolean xgetPreserveFormat();
    
    void setPreserveFormat(final boolean p0);
    
    void xsetPreserveFormat(final XmlBoolean p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMap newInstance() {
            return (CTMap)getTypeLoader().newInstance(CTMap.type, null);
        }
        
        public static CTMap newInstance(final XmlOptions options) {
            return (CTMap)getTypeLoader().newInstance(CTMap.type, options);
        }
        
        public static CTMap parse(final String xmlAsString) throws XmlException {
            return (CTMap)getTypeLoader().parse(xmlAsString, CTMap.type, null);
        }
        
        public static CTMap parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMap)getTypeLoader().parse(xmlAsString, CTMap.type, options);
        }
        
        public static CTMap parse(final File file) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(file, CTMap.type, null);
        }
        
        public static CTMap parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(file, CTMap.type, options);
        }
        
        public static CTMap parse(final URL u) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(u, CTMap.type, null);
        }
        
        public static CTMap parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(u, CTMap.type, options);
        }
        
        public static CTMap parse(final InputStream is) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(is, CTMap.type, null);
        }
        
        public static CTMap parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(is, CTMap.type, options);
        }
        
        public static CTMap parse(final Reader r) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(r, CTMap.type, null);
        }
        
        public static CTMap parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMap)getTypeLoader().parse(r, CTMap.type, options);
        }
        
        public static CTMap parse(final XMLStreamReader sr) throws XmlException {
            return (CTMap)getTypeLoader().parse(sr, CTMap.type, null);
        }
        
        public static CTMap parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMap)getTypeLoader().parse(sr, CTMap.type, options);
        }
        
        public static CTMap parse(final Node node) throws XmlException {
            return (CTMap)getTypeLoader().parse(node, CTMap.type, null);
        }
        
        public static CTMap parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMap)getTypeLoader().parse(node, CTMap.type, options);
        }
        
        private Factory() {
        }
    }
}
