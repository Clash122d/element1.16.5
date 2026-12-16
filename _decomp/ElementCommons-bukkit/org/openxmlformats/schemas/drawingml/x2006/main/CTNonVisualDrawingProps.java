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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNonVisualDrawingProps extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualdrawingprops8fb0type");
    
    CTHyperlink getHlinkClick();
    
    boolean isSetHlinkClick();
    
    void setHlinkClick(final CTHyperlink p0);
    
    CTHyperlink addNewHlinkClick();
    
    void unsetHlinkClick();
    
    CTHyperlink getHlinkHover();
    
    boolean isSetHlinkHover();
    
    void setHlinkHover(final CTHyperlink p0);
    
    CTHyperlink addNewHlinkHover();
    
    void unsetHlinkHover();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    STDrawingElementId xgetId();
    
    void setId(final long p0);
    
    void xsetId(final STDrawingElementId p0);
    
    String getName();
    
    XmlString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    String getDescr();
    
    XmlString xgetDescr();
    
    boolean isSetDescr();
    
    void setDescr(final String p0);
    
    void xsetDescr(final XmlString p0);
    
    void unsetDescr();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    String getTitle();
    
    XmlString xgetTitle();
    
    boolean isSetTitle();
    
    void setTitle(final String p0);
    
    void xsetTitle(final XmlString p0);
    
    void unsetTitle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNonVisualDrawingProps newInstance() {
            return (CTNonVisualDrawingProps)getTypeLoader().newInstance(CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps newInstance(final XmlOptions options) {
            return (CTNonVisualDrawingProps)getTypeLoader().newInstance(CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(xmlAsString, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(xmlAsString, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final File file) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(file, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(file, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(u, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(u, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(is, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(is, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(r, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(r, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(sr, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(sr, CTNonVisualDrawingProps.type, options);
        }
        
        public static CTNonVisualDrawingProps parse(final Node node) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(node, CTNonVisualDrawingProps.type, null);
        }
        
        public static CTNonVisualDrawingProps parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingProps)getTypeLoader().parse(node, CTNonVisualDrawingProps.type, options);
        }
        
        private Factory() {
        }
    }
}
