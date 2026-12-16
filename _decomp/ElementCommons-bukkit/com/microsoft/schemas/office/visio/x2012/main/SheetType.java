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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SheetType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sheettype25actype");
    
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
    
    List<SectionType> getSectionList();
    
    SectionType[] getSectionArray();
    
    SectionType getSectionArray(final int p0);
    
    int sizeOfSectionArray();
    
    void setSectionArray(final SectionType[] p0);
    
    void setSectionArray(final int p0, final SectionType p1);
    
    SectionType insertNewSection(final int p0);
    
    SectionType addNewSection();
    
    void removeSection(final int p0);
    
    long getLineStyle();
    
    XmlUnsignedInt xgetLineStyle();
    
    boolean isSetLineStyle();
    
    void setLineStyle(final long p0);
    
    void xsetLineStyle(final XmlUnsignedInt p0);
    
    void unsetLineStyle();
    
    long getFillStyle();
    
    XmlUnsignedInt xgetFillStyle();
    
    boolean isSetFillStyle();
    
    void setFillStyle(final long p0);
    
    void xsetFillStyle(final XmlUnsignedInt p0);
    
    void unsetFillStyle();
    
    long getTextStyle();
    
    XmlUnsignedInt xgetTextStyle();
    
    boolean isSetTextStyle();
    
    void setTextStyle(final long p0);
    
    void xsetTextStyle(final XmlUnsignedInt p0);
    
    void unsetTextStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SheetType parse(final String xmlAsString) throws XmlException {
            return (SheetType)getTypeLoader().parse(xmlAsString, SheetType.type, null);
        }
        
        public static SheetType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SheetType)getTypeLoader().parse(xmlAsString, SheetType.type, options);
        }
        
        public static SheetType parse(final File file) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(file, SheetType.type, null);
        }
        
        public static SheetType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(file, SheetType.type, options);
        }
        
        public static SheetType parse(final URL u) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(u, SheetType.type, null);
        }
        
        public static SheetType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(u, SheetType.type, options);
        }
        
        public static SheetType parse(final InputStream is) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(is, SheetType.type, null);
        }
        
        public static SheetType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(is, SheetType.type, options);
        }
        
        public static SheetType parse(final Reader r) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(r, SheetType.type, null);
        }
        
        public static SheetType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SheetType)getTypeLoader().parse(r, SheetType.type, options);
        }
        
        public static SheetType parse(final XMLStreamReader sr) throws XmlException {
            return (SheetType)getTypeLoader().parse(sr, SheetType.type, null);
        }
        
        public static SheetType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SheetType)getTypeLoader().parse(sr, SheetType.type, options);
        }
        
        public static SheetType parse(final Node node) throws XmlException {
            return (SheetType)getTypeLoader().parse(node, SheetType.type, null);
        }
        
        public static SheetType parse(final Node node, final XmlOptions options) throws XmlException {
            return (SheetType)getTypeLoader().parse(node, SheetType.type, options);
        }
        
        private Factory() {
        }
    }
}
