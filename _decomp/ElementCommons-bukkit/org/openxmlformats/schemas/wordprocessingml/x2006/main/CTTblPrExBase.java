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

public interface CTTblPrExBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblprexbasee7eetype");
    
    CTTblWidth getTblW();
    
    boolean isSetTblW();
    
    void setTblW(final CTTblWidth p0);
    
    CTTblWidth addNewTblW();
    
    void unsetTblW();
    
    CTJcTable getJc();
    
    boolean isSetJc();
    
    void setJc(final CTJcTable p0);
    
    CTJcTable addNewJc();
    
    void unsetJc();
    
    CTTblWidth getTblCellSpacing();
    
    boolean isSetTblCellSpacing();
    
    void setTblCellSpacing(final CTTblWidth p0);
    
    CTTblWidth addNewTblCellSpacing();
    
    void unsetTblCellSpacing();
    
    CTTblWidth getTblInd();
    
    boolean isSetTblInd();
    
    void setTblInd(final CTTblWidth p0);
    
    CTTblWidth addNewTblInd();
    
    void unsetTblInd();
    
    CTTblBorders getTblBorders();
    
    boolean isSetTblBorders();
    
    void setTblBorders(final CTTblBorders p0);
    
    CTTblBorders addNewTblBorders();
    
    void unsetTblBorders();
    
    CTShd getShd();
    
    boolean isSetShd();
    
    void setShd(final CTShd p0);
    
    CTShd addNewShd();
    
    void unsetShd();
    
    CTTblLayoutType getTblLayout();
    
    boolean isSetTblLayout();
    
    void setTblLayout(final CTTblLayoutType p0);
    
    CTTblLayoutType addNewTblLayout();
    
    void unsetTblLayout();
    
    CTTblCellMar getTblCellMar();
    
    boolean isSetTblCellMar();
    
    void setTblCellMar(final CTTblCellMar p0);
    
    CTTblCellMar addNewTblCellMar();
    
    void unsetTblCellMar();
    
    CTTblLook getTblLook();
    
    boolean isSetTblLook();
    
    void setTblLook(final CTTblLook p0);
    
    CTTblLook addNewTblLook();
    
    void unsetTblLook();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblPrExBase newInstance() {
            return (CTTblPrExBase)getTypeLoader().newInstance(CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase newInstance(final XmlOptions options) {
            return (CTTblPrExBase)getTypeLoader().newInstance(CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final String xmlAsString) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(xmlAsString, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(xmlAsString, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final File file) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(file, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(file, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final URL u) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(u, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(u, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final InputStream is) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(is, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(is, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final Reader r) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(r, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrExBase)getTypeLoader().parse(r, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(sr, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(sr, CTTblPrExBase.type, options);
        }
        
        public static CTTblPrExBase parse(final Node node) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(node, CTTblPrExBase.type, null);
        }
        
        public static CTTblPrExBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblPrExBase)getTypeLoader().parse(node, CTTblPrExBase.type, options);
        }
        
        private Factory() {
        }
    }
}
