// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office;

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

public interface ShapelayoutDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("shapelayoutebb0doctype");
    
    CTShapeLayout getShapelayout();
    
    void setShapelayout(final CTShapeLayout p0);
    
    CTShapeLayout addNewShapelayout();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ShapelayoutDocument newInstance() {
            return (ShapelayoutDocument)getTypeLoader().newInstance(ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument newInstance(final XmlOptions options) {
            return (ShapelayoutDocument)getTypeLoader().newInstance(ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final String xmlAsString) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(xmlAsString, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(xmlAsString, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final File file) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(file, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(file, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final URL u) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(u, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(u, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final InputStream is) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(is, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(is, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final Reader r) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(r, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ShapelayoutDocument)getTypeLoader().parse(r, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(sr, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(sr, ShapelayoutDocument.type, options);
        }
        
        public static ShapelayoutDocument parse(final Node node) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(node, ShapelayoutDocument.type, null);
        }
        
        public static ShapelayoutDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ShapelayoutDocument)getTypeLoader().parse(node, ShapelayoutDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
