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

public interface CTSheets extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheets49fdtype");
    
    List<CTSheet> getSheetList();
    
    CTSheet[] getSheetArray();
    
    CTSheet getSheetArray(final int p0);
    
    int sizeOfSheetArray();
    
    void setSheetArray(final CTSheet[] p0);
    
    void setSheetArray(final int p0, final CTSheet p1);
    
    CTSheet insertNewSheet(final int p0);
    
    CTSheet addNewSheet();
    
    void removeSheet(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheets newInstance() {
            return (CTSheets)getTypeLoader().newInstance(CTSheets.type, null);
        }
        
        public static CTSheets newInstance(final XmlOptions options) {
            return (CTSheets)getTypeLoader().newInstance(CTSheets.type, options);
        }
        
        public static CTSheets parse(final String xmlAsString) throws XmlException {
            return (CTSheets)getTypeLoader().parse(xmlAsString, CTSheets.type, null);
        }
        
        public static CTSheets parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheets)getTypeLoader().parse(xmlAsString, CTSheets.type, options);
        }
        
        public static CTSheets parse(final File file) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(file, CTSheets.type, null);
        }
        
        public static CTSheets parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(file, CTSheets.type, options);
        }
        
        public static CTSheets parse(final URL u) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(u, CTSheets.type, null);
        }
        
        public static CTSheets parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(u, CTSheets.type, options);
        }
        
        public static CTSheets parse(final InputStream is) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(is, CTSheets.type, null);
        }
        
        public static CTSheets parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(is, CTSheets.type, options);
        }
        
        public static CTSheets parse(final Reader r) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(r, CTSheets.type, null);
        }
        
        public static CTSheets parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheets)getTypeLoader().parse(r, CTSheets.type, options);
        }
        
        public static CTSheets parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheets)getTypeLoader().parse(sr, CTSheets.type, null);
        }
        
        public static CTSheets parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheets)getTypeLoader().parse(sr, CTSheets.type, options);
        }
        
        public static CTSheets parse(final Node node) throws XmlException {
            return (CTSheets)getTypeLoader().parse(node, CTSheets.type, null);
        }
        
        public static CTSheets parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheets)getTypeLoader().parse(node, CTSheets.type, options);
        }
        
        private Factory() {
        }
    }
}
