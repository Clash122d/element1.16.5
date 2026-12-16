// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPicture extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpicturee028type");
    
    CTPictureNonVisual getNvPicPr();
    
    void setNvPicPr(final CTPictureNonVisual p0);
    
    CTPictureNonVisual addNewNvPicPr();
    
    CTBlipFillProperties getBlipFill();
    
    void setBlipFill(final CTBlipFillProperties p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    CTShapeProperties getSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    CTShapeStyle getStyle();
    
    boolean isSetStyle();
    
    void setStyle(final CTShapeStyle p0);
    
    CTShapeStyle addNewStyle();
    
    void unsetStyle();
    
    String getMacro();
    
    XmlString xgetMacro();
    
    boolean isSetMacro();
    
    void setMacro(final String p0);
    
    void xsetMacro(final XmlString p0);
    
    void unsetMacro();
    
    boolean getFPublished();
    
    XmlBoolean xgetFPublished();
    
    boolean isSetFPublished();
    
    void setFPublished(final boolean p0);
    
    void xsetFPublished(final XmlBoolean p0);
    
    void unsetFPublished();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPicture newInstance() {
            return (CTPicture)getTypeLoader().newInstance(CTPicture.type, null);
        }
        
        public static CTPicture newInstance(final XmlOptions options) {
            return (CTPicture)getTypeLoader().newInstance(CTPicture.type, options);
        }
        
        public static CTPicture parse(final String xmlAsString) throws XmlException {
            return (CTPicture)getTypeLoader().parse(xmlAsString, CTPicture.type, null);
        }
        
        public static CTPicture parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPicture)getTypeLoader().parse(xmlAsString, CTPicture.type, options);
        }
        
        public static CTPicture parse(final File file) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(file, CTPicture.type, null);
        }
        
        public static CTPicture parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(file, CTPicture.type, options);
        }
        
        public static CTPicture parse(final URL u) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(u, CTPicture.type, null);
        }
        
        public static CTPicture parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(u, CTPicture.type, options);
        }
        
        public static CTPicture parse(final InputStream is) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(is, CTPicture.type, null);
        }
        
        public static CTPicture parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(is, CTPicture.type, options);
        }
        
        public static CTPicture parse(final Reader r) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(r, CTPicture.type, null);
        }
        
        public static CTPicture parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPicture)getTypeLoader().parse(r, CTPicture.type, options);
        }
        
        public static CTPicture parse(final XMLStreamReader sr) throws XmlException {
            return (CTPicture)getTypeLoader().parse(sr, CTPicture.type, null);
        }
        
        public static CTPicture parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPicture)getTypeLoader().parse(sr, CTPicture.type, options);
        }
        
        public static CTPicture parse(final Node node) throws XmlException {
            return (CTPicture)getTypeLoader().parse(node, CTPicture.type, null);
        }
        
        public static CTPicture parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPicture)getTypeLoader().parse(node, CTPicture.type, options);
        }
        
        private Factory() {
        }
    }
}
