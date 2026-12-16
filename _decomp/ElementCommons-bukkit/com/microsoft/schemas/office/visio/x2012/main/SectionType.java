// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SectionType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sectiontype30a6type");
    
    List<CellType> getCellList();
    
    CellType[] getCellArray();
    
    CellType getCellArray(final int p0);
    
    int sizeOfCellArray();
    
    void setCellArray(final CellType[] p0);
    
    void setCellArray(final int p0, final CellType p1);
    
    CellType insertNewCell(final int p0);
    
    CellType addNewCell();
    
    void removeCell(final int p0);
    
    List<TriggerType> getTriggerList();
    
    TriggerType[] getTriggerArray();
    
    TriggerType getTriggerArray(final int p0);
    
    int sizeOfTriggerArray();
    
    void setTriggerArray(final TriggerType[] p0);
    
    void setTriggerArray(final int p0, final TriggerType p1);
    
    TriggerType insertNewTrigger(final int p0);
    
    TriggerType addNewTrigger();
    
    void removeTrigger(final int p0);
    
    List<RowType> getRowList();
    
    RowType[] getRowArray();
    
    RowType getRowArray(final int p0);
    
    int sizeOfRowArray();
    
    void setRowArray(final RowType[] p0);
    
    void setRowArray(final int p0, final RowType p1);
    
    RowType insertNewRow(final int p0);
    
    RowType addNewRow();
    
    void removeRow(final int p0);
    
    String getN();
    
    XmlString xgetN();
    
    void setN(final String p0);
    
    void xsetN(final XmlString p0);
    
    boolean getDel();
    
    XmlBoolean xgetDel();
    
    boolean isSetDel();
    
    void setDel(final boolean p0);
    
    void xsetDel(final XmlBoolean p0);
    
    void unsetDel();
    
    long getIX();
    
    XmlUnsignedInt xgetIX();
    
    boolean isSetIX();
    
    void setIX(final long p0);
    
    void xsetIX(final XmlUnsignedInt p0);
    
    void unsetIX();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SectionType newInstance() {
            return (SectionType)getTypeLoader().newInstance(SectionType.type, null);
        }
        
        public static SectionType newInstance(final XmlOptions options) {
            return (SectionType)getTypeLoader().newInstance(SectionType.type, options);
        }
        
        public static SectionType parse(final String xmlAsString) throws XmlException {
            return (SectionType)getTypeLoader().parse(xmlAsString, SectionType.type, null);
        }
        
        public static SectionType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SectionType)getTypeLoader().parse(xmlAsString, SectionType.type, options);
        }
        
        public static SectionType parse(final File file) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(file, SectionType.type, null);
        }
        
        public static SectionType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(file, SectionType.type, options);
        }
        
        public static SectionType parse(final URL u) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(u, SectionType.type, null);
        }
        
        public static SectionType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(u, SectionType.type, options);
        }
        
        public static SectionType parse(final InputStream is) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(is, SectionType.type, null);
        }
        
        public static SectionType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(is, SectionType.type, options);
        }
        
        public static SectionType parse(final Reader r) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(r, SectionType.type, null);
        }
        
        public static SectionType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SectionType)getTypeLoader().parse(r, SectionType.type, options);
        }
        
        public static SectionType parse(final XMLStreamReader sr) throws XmlException {
            return (SectionType)getTypeLoader().parse(sr, SectionType.type, null);
        }
        
        public static SectionType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SectionType)getTypeLoader().parse(sr, SectionType.type, options);
        }
        
        public static SectionType parse(final Node node) throws XmlException {
            return (SectionType)getTypeLoader().parse(node, SectionType.type, null);
        }
        
        public static SectionType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SectionType)getTypeLoader().parse(node, SectionType.type, options);
        }
        
        private Factory() {
        }
    }
}
