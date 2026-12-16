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

public interface CTTblPrBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblprbaseeba1type");
    
    CTString getTblStyle();
    
    boolean isSetTblStyle();
    
    void setTblStyle(final CTString p0);
    
    CTString addNewTblStyle();
    
    void unsetTblStyle();
    
    CTTblPPr getTblpPr();
    
    boolean isSetTblpPr();
    
    void setTblpPr(final CTTblPPr p0);
    
    CTTblPPr addNewTblpPr();
    
    void unsetTblpPr();
    
    CTTblOverlap getTblOverlap();
    
    boolean isSetTblOverlap();
    
    void setTblOverlap(final CTTblOverlap p0);
    
    CTTblOverlap addNewTblOverlap();
    
    void unsetTblOverlap();
    
    CTOnOff getBidiVisual();
    
    boolean isSetBidiVisual();
    
    void setBidiVisual(final CTOnOff p0);
    
    CTOnOff addNewBidiVisual();
    
    void unsetBidiVisual();
    
    CTDecimalNumber getTblStyleRowBandSize();
    
    boolean isSetTblStyleRowBandSize();
    
    void setTblStyleRowBandSize(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewTblStyleRowBandSize();
    
    void unsetTblStyleRowBandSize();
    
    CTDecimalNumber getTblStyleColBandSize();
    
    boolean isSetTblStyleColBandSize();
    
    void setTblStyleColBandSize(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewTblStyleColBandSize();
    
    void unsetTblStyleColBandSize();
    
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
    
    CTString getTblCaption();
    
    boolean isSetTblCaption();
    
    void setTblCaption(final CTString p0);
    
    CTString addNewTblCaption();
    
    void unsetTblCaption();
    
    CTString getTblDescription();
    
    boolean isSetTblDescription();
    
    void setTblDescription(final CTString p0);
    
    CTString addNewTblDescription();
    
    void unsetTblDescription();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblPrBase newInstance() {
            return (CTTblPrBase)getTypeLoader().newInstance(CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase newInstance(final XmlOptions options) {
            return (CTTblPrBase)getTypeLoader().newInstance(CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final String xmlAsString) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(xmlAsString, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(xmlAsString, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final File file) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(file, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(file, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final URL u) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(u, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(u, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final InputStream is) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(is, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(is, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final Reader r) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(r, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblPrBase)getTypeLoader().parse(r, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(sr, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(sr, CTTblPrBase.type, options);
        }
        
        public static CTTblPrBase parse(final Node node) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(node, CTTblPrBase.type, null);
        }
        
        public static CTTblPrBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblPrBase)getTypeLoader().parse(node, CTTblPrBase.type, options);
        }
        
        private Factory() {
        }
    }
}
