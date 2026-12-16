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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableCellProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablecellproperties1614type");
    
    CTLineProperties getLnL();
    
    boolean isSetLnL();
    
    void setLnL(final CTLineProperties p0);
    
    CTLineProperties addNewLnL();
    
    void unsetLnL();
    
    CTLineProperties getLnR();
    
    boolean isSetLnR();
    
    void setLnR(final CTLineProperties p0);
    
    CTLineProperties addNewLnR();
    
    void unsetLnR();
    
    CTLineProperties getLnT();
    
    boolean isSetLnT();
    
    void setLnT(final CTLineProperties p0);
    
    CTLineProperties addNewLnT();
    
    void unsetLnT();
    
    CTLineProperties getLnB();
    
    boolean isSetLnB();
    
    void setLnB(final CTLineProperties p0);
    
    CTLineProperties addNewLnB();
    
    void unsetLnB();
    
    CTLineProperties getLnTlToBr();
    
    boolean isSetLnTlToBr();
    
    void setLnTlToBr(final CTLineProperties p0);
    
    CTLineProperties addNewLnTlToBr();
    
    void unsetLnTlToBr();
    
    CTLineProperties getLnBlToTr();
    
    boolean isSetLnBlToTr();
    
    void setLnBlToTr(final CTLineProperties p0);
    
    CTLineProperties addNewLnBlToTr();
    
    void unsetLnBlToTr();
    
    CTCell3D getCell3D();
    
    boolean isSetCell3D();
    
    void setCell3D(final CTCell3D p0);
    
    CTCell3D addNewCell3D();
    
    void unsetCell3D();
    
    CTNoFillProperties getNoFill();
    
    boolean isSetNoFill();
    
    void setNoFill(final CTNoFillProperties p0);
    
    CTNoFillProperties addNewNoFill();
    
    void unsetNoFill();
    
    CTSolidColorFillProperties getSolidFill();
    
    boolean isSetSolidFill();
    
    void setSolidFill(final CTSolidColorFillProperties p0);
    
    CTSolidColorFillProperties addNewSolidFill();
    
    void unsetSolidFill();
    
    CTGradientFillProperties getGradFill();
    
    boolean isSetGradFill();
    
    void setGradFill(final CTGradientFillProperties p0);
    
    CTGradientFillProperties addNewGradFill();
    
    void unsetGradFill();
    
    CTBlipFillProperties getBlipFill();
    
    boolean isSetBlipFill();
    
    void setBlipFill(final CTBlipFillProperties p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    void unsetBlipFill();
    
    CTPatternFillProperties getPattFill();
    
    boolean isSetPattFill();
    
    void setPattFill(final CTPatternFillProperties p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void unsetPattFill();
    
    CTGroupFillProperties getGrpFill();
    
    boolean isSetGrpFill();
    
    void setGrpFill(final CTGroupFillProperties p0);
    
    CTGroupFillProperties addNewGrpFill();
    
    void unsetGrpFill();
    
    CTHeaders getHeaders();
    
    boolean isSetHeaders();
    
    void setHeaders(final CTHeaders p0);
    
    CTHeaders addNewHeaders();
    
    void unsetHeaders();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    Object getMarL();
    
    STCoordinate32 xgetMarL();
    
    boolean isSetMarL();
    
    void setMarL(final Object p0);
    
    void xsetMarL(final STCoordinate32 p0);
    
    void unsetMarL();
    
    Object getMarR();
    
    STCoordinate32 xgetMarR();
    
    boolean isSetMarR();
    
    void setMarR(final Object p0);
    
    void xsetMarR(final STCoordinate32 p0);
    
    void unsetMarR();
    
    Object getMarT();
    
    STCoordinate32 xgetMarT();
    
    boolean isSetMarT();
    
    void setMarT(final Object p0);
    
    void xsetMarT(final STCoordinate32 p0);
    
    void unsetMarT();
    
    Object getMarB();
    
    STCoordinate32 xgetMarB();
    
    boolean isSetMarB();
    
    void setMarB(final Object p0);
    
    void xsetMarB(final STCoordinate32 p0);
    
    void unsetMarB();
    
    STTextVerticalType.Enum getVert();
    
    STTextVerticalType xgetVert();
    
    boolean isSetVert();
    
    void setVert(final STTextVerticalType.Enum p0);
    
    void xsetVert(final STTextVerticalType p0);
    
    void unsetVert();
    
    STTextAnchoringType.Enum getAnchor();
    
    STTextAnchoringType xgetAnchor();
    
    boolean isSetAnchor();
    
    void setAnchor(final STTextAnchoringType.Enum p0);
    
    void xsetAnchor(final STTextAnchoringType p0);
    
    void unsetAnchor();
    
    boolean getAnchorCtr();
    
    XmlBoolean xgetAnchorCtr();
    
    boolean isSetAnchorCtr();
    
    void setAnchorCtr(final boolean p0);
    
    void xsetAnchorCtr(final XmlBoolean p0);
    
    void unsetAnchorCtr();
    
    STTextHorzOverflowType.Enum getHorzOverflow();
    
    STTextHorzOverflowType xgetHorzOverflow();
    
    boolean isSetHorzOverflow();
    
    void setHorzOverflow(final STTextHorzOverflowType.Enum p0);
    
    void xsetHorzOverflow(final STTextHorzOverflowType p0);
    
    void unsetHorzOverflow();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableCellProperties newInstance() {
            return (CTTableCellProperties)getTypeLoader().newInstance(CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties newInstance(final XmlOptions options) {
            return (CTTableCellProperties)getTypeLoader().newInstance(CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final String xmlAsString) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(xmlAsString, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(xmlAsString, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final File file) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(file, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(file, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final URL u) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(u, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(u, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(is, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(is, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final Reader r) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(r, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCellProperties)getTypeLoader().parse(r, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(sr, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(sr, CTTableCellProperties.type, options);
        }
        
        public static CTTableCellProperties parse(final Node node) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(node, CTTableCellProperties.type, null);
        }
        
        public static CTTableCellProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableCellProperties)getTypeLoader().parse(node, CTTableCellProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
