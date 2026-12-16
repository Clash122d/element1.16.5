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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableColumn extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablecolumn08a3type");
    
    CTTableFormula getCalculatedColumnFormula();
    
    boolean isSetCalculatedColumnFormula();
    
    void setCalculatedColumnFormula(final CTTableFormula p0);
    
    CTTableFormula addNewCalculatedColumnFormula();
    
    void unsetCalculatedColumnFormula();
    
    CTTableFormula getTotalsRowFormula();
    
    boolean isSetTotalsRowFormula();
    
    void setTotalsRowFormula(final CTTableFormula p0);
    
    CTTableFormula addNewTotalsRowFormula();
    
    void unsetTotalsRowFormula();
    
    CTXmlColumnPr getXmlColumnPr();
    
    boolean isSetXmlColumnPr();
    
    void setXmlColumnPr(final CTXmlColumnPr p0);
    
    CTXmlColumnPr addNewXmlColumnPr();
    
    void unsetXmlColumnPr();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    String getUniqueName();
    
    STXstring xgetUniqueName();
    
    boolean isSetUniqueName();
    
    void setUniqueName(final String p0);
    
    void xsetUniqueName(final STXstring p0);
    
    void unsetUniqueName();
    
    String getName();
    
    STXstring xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    STTotalsRowFunction.Enum getTotalsRowFunction();
    
    STTotalsRowFunction xgetTotalsRowFunction();
    
    boolean isSetTotalsRowFunction();
    
    void setTotalsRowFunction(final STTotalsRowFunction.Enum p0);
    
    void xsetTotalsRowFunction(final STTotalsRowFunction p0);
    
    void unsetTotalsRowFunction();
    
    String getTotalsRowLabel();
    
    STXstring xgetTotalsRowLabel();
    
    boolean isSetTotalsRowLabel();
    
    void setTotalsRowLabel(final String p0);
    
    void xsetTotalsRowLabel(final STXstring p0);
    
    void unsetTotalsRowLabel();
    
    long getQueryTableFieldId();
    
    XmlUnsignedInt xgetQueryTableFieldId();
    
    boolean isSetQueryTableFieldId();
    
    void setQueryTableFieldId(final long p0);
    
    void xsetQueryTableFieldId(final XmlUnsignedInt p0);
    
    void unsetQueryTableFieldId();
    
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
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableColumn newInstance() {
            return (CTTableColumn)getTypeLoader().newInstance(CTTableColumn.type, null);
        }
        
        public static CTTableColumn newInstance(final XmlOptions options) {
            return (CTTableColumn)getTypeLoader().newInstance(CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final String xmlAsString) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(xmlAsString, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(xmlAsString, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final File file) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(file, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(file, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final URL u) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(u, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(u, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final InputStream is) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(is, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(is, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final Reader r) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(r, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableColumn)getTypeLoader().parse(r, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(sr, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(sr, CTTableColumn.type, options);
        }
        
        public static CTTableColumn parse(final Node node) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(node, CTTableColumn.type, null);
        }
        
        public static CTTableColumn parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableColumn)getTypeLoader().parse(node, CTTableColumn.type, options);
        }
        
        private Factory() {
        }
    }
}
