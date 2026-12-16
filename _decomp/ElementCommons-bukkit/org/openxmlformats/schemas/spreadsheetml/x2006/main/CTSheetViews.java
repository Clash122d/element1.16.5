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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSheetViews extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetviewsb918type");
    
    List<CTSheetView> getSheetViewList();
    
    CTSheetView[] getSheetViewArray();
    
    CTSheetView getSheetViewArray(final int p0);
    
    int sizeOfSheetViewArray();
    
    void setSheetViewArray(final CTSheetView[] p0);
    
    void setSheetViewArray(final int p0, final CTSheetView p1);
    
    CTSheetView insertNewSheetView(final int p0);
    
    CTSheetView addNewSheetView();
    
    void removeSheetView(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetViews newInstance() {
            return (CTSheetViews)getTypeLoader().newInstance(CTSheetViews.type, null);
        }
        
        public static CTSheetViews newInstance(final XmlOptions options) {
            return (CTSheetViews)getTypeLoader().newInstance(CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final String xmlAsString) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(xmlAsString, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(xmlAsString, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final File file) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(file, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(file, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final URL u) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(u, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(u, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(is, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(is, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final Reader r) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(r, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetViews)getTypeLoader().parse(r, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(sr, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(sr, CTSheetViews.type, options);
        }
        
        public static CTSheetViews parse(final Node node) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(node, CTSheetViews.type, null);
        }
        
        public static CTSheetViews parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetViews)getTypeLoader().parse(node, CTSheetViews.type, options);
        }
        
        private Factory() {
        }
    }
}
