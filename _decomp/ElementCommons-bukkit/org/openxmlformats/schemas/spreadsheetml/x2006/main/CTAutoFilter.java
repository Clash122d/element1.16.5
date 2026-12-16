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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAutoFilter extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctautofiltera8d0type");
    
    List<CTFilterColumn> getFilterColumnList();
    
    CTFilterColumn[] getFilterColumnArray();
    
    CTFilterColumn getFilterColumnArray(final int p0);
    
    int sizeOfFilterColumnArray();
    
    void setFilterColumnArray(final CTFilterColumn[] p0);
    
    void setFilterColumnArray(final int p0, final CTFilterColumn p1);
    
    CTFilterColumn insertNewFilterColumn(final int p0);
    
    CTFilterColumn addNewFilterColumn();
    
    void removeFilterColumn(final int p0);
    
    CTSortState getSortState();
    
    boolean isSetSortState();
    
    void setSortState(final CTSortState p0);
    
    CTSortState addNewSortState();
    
    void unsetSortState();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getRef();
    
    STRef xgetRef();
    
    boolean isSetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    void unsetRef();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAutoFilter newInstance() {
            return (CTAutoFilter)getTypeLoader().newInstance(CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter newInstance(final XmlOptions options) {
            return (CTAutoFilter)getTypeLoader().newInstance(CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final String xmlAsString) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(xmlAsString, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(xmlAsString, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final File file) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(file, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(file, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final URL u) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(u, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(u, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final InputStream is) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(is, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(is, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final Reader r) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(r, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAutoFilter)getTypeLoader().parse(r, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final XMLStreamReader sr) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(sr, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(sr, CTAutoFilter.type, options);
        }
        
        public static CTAutoFilter parse(final Node node) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(node, CTAutoFilter.type, null);
        }
        
        public static CTAutoFilter parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAutoFilter)getTypeLoader().parse(node, CTAutoFilter.type, options);
        }
        
        private Factory() {
        }
    }
}
