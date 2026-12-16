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

public interface CTXf extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxf97f7type");
    
    CTCellAlignment getAlignment();
    
    boolean isSetAlignment();
    
    void setAlignment(final CTCellAlignment p0);
    
    CTCellAlignment addNewAlignment();
    
    void unsetAlignment();
    
    CTCellProtection getProtection();
    
    boolean isSetProtection();
    
    void setProtection(final CTCellProtection p0);
    
    CTCellProtection addNewProtection();
    
    void unsetProtection();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getNumFmtId();
    
    STNumFmtId xgetNumFmtId();
    
    boolean isSetNumFmtId();
    
    void setNumFmtId(final long p0);
    
    void xsetNumFmtId(final STNumFmtId p0);
    
    void unsetNumFmtId();
    
    long getFontId();
    
    STFontId xgetFontId();
    
    boolean isSetFontId();
    
    void setFontId(final long p0);
    
    void xsetFontId(final STFontId p0);
    
    void unsetFontId();
    
    long getFillId();
    
    STFillId xgetFillId();
    
    boolean isSetFillId();
    
    void setFillId(final long p0);
    
    void xsetFillId(final STFillId p0);
    
    void unsetFillId();
    
    long getBorderId();
    
    STBorderId xgetBorderId();
    
    boolean isSetBorderId();
    
    void setBorderId(final long p0);
    
    void xsetBorderId(final STBorderId p0);
    
    void unsetBorderId();
    
    long getXfId();
    
    STCellStyleXfId xgetXfId();
    
    boolean isSetXfId();
    
    void setXfId(final long p0);
    
    void xsetXfId(final STCellStyleXfId p0);
    
    void unsetXfId();
    
    boolean getQuotePrefix();
    
    XmlBoolean xgetQuotePrefix();
    
    boolean isSetQuotePrefix();
    
    void setQuotePrefix(final boolean p0);
    
    void xsetQuotePrefix(final XmlBoolean p0);
    
    void unsetQuotePrefix();
    
    boolean getPivotButton();
    
    XmlBoolean xgetPivotButton();
    
    boolean isSetPivotButton();
    
    void setPivotButton(final boolean p0);
    
    void xsetPivotButton(final XmlBoolean p0);
    
    void unsetPivotButton();
    
    boolean getApplyNumberFormat();
    
    XmlBoolean xgetApplyNumberFormat();
    
    boolean isSetApplyNumberFormat();
    
    void setApplyNumberFormat(final boolean p0);
    
    void xsetApplyNumberFormat(final XmlBoolean p0);
    
    void unsetApplyNumberFormat();
    
    boolean getApplyFont();
    
    XmlBoolean xgetApplyFont();
    
    boolean isSetApplyFont();
    
    void setApplyFont(final boolean p0);
    
    void xsetApplyFont(final XmlBoolean p0);
    
    void unsetApplyFont();
    
    boolean getApplyFill();
    
    XmlBoolean xgetApplyFill();
    
    boolean isSetApplyFill();
    
    void setApplyFill(final boolean p0);
    
    void xsetApplyFill(final XmlBoolean p0);
    
    void unsetApplyFill();
    
    boolean getApplyBorder();
    
    XmlBoolean xgetApplyBorder();
    
    boolean isSetApplyBorder();
    
    void setApplyBorder(final boolean p0);
    
    void xsetApplyBorder(final XmlBoolean p0);
    
    void unsetApplyBorder();
    
    boolean getApplyAlignment();
    
    XmlBoolean xgetApplyAlignment();
    
    boolean isSetApplyAlignment();
    
    void setApplyAlignment(final boolean p0);
    
    void xsetApplyAlignment(final XmlBoolean p0);
    
    void unsetApplyAlignment();
    
    boolean getApplyProtection();
    
    XmlBoolean xgetApplyProtection();
    
    boolean isSetApplyProtection();
    
    void setApplyProtection(final boolean p0);
    
    void xsetApplyProtection(final XmlBoolean p0);
    
    void unsetApplyProtection();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXf newInstance() {
            return (CTXf)getTypeLoader().newInstance(CTXf.type, null);
        }
        
        public static CTXf newInstance(final XmlOptions options) {
            return (CTXf)getTypeLoader().newInstance(CTXf.type, options);
        }
        
        public static CTXf parse(final String xmlAsString) throws XmlException {
            return (CTXf)getTypeLoader().parse(xmlAsString, CTXf.type, null);
        }
        
        public static CTXf parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXf)getTypeLoader().parse(xmlAsString, CTXf.type, options);
        }
        
        public static CTXf parse(final File file) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(file, CTXf.type, null);
        }
        
        public static CTXf parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(file, CTXf.type, options);
        }
        
        public static CTXf parse(final URL u) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(u, CTXf.type, null);
        }
        
        public static CTXf parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(u, CTXf.type, options);
        }
        
        public static CTXf parse(final InputStream is) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(is, CTXf.type, null);
        }
        
        public static CTXf parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(is, CTXf.type, options);
        }
        
        public static CTXf parse(final Reader r) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(r, CTXf.type, null);
        }
        
        public static CTXf parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXf)getTypeLoader().parse(r, CTXf.type, options);
        }
        
        public static CTXf parse(final XMLStreamReader sr) throws XmlException {
            return (CTXf)getTypeLoader().parse(sr, CTXf.type, null);
        }
        
        public static CTXf parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXf)getTypeLoader().parse(sr, CTXf.type, options);
        }
        
        public static CTXf parse(final Node node) throws XmlException {
            return (CTXf)getTypeLoader().parse(node, CTXf.type, null);
        }
        
        public static CTXf parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXf)getTypeLoader().parse(node, CTXf.type, options);
        }
        
        private Factory() {
        }
    }
}
