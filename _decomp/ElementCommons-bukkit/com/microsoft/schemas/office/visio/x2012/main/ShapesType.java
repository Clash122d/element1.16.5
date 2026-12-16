// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ShapesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("shapestypef507type");
    
    List<ShapeSheetType> getShapeList();
    
    ShapeSheetType[] getShapeArray();
    
    ShapeSheetType getShapeArray(final int p0);
    
    int sizeOfShapeArray();
    
    void setShapeArray(final ShapeSheetType[] p0);
    
    void setShapeArray(final int p0, final ShapeSheetType p1);
    
    ShapeSheetType insertNewShape(final int p0);
    
    ShapeSheetType addNewShape();
    
    void removeShape(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ShapesType newInstance() {
            return (ShapesType)getTypeLoader().newInstance(ShapesType.type, null);
        }
        
        public static ShapesType newInstance(final XmlOptions options) {
            return (ShapesType)getTypeLoader().newInstance(ShapesType.type, options);
        }
        
        public static ShapesType parse(final String xmlAsString) throws XmlException {
            return (ShapesType)getTypeLoader().parse(xmlAsString, ShapesType.type, null);
        }
        
        public static ShapesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ShapesType)getTypeLoader().parse(xmlAsString, ShapesType.type, options);
        }
        
        public static ShapesType parse(final File file) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(file, ShapesType.type, null);
        }
        
        public static ShapesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(file, ShapesType.type, options);
        }
        
        public static ShapesType parse(final URL u) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(u, ShapesType.type, null);
        }
        
        public static ShapesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(u, ShapesType.type, options);
        }
        
        public static ShapesType parse(final InputStream is) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(is, ShapesType.type, null);
        }
        
        public static ShapesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(is, ShapesType.type, options);
        }
        
        public static ShapesType parse(final Reader r) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(r, ShapesType.type, null);
        }
        
        public static ShapesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ShapesType)getTypeLoader().parse(r, ShapesType.type, options);
        }
        
        public static ShapesType parse(final XMLStreamReader sr) throws XmlException {
            return (ShapesType)getTypeLoader().parse(sr, ShapesType.type, null);
        }
        
        public static ShapesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ShapesType)getTypeLoader().parse(sr, ShapesType.type, options);
        }
        
        public static ShapesType parse(final Node node) throws XmlException {
            return (ShapesType)getTypeLoader().parse(node, ShapesType.type, null);
        }
        
        public static ShapesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ShapesType)getTypeLoader().parse(node, ShapesType.type, options);
        }
        
        private Factory() {
        }
    }
}
