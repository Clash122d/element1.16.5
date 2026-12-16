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

public interface CTSingleXmlCells extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsinglexmlcells5a6btype");
    
    List<CTSingleXmlCell> getSingleXmlCellList();
    
    CTSingleXmlCell[] getSingleXmlCellArray();
    
    CTSingleXmlCell getSingleXmlCellArray(final int p0);
    
    int sizeOfSingleXmlCellArray();
    
    void setSingleXmlCellArray(final CTSingleXmlCell[] p0);
    
    void setSingleXmlCellArray(final int p0, final CTSingleXmlCell p1);
    
    CTSingleXmlCell insertNewSingleXmlCell(final int p0);
    
    CTSingleXmlCell addNewSingleXmlCell();
    
    void removeSingleXmlCell(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSingleXmlCells newInstance() {
            return (CTSingleXmlCells)getTypeLoader().newInstance(CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells newInstance(final XmlOptions options) {
            return (CTSingleXmlCells)getTypeLoader().newInstance(CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final String xmlAsString) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(xmlAsString, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(xmlAsString, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final File file) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(file, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(file, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final URL u) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(u, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(u, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final InputStream is) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(is, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(is, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final Reader r) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(r, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSingleXmlCells)getTypeLoader().parse(r, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final XMLStreamReader sr) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(sr, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(sr, CTSingleXmlCells.type, options);
        }
        
        public static CTSingleXmlCells parse(final Node node) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(node, CTSingleXmlCells.type, null);
        }
        
        public static CTSingleXmlCells parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSingleXmlCells)getTypeLoader().parse(node, CTSingleXmlCells.type, options);
        }
        
        private Factory() {
        }
    }
}
