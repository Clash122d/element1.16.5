// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.picture;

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

public interface PicDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pic8010doctype");
    
    CTPicture getPic();
    
    void setPic(final CTPicture p0);
    
    CTPicture addNewPic();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PicDocument newInstance() {
            return (PicDocument)getTypeLoader().newInstance(PicDocument.type, null);
        }
        
        public static PicDocument newInstance(final XmlOptions options) {
            return (PicDocument)getTypeLoader().newInstance(PicDocument.type, options);
        }
        
        public static PicDocument parse(final String xmlAsString) throws XmlException {
            return (PicDocument)getTypeLoader().parse(xmlAsString, PicDocument.type, null);
        }
        
        public static PicDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PicDocument)getTypeLoader().parse(xmlAsString, PicDocument.type, options);
        }
        
        public static PicDocument parse(final File file) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(file, PicDocument.type, null);
        }
        
        public static PicDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(file, PicDocument.type, options);
        }
        
        public static PicDocument parse(final URL u) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(u, PicDocument.type, null);
        }
        
        public static PicDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(u, PicDocument.type, options);
        }
        
        public static PicDocument parse(final InputStream is) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(is, PicDocument.type, null);
        }
        
        public static PicDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(is, PicDocument.type, options);
        }
        
        public static PicDocument parse(final Reader r) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(r, PicDocument.type, null);
        }
        
        public static PicDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PicDocument)getTypeLoader().parse(r, PicDocument.type, options);
        }
        
        public static PicDocument parse(final XMLStreamReader sr) throws XmlException {
            return (PicDocument)getTypeLoader().parse(sr, PicDocument.type, null);
        }
        
        public static PicDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PicDocument)getTypeLoader().parse(sr, PicDocument.type, options);
        }
        
        public static PicDocument parse(final Node node) throws XmlException {
            return (PicDocument)getTypeLoader().parse(node, PicDocument.type, null);
        }
        
        public static PicDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (PicDocument)getTypeLoader().parse(node, PicDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
