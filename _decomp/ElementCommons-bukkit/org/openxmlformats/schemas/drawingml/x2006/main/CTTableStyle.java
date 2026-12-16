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
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestyled59etype");
    
    CTTableBackgroundStyle getTblBg();
    
    boolean isSetTblBg();
    
    void setTblBg(final CTTableBackgroundStyle p0);
    
    CTTableBackgroundStyle addNewTblBg();
    
    void unsetTblBg();
    
    CTTablePartStyle getWholeTbl();
    
    boolean isSetWholeTbl();
    
    void setWholeTbl(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewWholeTbl();
    
    void unsetWholeTbl();
    
    CTTablePartStyle getBand1H();
    
    boolean isSetBand1H();
    
    void setBand1H(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewBand1H();
    
    void unsetBand1H();
    
    CTTablePartStyle getBand2H();
    
    boolean isSetBand2H();
    
    void setBand2H(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewBand2H();
    
    void unsetBand2H();
    
    CTTablePartStyle getBand1V();
    
    boolean isSetBand1V();
    
    void setBand1V(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewBand1V();
    
    void unsetBand1V();
    
    CTTablePartStyle getBand2V();
    
    boolean isSetBand2V();
    
    void setBand2V(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewBand2V();
    
    void unsetBand2V();
    
    CTTablePartStyle getLastCol();
    
    boolean isSetLastCol();
    
    void setLastCol(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewLastCol();
    
    void unsetLastCol();
    
    CTTablePartStyle getFirstCol();
    
    boolean isSetFirstCol();
    
    void setFirstCol(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewFirstCol();
    
    void unsetFirstCol();
    
    CTTablePartStyle getLastRow();
    
    boolean isSetLastRow();
    
    void setLastRow(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewLastRow();
    
    void unsetLastRow();
    
    CTTablePartStyle getSeCell();
    
    boolean isSetSeCell();
    
    void setSeCell(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewSeCell();
    
    void unsetSeCell();
    
    CTTablePartStyle getSwCell();
    
    boolean isSetSwCell();
    
    void setSwCell(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewSwCell();
    
    void unsetSwCell();
    
    CTTablePartStyle getFirstRow();
    
    boolean isSetFirstRow();
    
    void setFirstRow(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewFirstRow();
    
    void unsetFirstRow();
    
    CTTablePartStyle getNeCell();
    
    boolean isSetNeCell();
    
    void setNeCell(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewNeCell();
    
    void unsetNeCell();
    
    CTTablePartStyle getNwCell();
    
    boolean isSetNwCell();
    
    void setNwCell(final CTTablePartStyle p0);
    
    CTTablePartStyle addNewNwCell();
    
    void unsetNwCell();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getStyleId();
    
    STGuid xgetStyleId();
    
    void setStyleId(final String p0);
    
    void xsetStyleId(final STGuid p0);
    
    String getStyleName();
    
    XmlString xgetStyleName();
    
    void setStyleName(final String p0);
    
    void xsetStyleName(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyle newInstance() {
            return (CTTableStyle)getTypeLoader().newInstance(CTTableStyle.type, null);
        }
        
        public static CTTableStyle newInstance(final XmlOptions options) {
            return (CTTableStyle)getTypeLoader().newInstance(CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final String xmlAsString) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(xmlAsString, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(xmlAsString, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final File file) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(file, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(file, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final URL u) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(u, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(u, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(is, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(is, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(r, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyle)getTypeLoader().parse(r, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(sr, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(sr, CTTableStyle.type, options);
        }
        
        public static CTTableStyle parse(final Node node) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(node, CTTableStyle.type, null);
        }
        
        public static CTTableStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyle)getTypeLoader().parse(node, CTTableStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
