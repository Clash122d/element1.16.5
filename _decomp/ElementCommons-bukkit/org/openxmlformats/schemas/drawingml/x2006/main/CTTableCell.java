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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablecell3ac1type");
    
    CTTextBody getTxBody();
    
    boolean isSetTxBody();
    
    void setTxBody(final CTTextBody p0);
    
    CTTextBody addNewTxBody();
    
    void unsetTxBody();
    
    CTTableCellProperties getTcPr();
    
    boolean isSetTcPr();
    
    void setTcPr(final CTTableCellProperties p0);
    
    CTTableCellProperties addNewTcPr();
    
    void unsetTcPr();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    int getRowSpan();
    
    XmlInt xgetRowSpan();
    
    boolean isSetRowSpan();
    
    void setRowSpan(final int p0);
    
    void xsetRowSpan(final XmlInt p0);
    
    void unsetRowSpan();
    
    int getGridSpan();
    
    XmlInt xgetGridSpan();
    
    boolean isSetGridSpan();
    
    void setGridSpan(final int p0);
    
    void xsetGridSpan(final XmlInt p0);
    
    void unsetGridSpan();
    
    boolean getHMerge();
    
    XmlBoolean xgetHMerge();
    
    boolean isSetHMerge();
    
    void setHMerge(final boolean p0);
    
    void xsetHMerge(final XmlBoolean p0);
    
    void unsetHMerge();
    
    boolean getVMerge();
    
    XmlBoolean xgetVMerge();
    
    boolean isSetVMerge();
    
    void setVMerge(final boolean p0);
    
    void xsetVMerge(final XmlBoolean p0);
    
    void unsetVMerge();
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableCell newInstance() {
            return (CTTableCell)getTypeLoader().newInstance(CTTableCell.type, null);
        }
        
        public static CTTableCell newInstance(final XmlOptions options) {
            return (CTTableCell)getTypeLoader().newInstance(CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final String xmlAsString) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(xmlAsString, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(xmlAsString, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final File file) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(file, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(file, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final URL u) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(u, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(u, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final InputStream is) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(is, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(is, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final Reader r) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(r, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableCell)getTypeLoader().parse(r, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(sr, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(sr, CTTableCell.type, options);
        }
        
        public static CTTableCell parse(final Node node) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(node, CTTableCell.type, null);
        }
        
        public static CTTableCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableCell)getTypeLoader().parse(node, CTTableCell.type, options);
        }
        
        private Factory() {
        }
    }
}
