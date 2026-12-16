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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTable extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttable736dtype");
    
    CTAutoFilter getAutoFilter();
    
    boolean isSetAutoFilter();
    
    void setAutoFilter(final CTAutoFilter p0);
    
    CTAutoFilter addNewAutoFilter();
    
    void unsetAutoFilter();
    
    CTSortState getSortState();
    
    boolean isSetSortState();
    
    void setSortState(final CTSortState p0);
    
    CTSortState addNewSortState();
    
    void unsetSortState();
    
    CTTableColumns getTableColumns();
    
    void setTableColumns(final CTTableColumns p0);
    
    CTTableColumns addNewTableColumns();
    
    CTTableStyleInfo getTableStyleInfo();
    
    boolean isSetTableStyleInfo();
    
    void setTableStyleInfo(final CTTableStyleInfo p0);
    
    CTTableStyleInfo addNewTableStyleInfo();
    
    void unsetTableStyleInfo();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    String getName();
    
    STXstring xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    void unsetName();
    
    String getDisplayName();
    
    STXstring xgetDisplayName();
    
    void setDisplayName(final String p0);
    
    void xsetDisplayName(final STXstring p0);
    
    String getComment();
    
    STXstring xgetComment();
    
    boolean isSetComment();
    
    void setComment(final String p0);
    
    void xsetComment(final STXstring p0);
    
    void unsetComment();
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    STTableType.Enum getTableType();
    
    STTableType xgetTableType();
    
    boolean isSetTableType();
    
    void setTableType(final STTableType.Enum p0);
    
    void xsetTableType(final STTableType p0);
    
    void unsetTableType();
    
    long getHeaderRowCount();
    
    XmlUnsignedInt xgetHeaderRowCount();
    
    boolean isSetHeaderRowCount();
    
    void setHeaderRowCount(final long p0);
    
    void xsetHeaderRowCount(final XmlUnsignedInt p0);
    
    void unsetHeaderRowCount();
    
    boolean getInsertRow();
    
    XmlBoolean xgetInsertRow();
    
    boolean isSetInsertRow();
    
    void setInsertRow(final boolean p0);
    
    void xsetInsertRow(final XmlBoolean p0);
    
    void unsetInsertRow();
    
    boolean getInsertRowShift();
    
    XmlBoolean xgetInsertRowShift();
    
    boolean isSetInsertRowShift();
    
    void setInsertRowShift(final boolean p0);
    
    void xsetInsertRowShift(final XmlBoolean p0);
    
    void unsetInsertRowShift();
    
    long getTotalsRowCount();
    
    XmlUnsignedInt xgetTotalsRowCount();
    
    boolean isSetTotalsRowCount();
    
    void setTotalsRowCount(final long p0);
    
    void xsetTotalsRowCount(final XmlUnsignedInt p0);
    
    void unsetTotalsRowCount();
    
    boolean getTotalsRowShown();
    
    XmlBoolean xgetTotalsRowShown();
    
    boolean isSetTotalsRowShown();
    
    void setTotalsRowShown(final boolean p0);
    
    void xsetTotalsRowShown(final XmlBoolean p0);
    
    void unsetTotalsRowShown();
    
    boolean getPublished();
    
    XmlBoolean xgetPublished();
    
    boolean isSetPublished();
    
    void setPublished(final boolean p0);
    
    void xsetPublished(final XmlBoolean p0);
    
    void unsetPublished();
    
    long getHeaderRowDxfId();
    
    STDxfId xgetHeaderRowDxfId();
    
    boolean isSetHeaderRowDxfId();
    
    void setHeaderRowDxfId(final long p0);
    
    void xsetHeaderRowDxfId(final STDxfId p0);
    
    void unsetHeaderRowDxfId();
    
    long getDataDxfId();
    
    STDxfId xgetDataDxfId();
    
    boolean isSetDataDxfId();
    
    void setDataDxfId(final long p0);
    
    void xsetDataDxfId(final STDxfId p0);
    
    void unsetDataDxfId();
    
    long getTotalsRowDxfId();
    
    STDxfId xgetTotalsRowDxfId();
    
    boolean isSetTotalsRowDxfId();
    
    void setTotalsRowDxfId(final long p0);
    
    void xsetTotalsRowDxfId(final STDxfId p0);
    
    void unsetTotalsRowDxfId();
    
    long getHeaderRowBorderDxfId();
    
    STDxfId xgetHeaderRowBorderDxfId();
    
    boolean isSetHeaderRowBorderDxfId();
    
    void setHeaderRowBorderDxfId(final long p0);
    
    void xsetHeaderRowBorderDxfId(final STDxfId p0);
    
    void unsetHeaderRowBorderDxfId();
    
    long getTableBorderDxfId();
    
    STDxfId xgetTableBorderDxfId();
    
    boolean isSetTableBorderDxfId();
    
    void setTableBorderDxfId(final long p0);
    
    void xsetTableBorderDxfId(final STDxfId p0);
    
    void unsetTableBorderDxfId();
    
    long getTotalsRowBorderDxfId();
    
    STDxfId xgetTotalsRowBorderDxfId();
    
    boolean isSetTotalsRowBorderDxfId();
    
    void setTotalsRowBorderDxfId(final long p0);
    
    void xsetTotalsRowBorderDxfId(final STDxfId p0);
    
    void unsetTotalsRowBorderDxfId();
    
    String getHeaderRowCellStyle();
    
    STXstring xgetHeaderRowCellStyle();
    
    boolean isSetHeaderRowCellStyle();
    
    void setHeaderRowCellStyle(final String p0);
    
    void xsetHeaderRowCellStyle(final STXstring p0);
    
    void unsetHeaderRowCellStyle();
    
    String getDataCellStyle();
    
    STXstring xgetDataCellStyle();
    
    boolean isSetDataCellStyle();
    
    void setDataCellStyle(final String p0);
    
    void xsetDataCellStyle(final STXstring p0);
    
    void unsetDataCellStyle();
    
    String getTotalsRowCellStyle();
    
    STXstring xgetTotalsRowCellStyle();
    
    boolean isSetTotalsRowCellStyle();
    
    void setTotalsRowCellStyle(final String p0);
    
    void xsetTotalsRowCellStyle(final STXstring p0);
    
    void unsetTotalsRowCellStyle();
    
    long getConnectionId();
    
    XmlUnsignedInt xgetConnectionId();
    
    boolean isSetConnectionId();
    
    void setConnectionId(final long p0);
    
    void xsetConnectionId(final XmlUnsignedInt p0);
    
    void unsetConnectionId();
    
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
