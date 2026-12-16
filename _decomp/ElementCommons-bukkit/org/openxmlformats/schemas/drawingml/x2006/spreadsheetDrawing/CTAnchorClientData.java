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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAnchorClientData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctanchorclientdata02betype");
    
    boolean getFLocksWithSheet();
    
    XmlBoolean xgetFLocksWithSheet();
    
    boolean isSetFLocksWithSheet();
    
    void setFLocksWithSheet(final boolean p0);
    
    void xsetFLocksWithSheet(final XmlBoolean p0);
    
    void unsetFLocksWithSheet();
    
    boolean getFPrintsWithSheet();
    
    XmlBoolean xgetFPrintsWithSheet();
    
    boolean isSetFPrintsWithSheet();
    
    void setFPrintsWithSheet(final boolean p0);
    
    void xsetFPrintsWithSheet(final XmlBoolean p0);
    
    void unsetFPrintsWithSheet();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAnchorClientData newInstance() {
            return (CTAnchorClientData)getTypeLoader().newInstance(CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData newInstance(final XmlOptions options) {
            return (CTAnchorClientData)getTypeLoader().newInstance(CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final String xmlAsString) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(xmlAsString, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(xmlAsString, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final File file) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(file, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(file, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final URL u) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(u, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(u, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final InputStream is) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(is, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(is, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final Reader r) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(r, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAnchorClientData)getTypeLoader().parse(r, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final XMLStreamReader sr) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(sr, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(sr, CTAnchorClientData.type, options);
        }
        
        public static CTAnchorClientData parse(final Node node) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(node, CTAnchorClientData.type, null);
        }
        
        public static CTAnchorClientData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAnchorClientData)getTypeLoader().parse(node, CTAnchorClientData.type, options);
        }
        
        private Factory() {
        }
    }
}
