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

public interface CTGroupTransform2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgrouptransform2d411atype");
    
    CTPoint2D getOff();
    
    boolean isSetOff();
    
    void setOff(final CTPoint2D p0);
    
    CTPoint2D addNewOff();
    
    void unsetOff();
    
    CTPositiveSize2D getExt();
    
    boolean isSetExt();
    
    void setExt(final CTPositiveSize2D p0);
    
    CTPositiveSize2D addNewExt();
    
    void unsetExt();
    
    CTPoint2D getChOff();
    
    boolean isSetChOff();
    
    void setChOff(final CTPoint2D p0);
    
    CTPoint2D addNewChOff();
    
    void unsetChOff();
    
    CTPositiveSize2D getChExt();
    
    boolean isSetChExt();
    
    void setChExt(final CTPositiveSize2D p0);
    
    CTPositiveSize2D addNewChExt();
    
    void unsetChExt();
    
    int getRot();
    
    STAngle xgetRot();
    
    boolean isSetRot();
    
    void setRot(final int p0);
    
    void xsetRot(final STAngle p0);
    
    void unsetRot();
    
    boolean getFlipH();
    
    XmlBoolean xgetFlipH();
    
    boolean isSetFlipH();
    
    void setFlipH(final boolean p0);
    
    void xsetFlipH(final XmlBoolean p0);
    
    void unsetFlipH();
    
    boolean getFlipV();
    
    XmlBoolean xgetFlipV();
    
    boolean isSetFlipV();
    
    void setFlipV(final boolean p0);
    
    void xsetFlipV(final XmlBoolean p0);
    
    void unsetFlipV();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGroupTransform2D newInstance() {
            return (CTGroupTransform2D)getTypeLoader().newInstance(CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D newInstance(final XmlOptions options) {
            return (CTGroupTransform2D)getTypeLoader().newInstance(CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final String xmlAsString) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(xmlAsString, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(xmlAsString, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final File file) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(file, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(file, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final URL u) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(u, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(u, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final InputStream is) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(is, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(is, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final Reader r) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(r, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroupTransform2D)getTypeLoader().parse(r, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(sr, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(sr, CTGroupTransform2D.type, options);
        }
        
        public static CTGroupTransform2D parse(final Node node) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(node, CTGroupTransform2D.type, null);
        }
        
        public static CTGroupTransform2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroupTransform2D)getTypeLoader().parse(node, CTGroupTransform2D.type, options);
        }
        
        private Factory() {
        }
    }
}
