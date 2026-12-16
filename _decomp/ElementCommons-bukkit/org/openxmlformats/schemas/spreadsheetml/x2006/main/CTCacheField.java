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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCacheField extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcachefieldae21type");
    
    CTSharedItems getSharedItems();
    
    boolean isSetSharedItems();
    
    void setSharedItems(final CTSharedItems p0);
    
    CTSharedItems addNewSharedItems();
    
    void unsetSharedItems();
    
    CTFieldGroup getFieldGroup();
    
    boolean isSetFieldGroup();
    
    void setFieldGroup(final CTFieldGroup p0);
    
    CTFieldGroup addNewFieldGroup();
    
    void unsetFieldGroup();
    
    List<CTX> getMpMapList();
    
    CTX[] getMpMapArray();
    
    CTX getMpMapArray(final int p0);
    
    int sizeOfMpMapArray();
    
    void setMpMapArray(final CTX[] p0);
    
    void setMpMapArray(final int p0, final CTX p1);
    
    CTX insertNewMpMap(final int p0);
    
    CTX addNewMpMap();
    
    void removeMpMap(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    STXstring xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    String getCaption();
    
    STXstring xgetCaption();
    
    boolean isSetCaption();
    
    void setCaption(final String p0);
    
    void xsetCaption(final STXstring p0);
    
    void unsetCaption();
    
    String getPropertyName();
    
    STXstring xgetPropertyName();
    
    boolean isSetPropertyName();
    
    void setPropertyName(final String p0);
    
    void xsetPropertyName(final STXstring p0);
    
    void unsetPropertyName();
    
    boolean getServerField();
    
    XmlBoolean xgetServerField();
    
    boolean isSetServerField();
    
    void setServerField(final boolean p0);
    
    void xsetServerField(final XmlBoolean p0);
    
    void unsetServerField();
    
    boolean getUniqueList();
    
    XmlBoolean xgetUniqueList();
    
    boolean isSetUniqueList();
    
    void setUniqueList(final boolean p0);
    
    void xsetUniqueList(final XmlBoolean p0);
    
    void unsetUniqueList();
    
    long getNumFmtId();
    
    STNumFmtId xgetNumFmtId();
    
    boolean isSetNumFmtId();
    
    void setNumFmtId(final long p0);
    
    void xsetNumFmtId(final STNumFmtId p0);
    
    void unsetNumFmtId();
    
    String getFormula();
    
    STXstring xgetFormula();
    
    boolean isSetFormula();
    
    void setFormula(final String p0);
    
    void xsetFormula(final STXstring p0);
    
    void unsetFormula();
    
    int getSqlType();
    
    XmlInt xgetSqlType();
    
    boolean isSetSqlType();
    
    void setSqlType(final int p0);
    
    void xsetSqlType(final XmlInt p0);
    
    void unsetSqlType();
    
    int getHierarchy();
    
    XmlInt xgetHierarchy();
    
    boolean isSetHierarchy();
    
    void setHierarchy(final int p0);
    
    void xsetHierarchy(final XmlInt p0);
    
    void unsetHierarchy();
    
    long getLevel();
    
    XmlUnsignedInt xgetLevel();
    
    boolean isSetLevel();
    
    void setLevel(final long p0);
    
    void xsetLevel(final XmlUnsignedInt p0);
    
    void unsetLevel();
    
    boolean getDatabaseField();
    
    XmlBoolean xgetDatabaseField();
    
    boolean isSetDatabaseField();
    
    void setDatabaseField(final boolean p0);
    
    void xsetDatabaseField(final XmlBoolean p0);
    
    void unsetDatabaseField();
    
    long getMappingCount();
    
    XmlUnsignedInt xgetMappingCount();
    
    boolean isSetMappingCount();
    
    void setMappingCount(final long p0);
    
    void xsetMappingCount(final XmlUnsignedInt p0);
    
    void unsetMappingCount();
    
    boolean getMemberPropertyField();
    
    XmlBoolean xgetMemberPropertyField();
    
    boolean isSetMemberPropertyField();
    
    void setMemberPropertyField(final boolean p0);
    
    void xsetMemberPropertyField(final XmlBoolean p0);
    
    void unsetMemberPropertyField();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCacheField newInstance() {
            return (CTCacheField)getTypeLoader().newInstance(CTCacheField.type, null);
        }
        
        public static CTCacheField newInstance(final XmlOptions options) {
            return (CTCacheField)getTypeLoader().newInstance(CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final String xmlAsString) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(xmlAsString, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(xmlAsString, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final File file) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(file, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(file, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final URL u) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(u, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(u, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final InputStream is) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(is, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(is, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final Reader r) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(r, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCacheField)getTypeLoader().parse(r, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final XMLStreamReader sr) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(sr, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(sr, CTCacheField.type, options);
        }
        
        public static CTCacheField parse(final Node node) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(node, CTCacheField.type, null);
        }
        
        public static CTCacheField parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCacheField)getTypeLoader().parse(node, CTCacheField.type, options);
        }
        
        private Factory() {
        }
    }
}
