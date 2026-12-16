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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface RowType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("rowtype03d1type");
    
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
    
    String getN();
    
    XmlString xgetN();
    
    boolean isSetN();
    
    void setN(final String p0);
    
    void xsetN(final XmlString p0);
    
    void unsetN();
    
    String getLocalName();
    
    XmlString xgetLocalName();
    
    boolean isSetLocalName();
    
    void setLocalName(final String p0);
    
    void xsetLocalName(final XmlString p0);
    
    void unsetLocalName();
    
    long getIX();
    
    XmlUnsignedInt xgetIX();
    
    boolean isSetIX();
    
    void setIX(final long p0);
    
    void xsetIX(final XmlUnsignedInt p0);
    
    void unsetIX();
    
    String getT();
    
    XmlString xgetT();
    
    boolean isSetT();
    
    void setT(final String p0);
    
    void xsetT(final XmlString p0);
    
    void unsetT();
    
    boolean getDel();
    
    XmlBoolean xgetDel();
    
    boolean isSetDel();
    
    void setDel(final boolean p0);
    
    void xsetDel(final XmlBoolean p0);
    
    void unsetDel();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static RowType newInstance() {
            return (RowType)getTypeLoader().newInstance(RowType.type, null);
        }
        
        public static RowType newInstance(final XmlOptions options) {
            return (RowType)getTypeLoader().newInstance(RowType.type, options);
        }
        
        public static RowType parse(final String xmlAsString) throws XmlException {
            return (RowType)getTypeLoader().parse(xmlAsString, RowType.type, null);
        }
        
        public static RowType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (RowType)getTypeLoader().parse(xmlAsString, RowType.type, options);
        }
        
        public static RowType parse(final File file) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(file, RowType.type, null);
        }
        
        public static RowType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(file, RowType.type, options);
        }
        
        public static RowType parse(final URL u) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(u, RowType.type, null);
        }
        
        public static RowType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(u, RowType.type, options);
        }
        
        public static RowType parse(final InputStream is) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(is, RowType.type, null);
        }
        
        public static RowType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(is, RowType.type, options);
        }
        
        public static RowType parse(final Reader r) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(r, RowType.type, null);
        }
        
        public static RowType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (RowType)getTypeLoader().parse(r, RowType.type, options);
        }
        
        public static RowType parse(final XMLStreamReader sr) throws XmlException {
            return (RowType)getTypeLoader().parse(sr, RowType.type, null);
        }
        
        public static RowType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (RowType)getTypeLoader().parse(sr, RowType.type, options);
        }
        
        public static RowType parse(final Node node) throws XmlException {
            return (RowType)getTypeLoader().parse(node, RowType.type, null);
        }
        
        public static RowType parse(final Node node, final XmlOptions options) throws XmlException {
            return (RowType)getTypeLoader().parse(node, RowType.type, options);
        }
        
        private Factory() {
        }
    }
}
