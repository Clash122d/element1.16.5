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
import org.apache.xmlbeans.XmlUnsignedShort;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface MasterType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("mastertype2d97type");
    
    PageSheetType getPageSheet();
    
    boolean isSetPageSheet();
    
    void setPageSheet(final PageSheetType p0);
    
    PageSheetType addNewPageSheet();
    
    void unsetPageSheet();
    
    RelType getRel();
    
    void setRel(final RelType p0);
    
    RelType addNewRel();
    
    IconType getIcon();
    
    boolean isSetIcon();
    
    void setIcon(final IconType p0);
    
    IconType addNewIcon();
    
    void unsetIcon();
    
    long getID();
    
    XmlUnsignedInt xgetID();
    
    void setID(final long p0);
    
    void xsetID(final XmlUnsignedInt p0);
    
    String getBaseID();
    
    XmlString xgetBaseID();
    
    boolean isSetBaseID();
    
    void setBaseID(final String p0);
    
    void xsetBaseID(final XmlString p0);
    
    void unsetBaseID();
    
    String getUniqueID();
    
    XmlString xgetUniqueID();
    
    boolean isSetUniqueID();
    
    void setUniqueID(final String p0);
    
    void xsetUniqueID(final XmlString p0);
    
    void unsetUniqueID();
    
    boolean getMatchByName();
    
    XmlBoolean xgetMatchByName();
    
    boolean isSetMatchByName();
    
    void setMatchByName(final boolean p0);
    
    void xsetMatchByName(final XmlBoolean p0);
    
    void unsetMatchByName();
    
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
    
    int getIconSize();
    
    XmlUnsignedShort xgetIconSize();
    
    boolean isSetIconSize();
    
    void setIconSize(final int p0);
    
    void xsetIconSize(final XmlUnsignedShort p0);
    
    void unsetIconSize();
    
    int getPatternFlags();
    
    XmlUnsignedShort xgetPatternFlags();
    
    boolean isSetPatternFlags();
    
    void setPatternFlags(final int p0);
    
    void xsetPatternFlags(final XmlUnsignedShort p0);
    
    void unsetPatternFlags();
    
    String getPrompt();
    
    XmlString xgetPrompt();
    
    boolean isSetPrompt();
    
    void setPrompt(final String p0);
    
    void xsetPrompt(final XmlString p0);
    
    void unsetPrompt();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    boolean getIconUpdate();
    
    XmlBoolean xgetIconUpdate();
    
    boolean isSetIconUpdate();
    
    void setIconUpdate(final boolean p0);
    
    void xsetIconUpdate(final XmlBoolean p0);
    
    void unsetIconUpdate();
    
    int getAlignName();
    
    XmlUnsignedShort xgetAlignName();
    
    boolean isSetAlignName();
    
    void setAlignName(final int p0);
    
    void xsetAlignName(final XmlUnsignedShort p0);
    
    void unsetAlignName();
    
    int getMasterType();
    
    XmlUnsignedShort xgetMasterType();
    
    boolean isSetMasterType();
    
    void setMasterType(final int p0);
    
    void xsetMasterType(final XmlUnsignedShort p0);
    
    void unsetMasterType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MasterType newInstance() {
            return (MasterType)getTypeLoader().newInstance(MasterType.type, null);
        }
        
        public static MasterType newInstance(final XmlOptions options) {
            return (MasterType)getTypeLoader().newInstance(MasterType.type, options);
        }
        
        public static MasterType parse(final String xmlAsString) throws XmlException {
            return (MasterType)getTypeLoader().parse(xmlAsString, MasterType.type, null);
        }
        
        public static MasterType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MasterType)getTypeLoader().parse(xmlAsString, MasterType.type, options);
        }
        
        public static MasterType parse(final File file) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(file, MasterType.type, null);
        }
        
        public static MasterType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(file, MasterType.type, options);
        }
        
        public static MasterType parse(final URL u) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(u, MasterType.type, null);
        }
        
        public static MasterType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(u, MasterType.type, options);
        }
        
        public static MasterType parse(final InputStream is) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(is, MasterType.type, null);
        }
        
        public static MasterType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(is, MasterType.type, options);
        }
        
        public static MasterType parse(final Reader r) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(r, MasterType.type, null);
        }
        
        public static MasterType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MasterType)getTypeLoader().parse(r, MasterType.type, options);
        }
        
        public static MasterType parse(final XMLStreamReader sr) throws XmlException {
            return (MasterType)getTypeLoader().parse(sr, MasterType.type, null);
        }
        
        public static MasterType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MasterType)getTypeLoader().parse(sr, MasterType.type, options);
        }
        
        public static MasterType parse(final Node node) throws XmlException {
            return (MasterType)getTypeLoader().parse(node, MasterType.type, null);
        }
        
        public static MasterType parse(final Node node, final XmlOptions options) throws XmlException {
            return (MasterType)getTypeLoader().parse(node, MasterType.type, options);
        }
        
        private Factory() {
        }
    }
}
