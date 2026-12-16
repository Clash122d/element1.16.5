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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSheetProtection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsheetprotection22f7type");
    
    byte[] getPassword();
    
    STUnsignedShortHex xgetPassword();
    
    boolean isSetPassword();
    
    void setPassword(final byte[] p0);
    
    void xsetPassword(final STUnsignedShortHex p0);
    
    void unsetPassword();
    
    String getAlgorithmName();
    
    STXstring xgetAlgorithmName();
    
    boolean isSetAlgorithmName();
    
    void setAlgorithmName(final String p0);
    
    void xsetAlgorithmName(final STXstring p0);
    
    void unsetAlgorithmName();
    
    byte[] getHashValue();
    
    XmlBase64Binary xgetHashValue();
    
    boolean isSetHashValue();
    
    void setHashValue(final byte[] p0);
    
    void xsetHashValue(final XmlBase64Binary p0);
    
    void unsetHashValue();
    
    byte[] getSaltValue();
    
    XmlBase64Binary xgetSaltValue();
    
    boolean isSetSaltValue();
    
    void setSaltValue(final byte[] p0);
    
    void xsetSaltValue(final XmlBase64Binary p0);
    
    void unsetSaltValue();
    
    long getSpinCount();
    
    XmlUnsignedInt xgetSpinCount();
    
    boolean isSetSpinCount();
    
    void setSpinCount(final long p0);
    
    void xsetSpinCount(final XmlUnsignedInt p0);
    
    void unsetSpinCount();
    
    boolean getSheet();
    
    XmlBoolean xgetSheet();
    
    boolean isSetSheet();
    
    void setSheet(final boolean p0);
    
    void xsetSheet(final XmlBoolean p0);
    
    void unsetSheet();
    
    boolean getObjects();
    
    XmlBoolean xgetObjects();
    
    boolean isSetObjects();
    
    void setObjects(final boolean p0);
    
    void xsetObjects(final XmlBoolean p0);
    
    void unsetObjects();
    
    boolean getScenarios();
    
    XmlBoolean xgetScenarios();
    
    boolean isSetScenarios();
    
    void setScenarios(final boolean p0);
    
    void xsetScenarios(final XmlBoolean p0);
    
    void unsetScenarios();
    
    boolean getFormatCells();
    
    XmlBoolean xgetFormatCells();
    
    boolean isSetFormatCells();
    
    void setFormatCells(final boolean p0);
    
    void xsetFormatCells(final XmlBoolean p0);
    
    void unsetFormatCells();
    
    boolean getFormatColumns();
    
    XmlBoolean xgetFormatColumns();
    
    boolean isSetFormatColumns();
    
    void setFormatColumns(final boolean p0);
    
    void xsetFormatColumns(final XmlBoolean p0);
    
    void unsetFormatColumns();
    
    boolean getFormatRows();
    
    XmlBoolean xgetFormatRows();
    
    boolean isSetFormatRows();
    
    void setFormatRows(final boolean p0);
    
    void xsetFormatRows(final XmlBoolean p0);
    
    void unsetFormatRows();
    
    boolean getInsertColumns();
    
    XmlBoolean xgetInsertColumns();
    
    boolean isSetInsertColumns();
    
    void setInsertColumns(final boolean p0);
    
    void xsetInsertColumns(final XmlBoolean p0);
    
    void unsetInsertColumns();
    
    boolean getInsertRows();
    
    XmlBoolean xgetInsertRows();
    
    boolean isSetInsertRows();
    
    void setInsertRows(final boolean p0);
    
    void xsetInsertRows(final XmlBoolean p0);
    
    void unsetInsertRows();
    
    boolean getInsertHyperlinks();
    
    XmlBoolean xgetInsertHyperlinks();
    
    boolean isSetInsertHyperlinks();
    
    void setInsertHyperlinks(final boolean p0);
    
    void xsetInsertHyperlinks(final XmlBoolean p0);
    
    void unsetInsertHyperlinks();
    
    boolean getDeleteColumns();
    
    XmlBoolean xgetDeleteColumns();
    
    boolean isSetDeleteColumns();
    
    void setDeleteColumns(final boolean p0);
    
    void xsetDeleteColumns(final XmlBoolean p0);
    
    void unsetDeleteColumns();
    
    boolean getDeleteRows();
    
    XmlBoolean xgetDeleteRows();
    
    boolean isSetDeleteRows();
    
    void setDeleteRows(final boolean p0);
    
    void xsetDeleteRows(final XmlBoolean p0);
    
    void unsetDeleteRows();
    
    boolean getSelectLockedCells();
    
    XmlBoolean xgetSelectLockedCells();
    
    boolean isSetSelectLockedCells();
    
    void setSelectLockedCells(final boolean p0);
    
    void xsetSelectLockedCells(final XmlBoolean p0);
    
    void unsetSelectLockedCells();
    
    boolean getSort();
    
    XmlBoolean xgetSort();
    
    boolean isSetSort();
    
    void setSort(final boolean p0);
    
    void xsetSort(final XmlBoolean p0);
    
    void unsetSort();
    
    boolean getAutoFilter();
    
    XmlBoolean xgetAutoFilter();
    
    boolean isSetAutoFilter();
    
    void setAutoFilter(final boolean p0);
    
    void xsetAutoFilter(final XmlBoolean p0);
    
    void unsetAutoFilter();
    
    boolean getPivotTables();
    
    XmlBoolean xgetPivotTables();
    
    boolean isSetPivotTables();
    
    void setPivotTables(final boolean p0);
    
    void xsetPivotTables(final XmlBoolean p0);
    
    void unsetPivotTables();
    
    boolean getSelectUnlockedCells();
    
    XmlBoolean xgetSelectUnlockedCells();
    
    boolean isSetSelectUnlockedCells();
    
    void setSelectUnlockedCells(final boolean p0);
    
    void xsetSelectUnlockedCells(final XmlBoolean p0);
    
    void unsetSelectUnlockedCells();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSheetProtection newInstance() {
            return (CTSheetProtection)getTypeLoader().newInstance(CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection newInstance(final XmlOptions options) {
            return (CTSheetProtection)getTypeLoader().newInstance(CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final String xmlAsString) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(xmlAsString, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(xmlAsString, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final File file) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(file, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(file, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final URL u) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(u, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(u, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final InputStream is) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(is, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(is, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final Reader r) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(r, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSheetProtection)getTypeLoader().parse(r, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final XMLStreamReader sr) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(sr, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(sr, CTSheetProtection.type, options);
        }
        
        public static CTSheetProtection parse(final Node node) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(node, CTSheetProtection.type, null);
        }
        
        public static CTSheetProtection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSheetProtection)getTypeLoader().parse(node, CTSheetProtection.type, options);
        }
        
        private Factory() {
        }
    }
}
