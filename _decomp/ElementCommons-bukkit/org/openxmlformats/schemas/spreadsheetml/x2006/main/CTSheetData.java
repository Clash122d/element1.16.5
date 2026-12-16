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

public interface CTSheetData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetdata8408type");
    
    List<CTRow> getRowList();
    
    CTRow[] getRowArray();
    
    CTRow getRowArray(final int p0);
    
    int sizeOfRowArray();
    
    void setRowArray(final CTRow[] p0);
    
    void setRowArray(final int p0, final CTRow p1);
    
    CTRow insertNewRow(final int p0);
    
    CTRow addNewRow();
    
    void removeRow(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetData newInstance() {
            return (CTSheetData)getTypeLoader().newInstance(CTSheetData.type, null);
        }
        
        public static CTSheetData newInstance(final XmlOptions options) {
            return (CTSheetData)getTypeLoader().newInstance(CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final String xmlAsString) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(xmlAsString, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(xmlAsString, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final File file) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(file, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(file, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final URL u) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(u, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(u, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(is, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(is, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final Reader r) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(r, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetData)getTypeLoader().parse(r, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(sr, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(sr, CTSheetData.type, options);
        }
        
        public static CTSheetData parse(final Node node) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(node, CTSheetData.type, null);
        }
        
        public static CTSheetData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetData)getTypeLoader().parse(node, CTSheetData.type, options);
        }
        
        private Factory() {
        }
    }
}
