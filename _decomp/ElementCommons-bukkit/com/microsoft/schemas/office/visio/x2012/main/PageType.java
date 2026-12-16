// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface PageType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("pagetype2fcatype");
    
    PageSheetType getPageSheet();
    
    boolean isSetPageSheet();
    
    void setPageSheet(final PageSheetType p0);
    
    PageSheetType addNewPageSheet();
    
    void unsetPageSheet();
    
    RelType getRel();
    
    void setRel(final RelType p0);
    
    RelType addNewRel();
    
    long getID();
    
    XmlUnsignedInt xgetID();
    
    void setID(final long p0);
    
    void xsetID(final XmlUnsignedInt p0);
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    String getNameU();
    
    XmlString xgetNameU();
    
    boolean isSetNameU();
    
    void setNameU(final String p0);
    
    void xsetNameU(final XmlString p0);
    
    void unsetNameU();
    
    boolean getIsCustomName();
    
    XmlBoolean xgetIsCustomName();
    
    boolean isSetIsCustomName();
    
    void setIsCustomName(final boolean p0);
    
    void xsetIsCustomName(final XmlBoolean p0);
    
    void unsetIsCustomName();
    
    boolean getIsCustomNameU();
    
    XmlBoolean xgetIsCustomNameU();
    
    boolean isSetIsCustomNameU();
    
    void setIsCustomNameU(final boolean p0);
    
    void xsetIsCustomNameU(final XmlBoolean p0);
    
    void unsetIsCustomNameU();
    
    boolean getBackground();
    
    XmlBoolean xgetBackground();
    
    boolean isSetBackground();
    
    void setBackground(final boolean p0);
    
    void xsetBackground(final XmlBoolean p0);
    
    void unsetBackground();
    
    long getBackPage();
    
    XmlUnsignedInt xgetBackPage();
    
    boolean isSetBackPage();
    
    void setBackPage(final long p0);
    
    void xsetBackPage(final XmlUnsignedInt p0);
    
    void unsetBackPage();
    
    double getViewScale();
    
    XmlDouble xgetViewScale();
    
    boolean isSetViewScale();
    
    void setViewScale(final double p0);
    
    void xsetViewScale(final XmlDouble p0);
    
    void unsetViewScale();
    
    double getViewCenterX();
    
    XmlDouble xgetViewCenterX();
    
    boolean isSetViewCenterX();
    
    void setViewCenterX(final double p0);
    
    void xsetViewCenterX(final XmlDouble p0);
    
    void unsetViewCenterX();
    
    double getViewCenterY();
    
    XmlDouble xgetViewCenterY();
    
    boolean isSetViewCenterY();
    
    void setViewCenterY(final double p0);
    
    void xsetViewCenterY(final XmlDouble p0);
    
    void unsetViewCenterY();
    
    long getReviewerID();
    
    XmlUnsignedInt xgetReviewerID();
    
    boolean isSetReviewerID();
    
    void setReviewerID(final long p0);
    
    void xsetReviewerID(final XmlUnsignedInt p0);
    
    void unsetReviewerID();
    
    long getAssociatedPage();
    
    XmlUnsignedInt xgetAssociatedPage();
    
    boolean isSetAssociatedPage();
    
    void setAssociatedPage(final long p0);
    
    void xsetAssociatedPage(final XmlUnsignedInt p0);
    
    void unsetAssociatedPage();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static PageType newInstance() {
            return (PageType)getTypeLoader().newInstance(PageType.type, null);
        }
        
        public static PageType newInstance(final XmlOptions options) {
            return (PageType)getTypeLoader().newInstance(PageType.type, options);
        }
        
        public static PageType parse(final String xmlAsString) throws XmlException {
            return (PageType)getTypeLoader().parse(xmlAsString, PageType.type, null);
        }
        
        public static PageType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (PageType)getTypeLoader().parse(xmlAsString, PageType.type, options);
        }
        
        public static PageType parse(final File file) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(file, PageType.type, null);
        }
        
        public static PageType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(file, PageType.type, options);
        }
        
        public static PageType parse(final URL u) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(u, PageType.type, null);
        }
        
        public static PageType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(u, PageType.type, options);
        }
        
        public static PageType parse(final InputStream is) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(is, PageType.type, null);
        }
        
        public static PageType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(is, PageType.type, options);
        }
        
        public static PageType parse(final Reader r) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(r, PageType.type, null);
        }
        
        public static PageType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (PageType)getTypeLoader().parse(r, PageType.type, options);
        }
        
        public static PageType parse(final XMLStreamReader sr) throws XmlException {
            return (PageType)getTypeLoader().parse(sr, PageType.type, null);
        }
        
        public static PageType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (PageType)getTypeLoader().parse(sr, PageType.type, options);
        }
        
        public static PageType parse(final Node node) throws XmlException {
            return (PageType)getTypeLoader().parse(node, PageType.type, null);
        }
        
        public static PageType parse(final Node node, final XmlOptions options) throws XmlException {
            return (PageType)getTypeLoader().parse(node, PageType.type, options);
        }
        
        private Factory() {
        }
    }
}
