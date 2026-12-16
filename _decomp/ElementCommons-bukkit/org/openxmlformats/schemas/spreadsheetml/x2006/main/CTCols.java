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

public interface CTCols extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcols627ctype");
    
    List<CTCol> getColList();
    
    CTCol[] getColArray();
    
    CTCol getColArray(final int p0);
    
    int sizeOfColArray();
    
    void setColArray(final CTCol[] p0);
    
    void setColArray(final int p0, final CTCol p1);
    
    CTCol insertNewCol(final int p0);
    
    CTCol addNewCol();
    
    void removeCol(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCols newInstance() {
            return (CTCols)getTypeLoader().newInstance(CTCols.type, null);
        }
        
        public static CTCols newInstance(final XmlOptions options) {
            return (CTCols)getTypeLoader().newInstance(CTCols.type, options);
        }
        
        public static CTCols parse(final String xmlAsString) throws XmlException {
            return (CTCols)getTypeLoader().parse(xmlAsString, CTCols.type, null);
        }
        
        public static CTCols parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCols)getTypeLoader().parse(xmlAsString, CTCols.type, options);
        }
        
        public static CTCols parse(final File file) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(file, CTCols.type, null);
        }
        
        public static CTCols parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(file, CTCols.type, options);
        }
        
        public static CTCols parse(final URL u) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(u, CTCols.type, null);
        }
        
        public static CTCols parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(u, CTCols.type, options);
        }
        
        public static CTCols parse(final InputStream is) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(is, CTCols.type, null);
        }
        
        public static CTCols parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(is, CTCols.type, options);
        }
        
        public static CTCols parse(final Reader r) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(r, CTCols.type, null);
        }
        
        public static CTCols parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCols)getTypeLoader().parse(r, CTCols.type, options);
        }
        
        public static CTCols parse(final XMLStreamReader sr) throws XmlException {
            return (CTCols)getTypeLoader().parse(sr, CTCols.type, null);
        }
        
        public static CTCols parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCols)getTypeLoader().parse(sr, CTCols.type, options);
        }
        
        public static CTCols parse(final Node node) throws XmlException {
            return (CTCols)getTypeLoader().parse(node, CTCols.type, null);
        }
        
        public static CTCols parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCols)getTypeLoader().parse(node, CTCols.type, options);
        }
        
        private Factory() {
        }
    }
}
