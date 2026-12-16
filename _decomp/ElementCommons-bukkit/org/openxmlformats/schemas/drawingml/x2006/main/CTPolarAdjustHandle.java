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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPolarAdjustHandle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpolaradjusthandled0a6type");
    
    CTAdjPoint2D getPos();
    
    void setPos(final CTAdjPoint2D p0);
    
    CTAdjPoint2D addNewPos();
    
    String getGdRefR();
    
    STGeomGuideName xgetGdRefR();
    
    boolean isSetGdRefR();
    
    void setGdRefR(final String p0);
    
    void xsetGdRefR(final STGeomGuideName p0);
    
    void unsetGdRefR();
    
    Object getMinR();
    
    STAdjCoordinate xgetMinR();
    
    boolean isSetMinR();
    
    void setMinR(final Object p0);
    
    void xsetMinR(final STAdjCoordinate p0);
    
    void unsetMinR();
    
    Object getMaxR();
    
    STAdjCoordinate xgetMaxR();
    
    boolean isSetMaxR();
    
    void setMaxR(final Object p0);
    
    void xsetMaxR(final STAdjCoordinate p0);
    
    void unsetMaxR();
    
    String getGdRefAng();
    
    STGeomGuideName xgetGdRefAng();
    
    boolean isSetGdRefAng();
    
    void setGdRefAng(final String p0);
    
    void xsetGdRefAng(final STGeomGuideName p0);
    
    void unsetGdRefAng();
    
    Object getMinAng();
    
    STAdjAngle xgetMinAng();
    
    boolean isSetMinAng();
    
    void setMinAng(final Object p0);
    
    void xsetMinAng(final STAdjAngle p0);
    
    void unsetMinAng();
    
    Object getMaxAng();
    
    STAdjAngle xgetMaxAng();
    
    boolean isSetMaxAng();
    
    void setMaxAng(final Object p0);
    
    void xsetMaxAng(final STAdjAngle p0);
    
    void unsetMaxAng();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPolarAdjustHandle newInstance() {
            return (CTPolarAdjustHandle)getTypeLoader().newInstance(CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle newInstance(final XmlOptions options) {
            return (CTPolarAdjustHandle)getTypeLoader().newInstance(CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final String xmlAsString) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(xmlAsString, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(xmlAsString, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final File file) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(file, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(file, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final URL u) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(u, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(u, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final InputStream is) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(is, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(is, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final Reader r) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(r, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(r, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final XMLStreamReader sr) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(sr, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(sr, CTPolarAdjustHandle.type, options);
        }
        
        public static CTPolarAdjustHandle parse(final Node node) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(node, CTPolarAdjustHandle.type, null);
        }
        
        public static CTPolarAdjustHandle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPolarAdjustHandle)getTypeLoader().parse(node, CTPolarAdjustHandle.type, options);
        }
        
        private Factory() {
        }
    }
}
