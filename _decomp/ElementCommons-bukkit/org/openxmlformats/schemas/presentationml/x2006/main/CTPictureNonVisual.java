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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualPictureProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPictureNonVisual extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpicturenonvisualb236type");
    
    CTNonVisualDrawingProps getCNvPr();
    
    void setCNvPr(final CTNonVisualDrawingProps p0);
    
    CTNonVisualDrawingProps addNewCNvPr();
    
    CTNonVisualPictureProperties getCNvPicPr();
    
    void setCNvPicPr(final CTNonVisualPictureProperties p0);
    
    CTNonVisualPictureProperties addNewCNvPicPr();
    
    CTApplicationNonVisualDrawingProps getNvPr();
    
    void setNvPr(final CTApplicationNonVisualDrawingProps p0);
    
    CTApplicationNonVisualDrawingProps addNewNvPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPictureNonVisual newInstance() {
            return (CTPictureNonVisual)getTypeLoader().newInstance(CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual newInstance(final XmlOptions options) {
            return (CTPictureNonVisual)getTypeLoader().newInstance(CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final String xmlAsString) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(xmlAsString, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(xmlAsString, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final File file) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(file, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(file, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final URL u) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(u, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(u, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final InputStream is) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(is, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(is, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final Reader r) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(r, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureNonVisual)getTypeLoader().parse(r, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final XMLStreamReader sr) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(sr, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(sr, CTPictureNonVisual.type, options);
        }
        
        public static CTPictureNonVisual parse(final Node node) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(node, CTPictureNonVisual.type, null);
        }
        
        public static CTPictureNonVisual parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPictureNonVisual)getTypeLoader().parse(node, CTPictureNonVisual.type, options);
        }
        
        private Factory() {
        }
    }
}
