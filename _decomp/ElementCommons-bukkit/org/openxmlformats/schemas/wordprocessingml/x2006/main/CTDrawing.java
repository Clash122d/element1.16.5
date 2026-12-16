// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTInline;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTAnchor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDrawing extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdrawing8d34type");
    
    List<CTAnchor> getAnchorList();
    
    CTAnchor[] getAnchorArray();
    
    CTAnchor getAnchorArray(final int p0);
    
    int sizeOfAnchorArray();
    
    void setAnchorArray(final CTAnchor[] p0);
    
    void setAnchorArray(final int p0, final CTAnchor p1);
    
    CTAnchor insertNewAnchor(final int p0);
    
    CTAnchor addNewAnchor();
    
    void removeAnchor(final int p0);
    
    List<CTInline> getInlineList();
    
    CTInline[] getInlineArray();
    
    CTInline getInlineArray(final int p0);
    
    int sizeOfInlineArray();
    
    void setInlineArray(final CTInline[] p0);
    
    void setInlineArray(final int p0, final CTInline p1);
    
    CTInline insertNewInline(final int p0);
    
    CTInline addNewInline();
    
    void removeInline(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDrawing newInstance() {
            return (CTDrawing)getTypeLoader().newInstance(CTDrawing.type, null);
        }
        
        public static CTDrawing newInstance(final XmlOptions options) {
            return (CTDrawing)getTypeLoader().newInstance(CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final String xmlAsString) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(xmlAsString, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(xmlAsString, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final File file) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(file, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(file, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final URL u) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(u, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(u, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final InputStream is) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(is, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(is, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final Reader r) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(r, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDrawing)getTypeLoader().parse(r, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final XMLStreamReader sr) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(sr, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(sr, CTDrawing.type, options);
        }
        
        public static CTDrawing parse(final Node node) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(node, CTDrawing.type, null);
        }
        
        public static CTDrawing parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDrawing)getTypeLoader().parse(node, CTDrawing.type, options);
        }
        
        private Factory() {
        }
    }
}
