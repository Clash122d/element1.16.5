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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBookView extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbookviewf677type");
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STVisibility.Enum getVisibility();
    
    STVisibility xgetVisibility();
    
    boolean isSetVisibility();
    
    void setVisibility(final STVisibility.Enum p0);
    
    void xsetVisibility(final STVisibility p0);
    
    void unsetVisibility();
    
    boolean getMinimized();
    
    XmlBoolean xgetMinimized();
    
    boolean isSetMinimized();
    
    void setMinimized(final boolean p0);
    
    void xsetMinimized(final XmlBoolean p0);
    
    void unsetMinimized();
    
    boolean getShowHorizontalScroll();
    
    XmlBoolean xgetShowHorizontalScroll();
    
    boolean isSetShowHorizontalScroll();
    
    void setShowHorizontalScroll(final boolean p0);
    
    void xsetShowHorizontalScroll(final XmlBoolean p0);
    
    void unsetShowHorizontalScroll();
    
    boolean getShowVerticalScroll();
    
    XmlBoolean xgetShowVerticalScroll();
    
    boolean isSetShowVerticalScroll();
    
    void setShowVerticalScroll(final boolean p0);
    
    void xsetShowVerticalScroll(final XmlBoolean p0);
    
    void unsetShowVerticalScroll();
    
    boolean getShowSheetTabs();
    
    XmlBoolean xgetShowSheetTabs();
    
    boolean isSetShowSheetTabs();
    
    void setShowSheetTabs(final boolean p0);
    
    void xsetShowSheetTabs(final XmlBoolean p0);
    
    void unsetShowSheetTabs();
    
    int getXWindow();
    
    XmlInt xgetXWindow();
    
    boolean isSetXWindow();
    
    void setXWindow(final int p0);
    
    void xsetXWindow(final XmlInt p0);
    
    void unsetXWindow();
    
    int getYWindow();
    
    XmlInt xgetYWindow();
    
    boolean isSetYWindow();
    
    void setYWindow(final int p0);
    
    void xsetYWindow(final XmlInt p0);
    
    void unsetYWindow();
    
    long getWindowWidth();
    
    XmlUnsignedInt xgetWindowWidth();
    
    boolean isSetWindowWidth();
    
    void setWindowWidth(final long p0);
    
    void xsetWindowWidth(final XmlUnsignedInt p0);
    
    void unsetWindowWidth();
    
    long getWindowHeight();
    
    XmlUnsignedInt xgetWindowHeight();
    
    boolean isSetWindowHeight();
    
    void setWindowHeight(final long p0);
    
    void xsetWindowHeight(final XmlUnsignedInt p0);
    
    void unsetWindowHeight();
    
    long getTabRatio();
    
    XmlUnsignedInt xgetTabRatio();
    
    boolean isSetTabRatio();
    
    void setTabRatio(final long p0);
    
    void xsetTabRatio(final XmlUnsignedInt p0);
    
    void unsetTabRatio();
    
    long getFirstSheet();
    
    XmlUnsignedInt xgetFirstSheet();
    
    boolean isSetFirstSheet();
    
    void setFirstSheet(final long p0);
    
    void xsetFirstSheet(final XmlUnsignedInt p0);
    
    void unsetFirstSheet();
    
    long getActiveTab();
    
    XmlUnsignedInt xgetActiveTab();
    
    boolean isSetActiveTab();
    
    void setActiveTab(final long p0);
    
    void xsetActiveTab(final XmlUnsignedInt p0);
    
    void unsetActiveTab();
    
    boolean getAutoFilterDateGrouping();
    
    XmlBoolean xgetAutoFilterDateGrouping();
    
    boolean isSetAutoFilterDateGrouping();
    
    void setAutoFilterDateGrouping(final boolean p0);
    
    void xsetAutoFilterDateGrouping(final XmlBoolean p0);
    
    void unsetAutoFilterDateGrouping();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBookView newInstance() {
            return (CTBookView)getTypeLoader().newInstance(CTBookView.type, null);
        }
        
        public static CTBookView newInstance(final XmlOptions options) {
            return (CTBookView)getTypeLoader().newInstance(CTBookView.type, options);
        }
        
        public static CTBookView parse(final String xmlAsString) throws XmlException {
            return (CTBookView)getTypeLoader().parse(xmlAsString, CTBookView.type, null);
        }
        
        public static CTBookView parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBookView)getTypeLoader().parse(xmlAsString, CTBookView.type, options);
        }
        
        public static CTBookView parse(final File file) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(file, CTBookView.type, null);
        }
        
        public static CTBookView parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(file, CTBookView.type, options);
        }
        
        public static CTBookView parse(final URL u) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(u, CTBookView.type, null);
        }
        
        public static CTBookView parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(u, CTBookView.type, options);
        }
        
        public static CTBookView parse(final InputStream is) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(is, CTBookView.type, null);
        }
        
        public static CTBookView parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(is, CTBookView.type, options);
        }
        
        public static CTBookView parse(final Reader r) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(r, CTBookView.type, null);
        }
        
        public static CTBookView parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBookView)getTypeLoader().parse(r, CTBookView.type, options);
        }
        
        public static CTBookView parse(final XMLStreamReader sr) throws XmlException {
            return (CTBookView)getTypeLoader().parse(sr, CTBookView.type, null);
        }
        
        public static CTBookView parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBookView)getTypeLoader().parse(sr, CTBookView.type, options);
        }
        
        public static CTBookView parse(final Node node) throws XmlException {
            return (CTBookView)getTypeLoader().parse(node, CTBookView.type, null);
        }
        
        public static CTBookView parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBookView)getTypeLoader().parse(node, CTBookView.type, options);
        }
        
        private Factory() {
        }
    }
}
