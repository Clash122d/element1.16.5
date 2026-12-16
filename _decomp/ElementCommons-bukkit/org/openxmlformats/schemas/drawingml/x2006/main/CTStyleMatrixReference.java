// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStyleMatrixReference extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstylematrixreference6ef4type");
    
    CTScRgbColor getScrgbClr();
    
    boolean isSetScrgbClr();
    
    void setScrgbClr(final CTScRgbColor p0);
    
    CTScRgbColor addNewScrgbClr();
    
    void unsetScrgbClr();
    
    CTSRgbColor getSrgbClr();
    
    boolean isSetSrgbClr();
    
    void setSrgbClr(final CTSRgbColor p0);
    
    CTSRgbColor addNewSrgbClr();
    
    void unsetSrgbClr();
    
    CTHslColor getHslClr();
    
    boolean isSetHslClr();
    
    void setHslClr(final CTHslColor p0);
    
    CTHslColor addNewHslClr();
    
    void unsetHslClr();
    
    CTSystemColor getSysClr();
    
    boolean isSetSysClr();
    
    void setSysClr(final CTSystemColor p0);
    
    CTSystemColor addNewSysClr();
    
    void unsetSysClr();
    
    CTSchemeColor getSchemeClr();
    
    boolean isSetSchemeClr();
    
    void setSchemeClr(final CTSchemeColor p0);
    
    CTSchemeColor addNewSchemeClr();
    
    void unsetSchemeClr();
    
    CTPresetColor getPrstClr();
    
    boolean isSetPrstClr();
    
    void setPrstClr(final CTPresetColor p0);
    
    CTPresetColor addNewPrstClr();
    
    void unsetPrstClr();
    
    long getIdx();
    
    STStyleMatrixColumnIndex xgetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final STStyleMatrixColumnIndex p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStyleMatrixReference newInstance() {
            return (CTStyleMatrixReference)getTypeLoader().newInstance(CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference newInstance(final XmlOptions options) {
            return (CTStyleMatrixReference)getTypeLoader().newInstance(CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final String xmlAsString) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(xmlAsString, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(xmlAsString, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final File file) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(file, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(file, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final URL u) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(u, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(u, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final InputStream is) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(is, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(is, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final Reader r) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(r, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrixReference)getTypeLoader().parse(r, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final XMLStreamReader sr) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(sr, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(sr, CTStyleMatrixReference.type, options);
        }
        
        public static CTStyleMatrixReference parse(final Node node) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(node, CTStyleMatrixReference.type, null);
        }
        
        public static CTStyleMatrixReference parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStyleMatrixReference)getTypeLoader().parse(node, CTStyleMatrixReference.type, options);
        }
        
        private Factory() {
        }
    }
}
