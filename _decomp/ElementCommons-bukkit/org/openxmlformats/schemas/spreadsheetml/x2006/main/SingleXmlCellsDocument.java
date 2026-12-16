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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface SingleXmlCellsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("singlexmlcells33bfdoctype");
    
    CTSingleXmlCells getSingleXmlCells();
    
    void setSingleXmlCells(final CTSingleXmlCells p0);
    
    CTSingleXmlCells addNewSingleXmlCells();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SingleXmlCellsDocument newInstance() {
            return (SingleXmlCellsDocument)getTypeLoader().newInstance(SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument newInstance(final XmlOptions options) {
            return (SingleXmlCellsDocument)getTypeLoader().newInstance(SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final String xmlAsString) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(xmlAsString, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(xmlAsString, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final File file) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(file, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(file, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final URL u) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(u, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(u, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final InputStream is) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(is, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(is, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final Reader r) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(r, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(r, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(sr, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(sr, SingleXmlCellsDocument.type, options);
        }
        
        public static SingleXmlCellsDocument parse(final Node node) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(node, SingleXmlCellsDocument.type, null);
        }
        
        public static SingleXmlCellsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SingleXmlCellsDocument)getTypeLoader().parse(node, SingleXmlCellsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
