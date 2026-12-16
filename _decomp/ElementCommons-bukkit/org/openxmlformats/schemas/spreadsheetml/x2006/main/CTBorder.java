// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTBorder extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctborderf935type");
    
    CTBorderPr getStart();
    
    boolean isSetStart();
    
    void setStart(final CTBorderPr p0);
    
    CTBorderPr addNewStart();
    
    void unsetStart();
    
    CTBorderPr getEnd();
    
    boolean isSetEnd();
    
    void setEnd(final CTBorderPr p0);
    
    CTBorderPr addNewEnd();
    
    void unsetEnd();
    
    CTBorderPr getLeft();
    
    boolean isSetLeft();
    
    void setLeft(final CTBorderPr p0);
    
    CTBorderPr addNewLeft();
    
    void unsetLeft();
    
    CTBorderPr getRight();
    
    boolean isSetRight();
    
    void setRight(final CTBorderPr p0);
    
    CTBorderPr addNewRight();
    
    void unsetRight();
    
    CTBorderPr getTop();
    
    boolean isSetTop();
    
    void setTop(final CTBorderPr p0);
    
    CTBorderPr addNewTop();
    
    void unsetTop();
    
    CTBorderPr getBottom();
    
    boolean isSetBottom();
    
    void setBottom(final CTBorderPr p0);
    
    CTBorderPr addNewBottom();
    
    void unsetBottom();
    
    CTBorderPr getDiagonal();
    
    boolean isSetDiagonal();
    
    void setDiagonal(final CTBorderPr p0);
    
    CTBorderPr addNewDiagonal();
    
    void unsetDiagonal();
    
    CTBorderPr getVertical();
    
    boolean isSetVertical();
    
    void setVertical(final CTBorderPr p0);
    
    CTBorderPr addNewVertical();
    
    void unsetVertical();
    
    CTBorderPr getHorizontal();
    
    boolean isSetHorizontal();
    
    void setHorizontal(final CTBorderPr p0);
    
    CTBorderPr addNewHorizontal();
    
    void unsetHorizontal();
    
    boolean getDiagonalUp();
    
    XmlBoolean xgetDiagonalUp();
    
    boolean isSetDiagonalUp();
    
    void setDiagonalUp(final boolean p0);
    
    void xsetDiagonalUp(final XmlBoolean p0);
    
    void unsetDiagonalUp();
    
    boolean getDiagonalDown();
    
    XmlBoolean xgetDiagonalDown();
    
    boolean isSetDiagonalDown();
    
    void setDiagonalDown(final boolean p0);
    
    void xsetDiagonalDown(final XmlBoolean p0);
    
    void unsetDiagonalDown();
    
    boolean getOutline();
    
    XmlBoolean xgetOutline();
    
    boolean isSetOutline();
    
    void setOutline(final boolean p0);
    
    void xsetOutline(final XmlBoolean p0);
    
    void unsetOutline();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBorder newInstance() {
            return (CTBorder)getTypeLoader().newInstance(CTBorder.type, null);
        }
        
        public static CTBorder newInstance(final XmlOptions options) {
            return (CTBorder)getTypeLoader().newInstance(CTBorder.type, options);
        }
        
        public static CTBorder parse(final String xmlAsString) throws XmlException {
            return (CTBorder)getTypeLoader().parse(xmlAsString, CTBorder.type, null);
        }
        
        public static CTBorder parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(xmlAsString, CTBorder.type, options);
        }
        
        public static CTBorder parse(final File file) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(file, CTBorder.type, null);
        }
        
        public static CTBorder parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(file, CTBorder.type, options);
        }
        
        public static CTBorder parse(final URL u) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(u, CTBorder.type, null);
        }
        
        public static CTBorder parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(u, CTBorder.type, options);
        }
        
        public static CTBorder parse(final InputStream is) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(is, CTBorder.type, null);
        }
        
        public static CTBorder parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(is, CTBorder.type, options);
        }
        
        public static CTBorder parse(final Reader r) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(r, CTBorder.type, null);
        }
        
        public static CTBorder parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBorder)getTypeLoader().parse(r, CTBorder.type, options);
        }
        
        public static CTBorder parse(final XMLStreamReader sr) throws XmlException {
            return (CTBorder)getTypeLoader().parse(sr, CTBorder.type, null);
        }
        
        public static CTBorder parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(sr, CTBorder.type, options);
        }
        
        public static CTBorder parse(final Node node) throws XmlException {
            return (CTBorder)getTypeLoader().parse(node, CTBorder.type, null);
        }
        
        public static CTBorder parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBorder)getTypeLoader().parse(node, CTBorder.type, options);
        }
        
        private Factory() {
        }
    }
}
