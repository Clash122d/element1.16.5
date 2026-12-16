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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTcBorders extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttcbordersa5fatype");
    
    CTBorder getTop();
    
    boolean isSetTop();
    
    void setTop(final CTBorder p0);
    
    CTBorder addNewTop();
    
    void unsetTop();
    
    CTBorder getStart();
    
    boolean isSetStart();
    
    void setStart(final CTBorder p0);
    
    CTBorder addNewStart();
    
    void unsetStart();
    
    CTBorder getLeft();
    
    boolean isSetLeft();
    
    void setLeft(final CTBorder p0);
    
    CTBorder addNewLeft();
    
    void unsetLeft();
    
    CTBorder getBottom();
    
    boolean isSetBottom();
    
    void setBottom(final CTBorder p0);
    
    CTBorder addNewBottom();
    
    void unsetBottom();
    
    CTBorder getEnd();
    
    boolean isSetEnd();
    
    void setEnd(final CTBorder p0);
    
    CTBorder addNewEnd();
    
    void unsetEnd();
    
    CTBorder getRight();
    
    boolean isSetRight();
    
    void setRight(final CTBorder p0);
    
    CTBorder addNewRight();
    
    void unsetRight();
    
    CTBorder getInsideH();
    
    boolean isSetInsideH();
    
    void setInsideH(final CTBorder p0);
    
    CTBorder addNewInsideH();
    
    void unsetInsideH();
    
    CTBorder getInsideV();
    
    boolean isSetInsideV();
    
    void setInsideV(final CTBorder p0);
    
    CTBorder addNewInsideV();
    
    void unsetInsideV();
    
    CTBorder getTl2Br();
    
    boolean isSetTl2Br();
    
    void setTl2Br(final CTBorder p0);
    
    CTBorder addNewTl2Br();
    
    void unsetTl2Br();
    
    CTBorder getTr2Bl();
    
    boolean isSetTr2Bl();
    
    void setTr2Bl(final CTBorder p0);
    
    CTBorder addNewTr2Bl();
    
    void unsetTr2Bl();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTcBorders newInstance() {
            return (CTTcBorders)getTypeLoader().newInstance(CTTcBorders.type, null);
        }
        
        public static CTTcBorders newInstance(final XmlOptions options) {
            return (CTTcBorders)getTypeLoader().newInstance(CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final String xmlAsString) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(xmlAsString, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(xmlAsString, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final File file) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(file, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(file, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final URL u) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(u, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(u, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final InputStream is) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(is, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(is, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final Reader r) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(r, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTcBorders)getTypeLoader().parse(r, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final XMLStreamReader sr) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(sr, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(sr, CTTcBorders.type, options);
        }
        
        public static CTTcBorders parse(final Node node) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(node, CTTcBorders.type, null);
        }
        
        public static CTTcBorders parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTcBorders)getTypeLoader().parse(node, CTTcBorders.type, options);
        }
        
        private Factory() {
        }
    }
}
