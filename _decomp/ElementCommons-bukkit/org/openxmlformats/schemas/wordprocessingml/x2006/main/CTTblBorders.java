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

public interface CTTblBorders extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblborders459ftype");
    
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
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblBorders newInstance() {
            return (CTTblBorders)getTypeLoader().newInstance(CTTblBorders.type, null);
        }
        
        public static CTTblBorders newInstance(final XmlOptions options) {
            return (CTTblBorders)getTypeLoader().newInstance(CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final String xmlAsString) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(xmlAsString, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(xmlAsString, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final File file) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(file, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(file, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final URL u) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(u, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(u, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final InputStream is) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(is, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(is, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final Reader r) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(r, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblBorders)getTypeLoader().parse(r, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(sr, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(sr, CTTblBorders.type, options);
        }
        
        public static CTTblBorders parse(final Node node) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(node, CTTblBorders.type, null);
        }
        
        public static CTTblBorders parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblBorders)getTypeLoader().parse(node, CTTblBorders.type, options);
        }
        
        private Factory() {
        }
    }
}
