// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTTblGridBase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblgridbasea11dtype");
    
    List<CTTblGridCol> getGridColList();
    
    CTTblGridCol[] getGridColArray();
    
    CTTblGridCol getGridColArray(final int p0);
    
    int sizeOfGridColArray();
    
    void setGridColArray(final CTTblGridCol[] p0);
    
    void setGridColArray(final int p0, final CTTblGridCol p1);
    
    CTTblGridCol insertNewGridCol(final int p0);
    
    CTTblGridCol addNewGridCol();
    
    void removeGridCol(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblGridBase newInstance() {
            return (CTTblGridBase)getTypeLoader().newInstance(CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase newInstance(final XmlOptions options) {
            return (CTTblGridBase)getTypeLoader().newInstance(CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final String xmlAsString) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(xmlAsString, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(xmlAsString, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final File file) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(file, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(file, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final URL u) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(u, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(u, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final InputStream is) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(is, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(is, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final Reader r) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(r, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridBase)getTypeLoader().parse(r, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(sr, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(sr, CTTblGridBase.type, options);
        }
        
        public static CTTblGridBase parse(final Node node) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(node, CTTblGridBase.type, null);
        }
        
        public static CTTblGridBase parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblGridBase)getTypeLoader().parse(node, CTTblGridBase.type, options);
        }
        
        private Factory() {
        }
    }
}
