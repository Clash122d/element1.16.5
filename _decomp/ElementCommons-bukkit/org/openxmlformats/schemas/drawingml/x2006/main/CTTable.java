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

public interface CTTable extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttable5f3ftype");
    
    CTTableProperties getTblPr();
    
    boolean isSetTblPr();
    
    void setTblPr(final CTTableProperties p0);
    
    CTTableProperties addNewTblPr();
    
    void unsetTblPr();
    
    CTTableGrid getTblGrid();
    
    void setTblGrid(final CTTableGrid p0);
    
    CTTableGrid addNewTblGrid();
    
    List<CTTableRow> getTrList();
    
    CTTableRow[] getTrArray();
    
    CTTableRow getTrArray(final int p0);
    
    int sizeOfTrArray();
    
    void setTrArray(final CTTableRow[] p0);
    
    void setTrArray(final int p0, final CTTableRow p1);
    
    CTTableRow insertNewTr(final int p0);
    
    CTTableRow addNewTr();
    
    void removeTr(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTable newInstance() {
            return (CTTable)getTypeLoader().newInstance(CTTable.type, null);
        }
        
        public static CTTable newInstance(final XmlOptions options) {
            return (CTTable)getTypeLoader().newInstance(CTTable.type, options);
        }
        
        public static CTTable parse(final String xmlAsString) throws XmlException {
            return (CTTable)getTypeLoader().parse(xmlAsString, CTTable.type, null);
        }
        
        public static CTTable parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTable)getTypeLoader().parse(xmlAsString, CTTable.type, options);
        }
        
        public static CTTable parse(final File file) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(file, CTTable.type, null);
        }
        
        public static CTTable parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(file, CTTable.type, options);
        }
        
        public static CTTable parse(final URL u) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(u, CTTable.type, null);
        }
        
        public static CTTable parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(u, CTTable.type, options);
        }
        
        public static CTTable parse(final InputStream is) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(is, CTTable.type, null);
        }
        
        public static CTTable parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(is, CTTable.type, options);
        }
        
        public static CTTable parse(final Reader r) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(r, CTTable.type, null);
        }
        
        public static CTTable parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTable)getTypeLoader().parse(r, CTTable.type, options);
        }
        
        public static CTTable parse(final XMLStreamReader sr) throws XmlException {
            return (CTTable)getTypeLoader().parse(sr, CTTable.type, null);
        }
        
        public static CTTable parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTable)getTypeLoader().parse(sr, CTTable.type, options);
        }
        
        public static CTTable parse(final Node node) throws XmlException {
            return (CTTable)getTypeLoader().parse(node, CTTable.type, null);
        }
        
        public static CTTable parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTable)getTypeLoader().parse(node, CTTable.type, options);
        }
        
        private Factory() {
        }
    }
}
