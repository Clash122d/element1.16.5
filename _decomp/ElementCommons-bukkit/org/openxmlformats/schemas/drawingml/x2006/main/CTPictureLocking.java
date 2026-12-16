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

public interface CTPictureLocking extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpicturelockinga414type");
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getNoGrp();
    
    XmlBoolean xgetNoGrp();
    
    boolean isSetNoGrp();
    
    void setNoGrp(final boolean p0);
    
    void xsetNoGrp(final XmlBoolean p0);
    
    void unsetNoGrp();
    
    boolean getNoSelect();
    
    XmlBoolean xgetNoSelect();
    
    boolean isSetNoSelect();
    
    void setNoSelect(final boolean p0);
    
    void xsetNoSelect(final XmlBoolean p0);
    
    void unsetNoSelect();
    
    boolean getNoRot();
    
    XmlBoolean xgetNoRot();
    
    boolean isSetNoRot();
    
    void setNoRot(final boolean p0);
    
    void xsetNoRot(final XmlBoolean p0);
    
    void unsetNoRot();
    
    boolean getNoChangeAspect();
    
    XmlBoolean xgetNoChangeAspect();
    
    boolean isSetNoChangeAspect();
    
    void setNoChangeAspect(final boolean p0);
    
    void xsetNoChangeAspect(final XmlBoolean p0);
    
    void unsetNoChangeAspect();
    
    boolean getNoMove();
    
    XmlBoolean xgetNoMove();
    
    boolean isSetNoMove();
    
    void setNoMove(final boolean p0);
    
    void xsetNoMove(final XmlBoolean p0);
    
    void unsetNoMove();
    
    boolean getNoResize();
    
    XmlBoolean xgetNoResize();
    
    boolean isSetNoResize();
    
    void setNoResize(final boolean p0);
    
    void xsetNoResize(final XmlBoolean p0);
    
    void unsetNoResize();
    
    boolean getNoEditPoints();
    
    XmlBoolean xgetNoEditPoints();
    
    boolean isSetNoEditPoints();
    
    void setNoEditPoints(final boolean p0);
    
    void xsetNoEditPoints(final XmlBoolean p0);
    
    void unsetNoEditPoints();
    
    boolean getNoAdjustHandles();
    
    XmlBoolean xgetNoAdjustHandles();
    
    boolean isSetNoAdjustHandles();
    
    void setNoAdjustHandles(final boolean p0);
    
    void xsetNoAdjustHandles(final XmlBoolean p0);
    
    void unsetNoAdjustHandles();
    
    boolean getNoChangeArrowheads();
    
    XmlBoolean xgetNoChangeArrowheads();
    
    boolean isSetNoChangeArrowheads();
    
    void setNoChangeArrowheads(final boolean p0);
    
    void xsetNoChangeArrowheads(final XmlBoolean p0);
    
    void unsetNoChangeArrowheads();
    
    boolean getNoChangeShapeType();
    
    XmlBoolean xgetNoChangeShapeType();
    
    boolean isSetNoChangeShapeType();
    
    void setNoChangeShapeType(final boolean p0);
    
    void xsetNoChangeShapeType(final XmlBoolean p0);
    
    void unsetNoChangeShapeType();
    
    boolean getNoCrop();
    
    XmlBoolean xgetNoCrop();
    
    boolean isSetNoCrop();
    
    void setNoCrop(final boolean p0);
    
    void xsetNoCrop(final XmlBoolean p0);
    
    void unsetNoCrop();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPictureLocking newInstance() {
            return (CTPictureLocking)getTypeLoader().newInstance(CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking newInstance(final XmlOptions options) {
            return (CTPictureLocking)getTypeLoader().newInstance(CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final String xmlAsString) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(xmlAsString, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(xmlAsString, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final File file) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(file, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(file, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final URL u) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(u, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(u, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final InputStream is) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(is, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(is, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final Reader r) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(r, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPictureLocking)getTypeLoader().parse(r, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final XMLStreamReader sr) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(sr, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(sr, CTPictureLocking.type, options);
        }
        
        public static CTPictureLocking parse(final Node node) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(node, CTPictureLocking.type, null);
        }
        
        public static CTPictureLocking parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPictureLocking)getTypeLoader().parse(node, CTPictureLocking.type, options);
        }
        
        private Factory() {
        }
    }
}
