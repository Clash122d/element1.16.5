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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface MastersType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("masterstypeaebatype");
    
    List<MasterType> getMasterList();
    
    MasterType[] getMasterArray();
    
    MasterType getMasterArray(final int p0);
    
    int sizeOfMasterArray();
    
    void setMasterArray(final MasterType[] p0);
    
    void setMasterArray(final int p0, final MasterType p1);
    
    MasterType insertNewMaster(final int p0);
    
    MasterType addNewMaster();
    
    void removeMaster(final int p0);
    
    List<MasterShortcutType> getMasterShortcutList();
    
    MasterShortcutType[] getMasterShortcutArray();
    
    MasterShortcutType getMasterShortcutArray(final int p0);
    
    int sizeOfMasterShortcutArray();
    
    void setMasterShortcutArray(final MasterShortcutType[] p0);
    
    void setMasterShortcutArray(final int p0, final MasterShortcutType p1);
    
    MasterShortcutType insertNewMasterShortcut(final int p0);
    
    MasterShortcutType addNewMasterShortcut();
    
    void removeMasterShortcut(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static MastersType newInstance() {
            return (MastersType)getTypeLoader().newInstance(MastersType.type, null);
        }
        
        public static MastersType newInstance(final XmlOptions options) {
            return (MastersType)getTypeLoader().newInstance(MastersType.type, options);
        }
        
        public static MastersType parse(final String xmlAsString) throws XmlException {
            return (MastersType)getTypeLoader().parse(xmlAsString, MastersType.type, null);
        }
        
        public static MastersType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (MastersType)getTypeLoader().parse(xmlAsString, MastersType.type, options);
        }
        
        public static MastersType parse(final File file) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(file, MastersType.type, null);
        }
        
        public static MastersType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(file, MastersType.type, options);
        }
        
        public static MastersType parse(final URL u) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(u, MastersType.type, null);
        }
        
        public static MastersType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(u, MastersType.type, options);
        }
        
        public static MastersType parse(final InputStream is) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(is, MastersType.type, null);
        }
        
        public static MastersType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(is, MastersType.type, options);
        }
        
        public static MastersType parse(final Reader r) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(r, MastersType.type, null);
        }
        
        public static MastersType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (MastersType)getTypeLoader().parse(r, MastersType.type, options);
        }
        
        public static MastersType parse(final XMLStreamReader sr) throws XmlException {
            return (MastersType)getTypeLoader().parse(sr, MastersType.type, null);
        }
        
        public static MastersType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (MastersType)getTypeLoader().parse(sr, MastersType.type, options);
        }
        
        public static MastersType parse(final Node node) throws XmlException {
            return (MastersType)getTypeLoader().parse(node, MastersType.type, null);
        }
        
        public static MastersType parse(final Node node, final XmlOptions options) throws XmlException {
            return (MastersType)getTypeLoader().parse(node, MastersType.type, options);
        }
        
        private Factory() {
        }
    }
}
