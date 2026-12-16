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

public interface CTShapeStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshapestyle81ebtype");
    
    CTStyleMatrixReference getLnRef();
    
    void setLnRef(final CTStyleMatrixReference p0);
    
    CTStyleMatrixReference addNewLnRef();
    
    CTStyleMatrixReference getFillRef();
    
    void setFillRef(final CTStyleMatrixReference p0);
    
    CTStyleMatrixReference addNewFillRef();
    
    CTStyleMatrixReference getEffectRef();
    
    void setEffectRef(final CTStyleMatrixReference p0);
    
    CTStyleMatrixReference addNewEffectRef();
    
    CTFontReference getFontRef();
    
    void setFontRef(final CTFontReference p0);
    
    CTFontReference addNewFontRef();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShapeStyle newInstance() {
            return (CTShapeStyle)getTypeLoader().newInstance(CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle newInstance(final XmlOptions options) {
            return (CTShapeStyle)getTypeLoader().newInstance(CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final String xmlAsString) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(xmlAsString, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(xmlAsString, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final File file) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(file, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(file, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final URL u) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(u, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(u, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(is, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(is, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final Reader r) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(r, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeStyle)getTypeLoader().parse(r, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(sr, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(sr, CTShapeStyle.type, options);
        }
        
        public static CTShapeStyle parse(final Node node) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(node, CTShapeStyle.type, null);
        }
        
        public static CTShapeStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShapeStyle)getTypeLoader().parse(node, CTShapeStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
