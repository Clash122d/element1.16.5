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
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSheetFormatPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetformatprdef7type");
    
    long getBaseColWidth();
    
    XmlUnsignedInt xgetBaseColWidth();
    
    boolean isSetBaseColWidth();
    
    void setBaseColWidth(final long p0);
    
    void xsetBaseColWidth(final XmlUnsignedInt p0);
    
    void unsetBaseColWidth();
    
    double getDefaultColWidth();
    
    XmlDouble xgetDefaultColWidth();
    
    boolean isSetDefaultColWidth();
    
    void setDefaultColWidth(final double p0);
    
    void xsetDefaultColWidth(final XmlDouble p0);
    
    void unsetDefaultColWidth();
    
    double getDefaultRowHeight();
    
    XmlDouble xgetDefaultRowHeight();
    
    void setDefaultRowHeight(final double p0);
    
    void xsetDefaultRowHeight(final XmlDouble p0);
    
    boolean getCustomHeight();
    
    XmlBoolean xgetCustomHeight();
    
    boolean isSetCustomHeight();
    
    void setCustomHeight(final boolean p0);
    
    void xsetCustomHeight(final XmlBoolean p0);
    
    void unsetCustomHeight();
    
    boolean getZeroHeight();
    
    XmlBoolean xgetZeroHeight();
    
    boolean isSetZeroHeight();
    
    void setZeroHeight(final boolean p0);
    
    void xsetZeroHeight(final XmlBoolean p0);
    
    void unsetZeroHeight();
    
    boolean getThickTop();
    
    XmlBoolean xgetThickTop();
    
    boolean isSetThickTop();
    
    void setThickTop(final boolean p0);
    
    void xsetThickTop(final XmlBoolean p0);
    
    void unsetThickTop();
    
    boolean getThickBottom();
    
    XmlBoolean xgetThickBottom();
    
    boolean isSetThickBottom();
    
    void setThickBottom(final boolean p0);
    
    void xsetThickBottom(final XmlBoolean p0);
    
    void unsetThickBottom();
    
    short getOutlineLevelRow();
    
    XmlUnsignedByte xgetOutlineLevelRow();
    
    boolean isSetOutlineLevelRow();
    
    void setOutlineLevelRow(final short p0);
    
    void xsetOutlineLevelRow(final XmlUnsignedByte p0);
    
    void unsetOutlineLevelRow();
    
    short getOutlineLevelCol();
    
    XmlUnsignedByte xgetOutlineLevelCol();
    
    boolean isSetOutlineLevelCol();
    
    void setOutlineLevelCol(final short p0);
    
    void xsetOutlineLevelCol(final XmlUnsignedByte p0);
    
    void unsetOutlineLevelCol();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetFormatPr newInstance() {
            return (CTSheetFormatPr)getTypeLoader().newInstance(CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr newInstance(final XmlOptions options) {
            return (CTSheetFormatPr)getTypeLoader().newInstance(CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final String xmlAsString) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(xmlAsString, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(xmlAsString, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final File file) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(file, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(file, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final URL u) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(u, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(u, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(is, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(is, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final Reader r) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(r, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetFormatPr)getTypeLoader().parse(r, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(sr, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(sr, CTSheetFormatPr.type, options);
        }
        
        public static CTSheetFormatPr parse(final Node node) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(node, CTSheetFormatPr.type, null);
        }
        
        public static CTSheetFormatPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetFormatPr)getTypeLoader().parse(node, CTSheetFormatPr.type, options);
        }
        
        private Factory() {
        }
    }
}
