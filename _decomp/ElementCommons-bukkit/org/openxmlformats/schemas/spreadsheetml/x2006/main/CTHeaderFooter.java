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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHeaderFooter extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctheaderfooter90d1type");
    
    String getOddHeader();
    
    STXstring xgetOddHeader();
    
    boolean isSetOddHeader();
    
    void setOddHeader(final String p0);
    
    void xsetOddHeader(final STXstring p0);
    
    void unsetOddHeader();
    
    String getOddFooter();
    
    STXstring xgetOddFooter();
    
    boolean isSetOddFooter();
    
    void setOddFooter(final String p0);
    
    void xsetOddFooter(final STXstring p0);
    
    void unsetOddFooter();
    
    String getEvenHeader();
    
    STXstring xgetEvenHeader();
    
    boolean isSetEvenHeader();
    
    void setEvenHeader(final String p0);
    
    void xsetEvenHeader(final STXstring p0);
    
    void unsetEvenHeader();
    
    String getEvenFooter();
    
    STXstring xgetEvenFooter();
    
    boolean isSetEvenFooter();
    
    void setEvenFooter(final String p0);
    
    void xsetEvenFooter(final STXstring p0);
    
    void unsetEvenFooter();
    
    String getFirstHeader();
    
    STXstring xgetFirstHeader();
    
    boolean isSetFirstHeader();
    
    void setFirstHeader(final String p0);
    
    void xsetFirstHeader(final STXstring p0);
    
    void unsetFirstHeader();
    
    String getFirstFooter();
    
    STXstring xgetFirstFooter();
    
    boolean isSetFirstFooter();
    
    void setFirstFooter(final String p0);
    
    void xsetFirstFooter(final STXstring p0);
    
    void unsetFirstFooter();
    
    boolean getDifferentOddEven();
    
    XmlBoolean xgetDifferentOddEven();
    
    boolean isSetDifferentOddEven();
    
    void setDifferentOddEven(final boolean p0);
    
    void xsetDifferentOddEven(final XmlBoolean p0);
    
    void unsetDifferentOddEven();
    
    boolean getDifferentFirst();
    
    XmlBoolean xgetDifferentFirst();
    
    boolean isSetDifferentFirst();
    
    void setDifferentFirst(final boolean p0);
    
    void xsetDifferentFirst(final XmlBoolean p0);
    
    void unsetDifferentFirst();
    
    boolean getScaleWithDoc();
    
    XmlBoolean xgetScaleWithDoc();
    
    boolean isSetScaleWithDoc();
    
    void setScaleWithDoc(final boolean p0);
    
    void xsetScaleWithDoc(final XmlBoolean p0);
    
    void unsetScaleWithDoc();
    
    boolean getAlignWithMargins();
    
    XmlBoolean xgetAlignWithMargins();
    
    boolean isSetAlignWithMargins();
    
    void setAlignWithMargins(final boolean p0);
    
    void xsetAlignWithMargins(final XmlBoolean p0);
    
    void unsetAlignWithMargins();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHeaderFooter newInstance() {
            return (CTHeaderFooter)getTypeLoader().newInstance(CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter newInstance(final XmlOptions options) {
            return (CTHeaderFooter)getTypeLoader().newInstance(CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final String xmlAsString) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(xmlAsString, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(xmlAsString, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final File file) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(file, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(file, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final URL u) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(u, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(u, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final InputStream is) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(is, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(is, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final Reader r) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(r, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHeaderFooter)getTypeLoader().parse(r, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final XMLStreamReader sr) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(sr, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(sr, CTHeaderFooter.type, options);
        }
        
        public static CTHeaderFooter parse(final Node node) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(node, CTHeaderFooter.type, null);
        }
        
        public static CTHeaderFooter parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHeaderFooter)getTypeLoader().parse(node, CTHeaderFooter.type, options);
        }
        
        private Factory() {
        }
    }
}
