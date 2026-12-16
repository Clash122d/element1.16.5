// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGroupDrawingShapeProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGroupShapeNonVisual extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroupshapenonvisual3e44type");
    
    CTNonVisualDrawingProps getCNvPr();
    
    void setCNvPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewCNvPr();
    
    CTNonVisualGroupDrawingShapeProps getCNvGrpSpPr();
    
    void setCNvGrpSpPr(final CTNonVisualGroupDrawingShapeProps p0);
    
    CTNonVisualGroupDrawingShapeProps addNewCNvGrpSpPr();
    
    CTApplicationNonVisualDrawingProps getNvPr();
    
    void setNvPr(final CTApplicationNonVisualDrawingProps p0);
    
    CTApplicationNonVisualDrawingProps addNewNvPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGroupShapeNonVisual newInstance() {
            return (CTGroupShapeNonVisual)getTypeLoader().newInstance(CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual newInstance(final XmlOptions options) {
            return (CTGroupShapeNonVisual)getTypeLoader().newInstance(CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final String xmlAsString) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(xmlAsString, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(xmlAsString, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final File file) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(file, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(file, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final URL u) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(u, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(u, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final InputStream is) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(is, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(is, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final Reader r) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(r, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(r, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(sr, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(sr, CTGroupShapeNonVisual.type, options);
        }
        
        public static CTGroupShapeNonVisual parse(final Node node) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(node, CTGroupShapeNonVisual.type, null);
        }
        
        public static CTGroupShapeNonVisual parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroupShapeNonVisual)getTypeLoader().parse(node, CTGroupShapeNonVisual.type, options);
        }
        
        private Factory() {
        }
    }
}
