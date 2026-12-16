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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPath2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2d73d2type");
    
    List<CTPath2DClose> getCloseList();
    
    CTPath2DClose[] getCloseArray();
    
    CTPath2DClose getCloseArray(final int p0);
    
    int sizeOfCloseArray();
    
    void setCloseArray(final CTPath2DClose[] p0);
    
    void setCloseArray(final int p0, final CTPath2DClose p1);
    
    CTPath2DClose insertNewClose(final int p0);
    
    CTPath2DClose addNewClose();
    
    void removeClose(final int p0);
    
    List<CTPath2DMoveTo> getMoveToList();
    
    CTPath2DMoveTo[] getMoveToArray();
    
    CTPath2DMoveTo getMoveToArray(final int p0);
    
    int sizeOfMoveToArray();
    
    void setMoveToArray(final CTPath2DMoveTo[] p0);
    
    void setMoveToArray(final int p0, final CTPath2DMoveTo p1);
    
    CTPath2DMoveTo insertNewMoveTo(final int p0);
    
    CTPath2DMoveTo addNewMoveTo();
    
    void removeMoveTo(final int p0);
    
    List<CTPath2DLineTo> getLnToList();
    
    CTPath2DLineTo[] getLnToArray();
    
    CTPath2DLineTo getLnToArray(final int p0);
    
    int sizeOfLnToArray();
    
    void setLnToArray(final CTPath2DLineTo[] p0);
    
    void setLnToArray(final int p0, final CTPath2DLineTo p1);
    
    CTPath2DLineTo insertNewLnTo(final int p0);
    
    CTPath2DLineTo addNewLnTo();
    
    void removeLnTo(final int p0);
    
    List<CTPath2DArcTo> getArcToList();
    
    CTPath2DArcTo[] getArcToArray();
    
    CTPath2DArcTo getArcToArray(final int p0);
    
    int sizeOfArcToArray();
    
    void setArcToArray(final CTPath2DArcTo[] p0);
    
    void setArcToArray(final int p0, final CTPath2DArcTo p1);
    
    CTPath2DArcTo insertNewArcTo(final int p0);
    
    CTPath2DArcTo addNewArcTo();
    
    void removeArcTo(final int p0);
    
    List<CTPath2DQuadBezierTo> getQuadBezToList();
    
    CTPath2DQuadBezierTo[] getQuadBezToArray();
    
    CTPath2DQuadBezierTo getQuadBezToArray(final int p0);
    
    int sizeOfQuadBezToArray();
    
    void setQuadBezToArray(final CTPath2DQuadBezierTo[] p0);
    
    void setQuadBezToArray(final int p0, final CTPath2DQuadBezierTo p1);
    
    CTPath2DQuadBezierTo insertNewQuadBezTo(final int p0);
    
    CTPath2DQuadBezierTo addNewQuadBezTo();
    
    void removeQuadBezTo(final int p0);
    
    List<CTPath2DCubicBezierTo> getCubicBezToList();
    
    CTPath2DCubicBezierTo[] getCubicBezToArray();
    
    CTPath2DCubicBezierTo getCubicBezToArray(final int p0);
    
    int sizeOfCubicBezToArray();
    
    void setCubicBezToArray(final CTPath2DCubicBezierTo[] p0);
    
    void setCubicBezToArray(final int p0, final CTPath2DCubicBezierTo p1);
    
    CTPath2DCubicBezierTo insertNewCubicBezTo(final int p0);
    
    CTPath2DCubicBezierTo addNewCubicBezTo();
    
    void removeCubicBezTo(final int p0);
    
    long getW();
    
    STPositiveCoordinate xgetW();
    
    boolean isSetW();
    
    void setW(final long p0);
    
    void xsetW(final STPositiveCoordinate p0);
    
    void unsetW();
    
    long getH();
    
    STPositiveCoordinate xgetH();
    
    boolean isSetH();
    
    void setH(final long p0);
    
    void xsetH(final STPositiveCoordinate p0);
    
    void unsetH();
    
    STPathFillMode.Enum getFill();
    
    STPathFillMode xgetFill();
    
    boolean isSetFill();
    
    void setFill(final STPathFillMode.Enum p0);
    
    void xsetFill(final STPathFillMode p0);
    
    void unsetFill();
    
    boolean getStroke();
    
    XmlBoolean xgetStroke();
    
    boolean isSetStroke();
    
    void setStroke(final boolean p0);
    
    void xsetStroke(final XmlBoolean p0);
    
    void unsetStroke();
    
    boolean getExtrusionOk();
    
    XmlBoolean xgetExtrusionOk();
    
    boolean isSetExtrusionOk();
    
    void setExtrusionOk(final boolean p0);
    
    void xsetExtrusionOk(final XmlBoolean p0);
    
    void unsetExtrusionOk();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2D newInstance() {
            return (CTPath2D)getTypeLoader().newInstance(CTPath2D.type, null);
        }
        
        public static CTPath2D newInstance(final XmlOptions options) {
            return (CTPath2D)getTypeLoader().newInstance(CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final String xmlAsString) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(xmlAsString, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(xmlAsString, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final File file) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(file, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(file, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final URL u) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(u, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(u, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(is, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(is, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final Reader r) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(r, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2D)getTypeLoader().parse(r, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(sr, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(sr, CTPath2D.type, options);
        }
        
        public static CTPath2D parse(final Node node) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(node, CTPath2D.type, null);
        }
        
        public static CTPath2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2D)getTypeLoader().parse(node, CTPath2D.type, options);
        }
        
        private Factory() {
        }
    }
}
