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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTStylesheet extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctstylesheet4257type");
    
    CTNumFmts getNumFmts();
    
    boolean isSetNumFmts();
    
    void setNumFmts(final CTNumFmts p0);
    
    CTNumFmts addNewNumFmts();
    
    void unsetNumFmts();
    
    CTFonts getFonts();
    
    boolean isSetFonts();
    
    void setFonts(final CTFonts p0);
    
    CTFonts addNewFonts();
    
    void unsetFonts();
    
    CTFills getFills();
    
    boolean isSetFills();
    
    void setFills(final CTFills p0);
    
    CTFills addNewFills();
    
    void unsetFills();
    
    CTBorders getBorders();
    
    boolean isSetBorders();
    
    void setBorders(final CTBorders p0);
    
    CTBorders addNewBorders();
    
    void unsetBorders();
    
    CTCellStyleXfs getCellStyleXfs();
    
    boolean isSetCellStyleXfs();
    
    void setCellStyleXfs(final CTCellStyleXfs p0);
    
    CTCellStyleXfs addNewCellStyleXfs();
    
    void unsetCellStyleXfs();
    
    CTCellXfs getCellXfs();
    
    boolean isSetCellXfs();
    
    void setCellXfs(final CTCellXfs p0);
    
    CTCellXfs addNewCellXfs();
    
    void unsetCellXfs();
    
    CTCellStyles getCellStyles();
    
    boolean isSetCellStyles();
    
    void setCellStyles(final CTCellStyles p0);
    
    CTCellStyles addNewCellStyles();
    
    void unsetCellStyles();
    
    CTDxfs getDxfs();
    
    boolean isSetDxfs();
    
    void setDxfs(final CTDxfs p0);
    
    CTDxfs addNewDxfs();
    
    void unsetDxfs();
    
    CTTableStyles getTableStyles();
    
    boolean isSetTableStyles();
    
    void setTableStyles(final CTTableStyles p0);
    
    CTTableStyles addNewTableStyles();
    
    void unsetTableStyles();
    
    CTColors getColors();
    
    boolean isSetColors();
    
    void setColors(final CTColors p0);
    
    CTColors addNewColors();
    
    void unsetColors();
    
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
        
        public static CTStylesheet newInstance() {
            return (CTStylesheet)getTypeLoader().newInstance(CTStylesheet.type, null);
        }
        
        public static CTStylesheet newInstance(final XmlOptions options) {
            return (CTStylesheet)getTypeLoader().newInstance(CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final String xmlAsString) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(xmlAsString, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(xmlAsString, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final File file) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(file, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(file, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final URL u) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(u, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(u, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final InputStream is) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(is, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(is, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final Reader r) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(r, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTStylesheet)getTypeLoader().parse(r, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final XMLStreamReader sr) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(sr, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(sr, CTStylesheet.type, options);
        }
        
        public static CTStylesheet parse(final Node node) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(node, CTStylesheet.type, null);
        }
        
        public static CTStylesheet parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTStylesheet)getTypeLoader().parse(node, CTStylesheet.type, options);
        }
        
        private Factory() {
        }
    }
}
