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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLvl extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlvlf630type");
    
    CTDecimalNumber getStart();
    
    boolean isSetStart();
    
    void setStart(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewStart();
    
    void unsetStart();
    
    CTNumFmt getNumFmt();
    
    boolean isSetNumFmt();
    
    void setNumFmt(final CTNumFmt p0);
    
    CTNumFmt addNewNumFmt();
    
    void unsetNumFmt();
    
    CTDecimalNumber getLvlRestart();
    
    boolean isSetLvlRestart();
    
    void setLvlRestart(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewLvlRestart();
    
    void unsetLvlRestart();
    
    CTString getPStyle();
    
    boolean isSetPStyle();
    
    void setPStyle(final CTString p0);
    
    CTString addNewPStyle();
    
    void unsetPStyle();
    
    CTOnOff getIsLgl();
    
    boolean isSetIsLgl();
    
    void setIsLgl(final CTOnOff p0);
    
    CTOnOff addNewIsLgl();
    
    void unsetIsLgl();
    
    CTLevelSuffix getSuff();
    
    boolean isSetSuff();
    
    void setSuff(final CTLevelSuffix p0);
    
    CTLevelSuffix addNewSuff();
    
    void unsetSuff();
    
    CTLevelText getLvlText();
    
    boolean isSetLvlText();
    
    void setLvlText(final CTLevelText p0);
    
    CTLevelText addNewLvlText();
    
    void unsetLvlText();
    
    CTDecimalNumber getLvlPicBulletId();
    
    boolean isSetLvlPicBulletId();
    
    void setLvlPicBulletId(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewLvlPicBulletId();
    
    void unsetLvlPicBulletId();
    
    CTLvlLegacy getLegacy();
    
    boolean isSetLegacy();
    
    void setLegacy(final CTLvlLegacy p0);
    
    CTLvlLegacy addNewLegacy();
    
    void unsetLegacy();
    
    CTJc getLvlJc();
    
    boolean isSetLvlJc();
    
    void setLvlJc(final CTJc p0);
    
    CTJc addNewLvlJc();
    
    void unsetLvlJc();
    
    CTPPrGeneral getPPr();
    
    boolean isSetPPr();
    
    void setPPr(final CTPPrGeneral p0);
    
    CTPPrGeneral addNewPPr();
    
    void unsetPPr();
    
    CTRPr getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTRPr p0);
    
    CTRPr addNewRPr();
    
    void unsetRPr();
    
    BigInteger getIlvl();
    
    STDecimalNumber xgetIlvl();
    
    void setIlvl(final BigInteger p0);
    
    void xsetIlvl(final STDecimalNumber p0);
    
    byte[] getTplc();
    
    STLongHexNumber xgetTplc();
    
    boolean isSetTplc();
    
    void setTplc(final byte[] p0);
    
    void xsetTplc(final STLongHexNumber p0);
    
    void unsetTplc();
    
    Object getTentative();
    
    STOnOff xgetTentative();
    
    boolean isSetTentative();
    
    void setTentative(final Object p0);
    
    void xsetTentative(final STOnOff p0);
    
    void unsetTentative();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLvl newInstance() {
            return (CTLvl)getTypeLoader().newInstance(CTLvl.type, null);
        }
        
        public static CTLvl newInstance(final XmlOptions options) {
            return (CTLvl)getTypeLoader().newInstance(CTLvl.type, options);
        }
        
        public static CTLvl parse(final String xmlAsString) throws XmlException {
            return (CTLvl)getTypeLoader().parse(xmlAsString, CTLvl.type, null);
        }
        
        public static CTLvl parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLvl)getTypeLoader().parse(xmlAsString, CTLvl.type, options);
        }
        
        public static CTLvl parse(final File file) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(file, CTLvl.type, null);
        }
        
        public static CTLvl parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(file, CTLvl.type, options);
        }
        
        public static CTLvl parse(final URL u) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(u, CTLvl.type, null);
        }
        
        public static CTLvl parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(u, CTLvl.type, options);
        }
        
        public static CTLvl parse(final InputStream is) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(is, CTLvl.type, null);
        }
        
        public static CTLvl parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(is, CTLvl.type, options);
        }
        
        public static CTLvl parse(final Reader r) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(r, CTLvl.type, null);
        }
        
        public static CTLvl parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLvl)getTypeLoader().parse(r, CTLvl.type, options);
        }
        
        public static CTLvl parse(final XMLStreamReader sr) throws XmlException {
            return (CTLvl)getTypeLoader().parse(sr, CTLvl.type, null);
        }
        
        public static CTLvl parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLvl)getTypeLoader().parse(sr, CTLvl.type, options);
        }
        
        public static CTLvl parse(final Node node) throws XmlException {
            return (CTLvl)getTypeLoader().parse(node, CTLvl.type, null);
        }
        
        public static CTLvl parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLvl)getTypeLoader().parse(node, CTLvl.type, options);
        }
        
        private Factory() {
        }
    }
}
