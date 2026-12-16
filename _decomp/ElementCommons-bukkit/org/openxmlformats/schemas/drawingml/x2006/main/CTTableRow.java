// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTTableRow extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablerow4ac7type");
    
    List<CTTableCell> getTcList();
    
    CTTableCell[] getTcArray();
    
    CTTableCell getTcArray(final int p0);
    
    int sizeOfTcArray();
    
    void setTcArray(final CTTableCell[] p0);
    
    void setTcArray(final int p0, final CTTableCell p1);
    
    CTTableCell insertNewTc(final int p0);
    
    CTTableCell addNewTc();
    
    void removeTc(final int p0);
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    Object getH();
    
    STCoordinate xgetH();
    
    void setH(final Object p0);
    
    void xsetH(final STCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableRow newInstance() {
            return (CTTableRow)getTypeLoader().newInstance(CTTableRow.type, null);
        }
        
        public static CTTableRow newInstance(final XmlOptions options) {
            return (CTTableRow)getTypeLoader().newInstance(CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final String xmlAsString) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(xmlAsString, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(xmlAsString, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final File file) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(file, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(file, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final URL u) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(u, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(u, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final InputStream is) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(is, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(is, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final Reader r) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(r, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableRow)getTypeLoader().parse(r, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(sr, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(sr, CTTableRow.type, options);
        }
        
        public static CTTableRow parse(final Node node) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(node, CTTableRow.type, null);
        }
        
        public static CTTableRow parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableRow)getTypeLoader().parse(node, CTTableRow.type, options);
        }
        
        private Factory() {
        }
    }
}
