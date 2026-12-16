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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPath2DCubicBezierTo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2dcubicbezierto5a1etype");
    
    List<CTAdjPoint2D> getPtList();
    
    CTAdjPoint2D[] getPtArray();
    
    CTAdjPoint2D getPtArray(final int p0);
    
    int sizeOfPtArray();
    
    void setPtArray(final CTAdjPoint2D[] p0);
    
    void setPtArray(final int p0, final CTAdjPoint2D p1);
    
    CTAdjPoint2D insertNewPt(final int p0);
    
    CTAdjPoint2D addNewPt();
    
    void removePt(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2DCubicBezierTo newInstance() {
            return (CTPath2DCubicBezierTo)getTypeLoader().newInstance(CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo newInstance(final XmlOptions options) {
            return (CTPath2DCubicBezierTo)getTypeLoader().newInstance(CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final String xmlAsString) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(xmlAsString, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(xmlAsString, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final File file) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(file, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(file, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final URL u) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(u, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(u, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(is, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(is, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final Reader r) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(r, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(r, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(sr, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(sr, CTPath2DCubicBezierTo.type, options);
        }
        
        public static CTPath2DCubicBezierTo parse(final Node node) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(node, CTPath2DCubicBezierTo.type, null);
        }
        
        public static CTPath2DCubicBezierTo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2DCubicBezierTo)getTypeLoader().parse(node, CTPath2DCubicBezierTo.type, options);
        }
        
        private Factory() {
        }
    }
}
