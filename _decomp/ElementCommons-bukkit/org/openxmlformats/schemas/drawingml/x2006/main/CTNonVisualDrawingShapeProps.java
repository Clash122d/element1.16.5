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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNonVisualDrawingShapeProps extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnonvisualdrawingshapepropsf17btype");
    
    CTShapeLocking getSpLocks();
    
    boolean isSetSpLocks();
    
    void setSpLocks(final CTShapeLocking p0);
    
    CTShapeLocking addNewSpLocks();
    
    void unsetSpLocks();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getTxBox();
    
    XmlBoolean xgetTxBox();
    
    boolean isSetTxBox();
    
    void setTxBox(final boolean p0);
    
    void xsetTxBox(final XmlBoolean p0);
    
    void unsetTxBox();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNonVisualDrawingShapeProps newInstance() {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().newInstance(CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps newInstance(final XmlOptions options) {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().newInstance(CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final String xmlAsString) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(xmlAsString, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(xmlAsString, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final File file) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(file, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(file, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final URL u) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(u, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(u, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final InputStream is) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(is, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(is, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final Reader r) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(r, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(r, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final XMLStreamReader sr) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(sr, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(sr, CTNonVisualDrawingShapeProps.type, options);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final Node node) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(node, CTNonVisualDrawingShapeProps.type, null);
        }
        
        public static CTNonVisualDrawingShapeProps parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNonVisualDrawingShapeProps)getTypeLoader().parse(node, CTNonVisualDrawingShapeProps.type, options);
        }
        
        private Factory() {
        }
    }
}
