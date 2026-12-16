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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;

public interface ShapeSheetType extends SheetType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("shapesheettype59bbtype");
    
    TextType getText();
    
    boolean isSetText();
    
    void setText(final TextType p0);
    
    TextType addNewText();
    
    void unsetText();
    
    DataType getData1();
    
    boolean isSetData1();
    
    void setData1(final DataType p0);
    
    DataType addNewData1();
    
    void unsetData1();
    
    DataType getData2();
    
    boolean isSetData2();
    
    void setData2(final DataType p0);
    
    DataType addNewData2();
    
    void unsetData2();
    
    DataType getData3();
    
    boolean isSetData3();
    
    void setData3(final DataType p0);
    
    DataType addNewData3();
    
    void unsetData3();
    
    ForeignDataType getForeignData();
    
    boolean isSetForeignData();
    
    void setForeignData(final ForeignDataType p0);
    
    ForeignDataType addNewForeignData();
    
    void unsetForeignData();
    
    ShapesType getShapes();
    
    boolean isSetShapes();
    
    void setShapes(final ShapesType p0);
    
    ShapesType addNewShapes();
    
    void unsetShapes();
    
    long getID();
    
    XmlUnsignedInt xgetID();
    
    void setID(final long p0);
    
    void xsetID(final XmlUnsignedInt p0);
    
    long getOriginalID();
    
    XmlUnsignedInt xgetOriginalID();
    
    boolean isSetOriginalID();
    
    void setOriginalID(final long p0);
    
    void xsetOriginalID(final XmlUnsignedInt p0);
    
    void unsetOriginalID();
    
    boolean getDel();
    
    XmlBoolean xgetDel();
    
    boolean isSetDel();
    
    void setDel(final boolean p0);
    
    void xsetDel(final XmlBoolean p0);
    
    void unsetDel();
    
    long getMasterShape();
    
    XmlUnsignedInt xgetMasterShape();
    
    boolean isSetMasterShape();
    
    void setMasterShape(final long p0);
    
    void xsetMasterShape(final XmlUnsignedInt p0);
    
    void unsetMasterShape();
    
    String getUniqueID();
    
    XmlString xgetUniqueID();
    
    boolean isSetUniqueID();
    
    void setUniqueID(final String p0);
    
    void xsetUniqueID(final XmlString p0);
    
    void unsetUniqueID();
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    String getNameU();
    
    XmlString xgetNameU();
    
    boolean isSetNameU();
    
    void setNameU(final String p0);
    
    void xsetNameU(final XmlString p0);
    
    void unsetNameU();
    
    boolean getIsCustomName();
    
    XmlBoolean xgetIsCustomName();
    
    boolean isSetIsCustomName();
    
    void setIsCustomName(final boolean p0);
    
    void xsetIsCustomName(final XmlBoolean p0);
    
    void unsetIsCustomName();
    
    boolean getIsCustomNameU();
    
    XmlBoolean xgetIsCustomNameU();
    
    boolean isSetIsCustomNameU();
    
    void setIsCustomNameU(final boolean p0);
    
    void xsetIsCustomNameU(final XmlBoolean p0);
    
    void unsetIsCustomNameU();
    
    long getMaster();
    
    XmlUnsignedInt xgetMaster();
    
    boolean isSetMaster();
    
    void setMaster(final long p0);
    
    void xsetMaster(final XmlUnsignedInt p0);
    
    void unsetMaster();
    
    String getType();
    
    XmlToken xgetType();
    
    boolean isSetType();
    
    void setType(final String p0);
    
    void xsetType(final XmlToken p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ShapeSheetType newInstance() {
            return (ShapeSheetType)getTypeLoader().newInstance(ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType newInstance(final XmlOptions options) {
            return (ShapeSheetType)getTypeLoader().newInstance(ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final String xmlAsString) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(xmlAsString, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(xmlAsString, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final File file) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(file, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(file, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final URL u) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(u, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(u, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final InputStream is) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(is, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(is, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final Reader r) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(r, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ShapeSheetType)getTypeLoader().parse(r, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final XMLStreamReader sr) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(sr, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(sr, ShapeSheetType.type, options);
        }
        
        public static ShapeSheetType parse(final Node node) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(node, ShapeSheetType.type, null);
        }
        
        public static ShapeSheetType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ShapeSheetType)getTypeLoader().parse(node, ShapeSheetType.type, options);
        }
        
        private Factory() {
        }
    }
}
