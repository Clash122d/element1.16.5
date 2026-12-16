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

public interface CTTblCellMar extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblcellmar66eatype");
    
    CTTblWidth getTop();
    
    boolean isSetTop();
    
    void setTop(final CTTblWidth p0);
    
    CTTblWidth addNewTop();
    
    void unsetTop();
    
    CTTblWidth getStart();
    
    boolean isSetStart();
    
    void setStart(final CTTblWidth p0);
    
    CTTblWidth addNewStart();
    
    void unsetStart();
    
    CTTblWidth getLeft();
    
    boolean isSetLeft();
    
    void setLeft(final CTTblWidth p0);
    
    CTTblWidth addNewLeft();
    
    void unsetLeft();
    
    CTTblWidth getBottom();
    
    boolean isSetBottom();
    
    void setBottom(final CTTblWidth p0);
    
    CTTblWidth addNewBottom();
    
    void unsetBottom();
    
    CTTblWidth getEnd();
    
    boolean isSetEnd();
    
    void setEnd(final CTTblWidth p0);
    
    CTTblWidth addNewEnd();
    
    void unsetEnd();
    
    CTTblWidth getRight();
    
    boolean isSetRight();
    
    void setRight(final CTTblWidth p0);
    
    CTTblWidth addNewRight();
    
    void unsetRight();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblCellMar newInstance() {
            return (CTTblCellMar)getTypeLoader().newInstance(CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar newInstance(final XmlOptions options) {
            return (CTTblCellMar)getTypeLoader().newInstance(CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final String xmlAsString) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(xmlAsString, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(xmlAsString, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final File file) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(file, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(file, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final URL u) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(u, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(u, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final InputStream is) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(is, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(is, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final Reader r) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(r, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblCellMar)getTypeLoader().parse(r, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(sr, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(sr, CTTblCellMar.type, options);
        }
        
        public static CTTblCellMar parse(final Node node) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(node, CTTblCellMar.type, null);
        }
        
        public static CTTblCellMar parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblCellMar)getTypeLoader().parse(node, CTTblCellMar.type, options);
        }
        
        private Factory() {
        }
    }
}
