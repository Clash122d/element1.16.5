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

public interface CTBookViews extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbookviewsb864type");
    
    List<CTBookView> getWorkbookViewList();
    
    CTBookView[] getWorkbookViewArray();
    
    CTBookView getWorkbookViewArray(final int p0);
    
    int sizeOfWorkbookViewArray();
    
    void setWorkbookViewArray(final CTBookView[] p0);
    
    void setWorkbookViewArray(final int p0, final CTBookView p1);
    
    CTBookView insertNewWorkbookView(final int p0);
    
    CTBookView addNewWorkbookView();
    
    void removeWorkbookView(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBookViews newInstance() {
            return (CTBookViews)getTypeLoader().newInstance(CTBookViews.type, null);
        }
        
        public static CTBookViews newInstance(final XmlOptions options) {
            return (CTBookViews)getTypeLoader().newInstance(CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final String xmlAsString) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(xmlAsString, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(xmlAsString, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final File file) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(file, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(file, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final URL u) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(u, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(u, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final InputStream is) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(is, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(is, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final Reader r) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(r, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBookViews)getTypeLoader().parse(r, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final XMLStreamReader sr) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(sr, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(sr, CTBookViews.type, options);
        }
        
        public static CTBookViews parse(final Node node) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(node, CTBookViews.type, null);
        }
        
        public static CTBookViews parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBookViews)getTypeLoader().parse(node, CTBookViews.type, options);
        }
        
        private Factory() {
        }
    }
}
