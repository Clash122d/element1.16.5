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
import org.apache.xmlbeans.XmlBoolean;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDataValidations extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdatavalidationse46ftype");
    
    List<CTDataValidation> getDataValidationList();
    
    CTDataValidation[] getDataValidationArray();
    
    CTDataValidation getDataValidationArray(final int p0);
    
    int sizeOfDataValidationArray();
    
    void setDataValidationArray(final CTDataValidation[] p0);
    
    void setDataValidationArray(final int p0, final CTDataValidation p1);
    
    CTDataValidation insertNewDataValidation(final int p0);
    
    CTDataValidation addNewDataValidation();
    
    void removeDataValidation(final int p0);
    
    boolean getDisablePrompts();
    
    XmlBoolean xgetDisablePrompts();
    
    boolean isSetDisablePrompts();
    
    void setDisablePrompts(final boolean p0);
    
    void xsetDisablePrompts(final XmlBoolean p0);
    
    void unsetDisablePrompts();
    
    long getXWindow();
    
    XmlUnsignedInt xgetXWindow();
    
    boolean isSetXWindow();
    
    void setXWindow(final long p0);
    
    void xsetXWindow(final XmlUnsignedInt p0);
    
    void unsetXWindow();
    
    long getYWindow();
    
    XmlUnsignedInt xgetYWindow();
    
    boolean isSetYWindow();
    
    void setYWindow(final long p0);
    
    void xsetYWindow(final XmlUnsignedInt p0);
    
    void unsetYWindow();
    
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
        
        public static CTDataValidations newInstance() {
            return (CTDataValidations)getTypeLoader().newInstance(CTDataValidations.type, null);
        }
        
        public static CTDataValidations newInstance(final XmlOptions options) {
            return (CTDataValidations)getTypeLoader().newInstance(CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final String xmlAsString) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(xmlAsString, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(xmlAsString, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final File file) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(file, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(file, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final URL u) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(u, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(u, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final InputStream is) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(is, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(is, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final Reader r) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(r, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidations)getTypeLoader().parse(r, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final XMLStreamReader sr) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(sr, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(sr, CTDataValidations.type, options);
        }
        
        public static CTDataValidations parse(final Node node) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(node, CTDataValidations.type, null);
        }
        
        public static CTDataValidations parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDataValidations)getTypeLoader().parse(node, CTDataValidations.type, options);
        }
        
        private Factory() {
        }
    }
}
