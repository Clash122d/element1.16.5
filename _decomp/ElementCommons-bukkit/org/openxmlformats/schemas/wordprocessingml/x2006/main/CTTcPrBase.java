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

public interface CTTcPrBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttcprbase93e6type");
    
    CTCnf getCnfStyle();
    
    boolean isSetCnfStyle();
    
    void setCnfStyle(final CTCnf p0);
    
    CTCnf addNewCnfStyle();
    
    void unsetCnfStyle();
    
    CTTblWidth getTcW();
    
    boolean isSetTcW();
    
    void setTcW(final CTTblWidth p0);
    
    CTTblWidth addNewTcW();
    
    void unsetTcW();
    
    CTDecimalNumber getGridSpan();
    
    boolean isSetGridSpan();
    
    void setGridSpan(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewGridSpan();
    
    void unsetGridSpan();
    
    CTHMerge getHMerge();
    
    boolean isSetHMerge();
    
    void setHMerge(final CTHMerge p0);
    
    CTHMerge addNewHMerge();
    
    void unsetHMerge();
    
    CTVMerge getVMerge();
    
    boolean isSetVMerge();
    
    void setVMerge(final CTVMerge p0);
    
    CTVMerge addNewVMerge();
    
    void unsetVMerge();
    
    CTTcBorders getTcBorders();
    
    boolean isSetTcBorders();
    
    void setTcBorders(final CTTcBorders p0);
    
    CTTcBorders addNewTcBorders();
    
    void unsetTcBorders();
    
    CTShd getShd();
    
    boolean isSetShd();
    
    void setShd(final CTShd p0);
    
    CTShd addNewShd();
    
    void unsetShd();
    
    CTOnOff getNoWrap();
    
    boolean isSetNoWrap();
    
    void setNoWrap(final CTOnOff p0);
    
    CTOnOff addNewNoWrap();
    
    void unsetNoWrap();
    
    CTTcMar getTcMar();
    
    boolean isSetTcMar();
    
    void setTcMar(final CTTcMar p0);
    
    CTTcMar addNewTcMar();
    
    void unsetTcMar();
    
    CTTextDirection getTextDirection();
    
    boolean isSetTextDirection();
    
    void setTextDirection(final CTTextDirection p0);
    
    CTTextDirection addNewTextDirection();
    
    void unsetTextDirection();
    
    CTOnOff getTcFitText();
    
    boolean isSetTcFitText();
    
    void setTcFitText(final CTOnOff p0);
    
    CTOnOff addNewTcFitText();
    
    void unsetTcFitText();
    
    CTVerticalJc getVAlign();
    
    boolean isSetVAlign();
    
    void setVAlign(final CTVerticalJc p0);
    
    CTVerticalJc addNewVAlign();
    
    void unsetVAlign();
    
    CTOnOff getHideMark();
    
    boolean isSetHideMark();
    
    void setHideMark(final CTOnOff p0);
    
    CTOnOff addNewHideMark();
    
    void unsetHideMark();
    
    CTHeaders getHeaders();
    
    boolean isSetHeaders();
    
    void setHeaders(final CTHeaders p0);
    
    CTHeaders addNewHeaders();
    
    void unsetHeaders();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTcPrBase newInstance() {
            return (CTTcPrBase)getTypeLoader().newInstance(CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase newInstance(final XmlOptions options) {
            return (CTTcPrBase)getTypeLoader().newInstance(CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final String xmlAsString) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(xmlAsString, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(xmlAsString, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final File file) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(file, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(file, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final URL u) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(u, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(u, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final InputStream is) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(is, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(is, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final Reader r) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(r, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrBase)getTypeLoader().parse(r, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(sr, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(sr, CTTcPrBase.type, options);
        }
        
        public static CTTcPrBase parse(final Node node) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(node, CTTcPrBase.type, null);
        }
        
        public static CTTcPrBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTcPrBase)getTypeLoader().parse(node, CTTcPrBase.type, options);
        }
        
        private Factory() {
        }
    }
}
