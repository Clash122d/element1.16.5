// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPositiveUniversalMeasure;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPageSetup extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagesetupdb38type");
    
    long getPaperSize();
    
    XmlUnsignedInt xgetPaperSize();
    
    boolean isSetPaperSize();
    
    void setPaperSize(final long p0);
    
    void xsetPaperSize(final XmlUnsignedInt p0);
    
    void unsetPaperSize();
    
    String getPaperHeight();
    
    STPositiveUniversalMeasure xgetPaperHeight();
    
    boolean isSetPaperHeight();
    
    void setPaperHeight(final String p0);
    
    void xsetPaperHeight(final STPositiveUniversalMeasure p0);
    
    void unsetPaperHeight();
    
    String getPaperWidth();
    
    STPositiveUniversalMeasure xgetPaperWidth();
    
    boolean isSetPaperWidth();
    
    void setPaperWidth(final String p0);
    
    void xsetPaperWidth(final STPositiveUniversalMeasure p0);
    
    void unsetPaperWidth();
    
    long getFirstPageNumber();
    
    XmlUnsignedInt xgetFirstPageNumber();
    
    boolean isSetFirstPageNumber();
    
    void setFirstPageNumber(final long p0);
    
    void xsetFirstPageNumber(final XmlUnsignedInt p0);
    
    void unsetFirstPageNumber();
    
    STPageSetupOrientation.Enum getOrientation();
    
    STPageSetupOrientation xgetOrientation();
    
    boolean isSetOrientation();
    
    void setOrientation(final STPageSetupOrientation.Enum p0);
    
    void xsetOrientation(final STPageSetupOrientation p0);
    
    void unsetOrientation();
    
    boolean getBlackAndWhite();
    
    XmlBoolean xgetBlackAndWhite();
    
    boolean isSetBlackAndWhite();
    
    void setBlackAndWhite(final boolean p0);
    
    void xsetBlackAndWhite(final XmlBoolean p0);
    
    void unsetBlackAndWhite();
    
    boolean getDraft();
    
    XmlBoolean xgetDraft();
    
    boolean isSetDraft();
    
    void setDraft(final boolean p0);
    
    void xsetDraft(final XmlBoolean p0);
    
    void unsetDraft();
    
    boolean getUseFirstPageNumber();
    
    XmlBoolean xgetUseFirstPageNumber();
    
    boolean isSetUseFirstPageNumber();
    
    void setUseFirstPageNumber(final boolean p0);
    
    void xsetUseFirstPageNumber(final XmlBoolean p0);
    
    void unsetUseFirstPageNumber();
    
    int getHorizontalDpi();
    
    XmlInt xgetHorizontalDpi();
    
    boolean isSetHorizontalDpi();
    
    void setHorizontalDpi(final int p0);
    
    void xsetHorizontalDpi(final XmlInt p0);
    
    void unsetHorizontalDpi();
    
    int getVerticalDpi();
    
    XmlInt xgetVerticalDpi();
    
    boolean isSetVerticalDpi();
    
    void setVerticalDpi(final int p0);
    
    void xsetVerticalDpi(final XmlInt p0);
    
    void unsetVerticalDpi();
    
    long getCopies();
    
    XmlUnsignedInt xgetCopies();
    
    boolean isSetCopies();
    
    void setCopies(final long p0);
    
    void xsetCopies(final XmlUnsignedInt p0);
    
    void unsetCopies();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPageSetup newInstance() {
            return (CTPageSetup)getTypeLoader().newInstance(CTPageSetup.type, null);
        }
        
        public static CTPageSetup newInstance(final XmlOptions options) {
            return (CTPageSetup)getTypeLoader().newInstance(CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final String xmlAsString) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(xmlAsString, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(xmlAsString, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final File file) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(file, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(file, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final URL u) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(u, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(u, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final InputStream is) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(is, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(is, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final Reader r) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(r, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageSetup)getTypeLoader().parse(r, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(sr, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(sr, CTPageSetup.type, options);
        }
        
        public static CTPageSetup parse(final Node node) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(node, CTPageSetup.type, null);
        }
        
        public static CTPageSetup parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageSetup)getTypeLoader().parse(node, CTPageSetup.type, options);
        }
        
        private Factory() {
        }
    }
}
