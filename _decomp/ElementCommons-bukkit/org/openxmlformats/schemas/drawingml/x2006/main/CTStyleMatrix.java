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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStyleMatrix extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstylematrix1903type");
    
    CTFillStyleList getFillStyleLst();
    
    void setFillStyleLst(final CTFillStyleList p0);
    
    CTFillStyleList addNewFillStyleLst();
    
    CTLineStyleList getLnStyleLst();
    
    void setLnStyleLst(final CTLineStyleList p0);
    
    CTLineStyleList addNewLnStyleLst();
    
    CTEffectStyleList getEffectStyleLst();
    
    void setEffectStyleLst(final CTEffectStyleList p0);
    
    CTEffectStyleList addNewEffectStyleLst();
    
    CTBackgroundFillStyleList getBgFillStyleLst();
    
    void setBgFillStyleLst(final CTBackgroundFillStyleList p0);
    
    CTBackgroundFillStyleList addNewBgFillStyleLst();
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTStyleMatrix newInstance() {
            return (CTStyleMatrix)getTypeLoader().newInstance(CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix newInstance(final XmlOptions options) {
            return (CTStyleMatrix)getTypeLoader().newInstance(CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final String xmlAsString) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(xmlAsString, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(xmlAsString, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final File file) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(file, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(file, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final URL u) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(u, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(u, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final InputStream is) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(is, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(is, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final Reader r) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(r, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStyleMatrix)getTypeLoader().parse(r, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final XMLStreamReader sr) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(sr, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(sr, CTStyleMatrix.type, options);
        }
        
        public static CTStyleMatrix parse(final Node node) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(node, CTStyleMatrix.type, null);
        }
        
        public static CTStyleMatrix parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStyleMatrix)getTypeLoader().parse(node, CTStyleMatrix.type, options);
        }
        
        private Factory() {
        }
    }
}
