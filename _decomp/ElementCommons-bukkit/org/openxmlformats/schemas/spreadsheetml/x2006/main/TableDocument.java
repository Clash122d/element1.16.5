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

public interface TableDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("table0b99doctype");
    
    CTTable getTable();
    
    void setTable(final CTTable p0);
    
    CTTable addNewTable();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TableDocument newInstance() {
            return (TableDocument)getTypeLoader().newInstance(TableDocument.type, null);
        }
        
        public static TableDocument newInstance(final XmlOptions options) {
            return (TableDocument)getTypeLoader().newInstance(TableDocument.type, options);
        }
        
        public static TableDocument parse(final String xmlAsString) throws XmlException {
            return (TableDocument)getTypeLoader().parse(xmlAsString, TableDocument.type, null);
        }
        
        public static TableDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TableDocument)getTypeLoader().parse(xmlAsString, TableDocument.type, options);
        }
        
        public static TableDocument parse(final File file) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(file, TableDocument.type, null);
        }
        
        public static TableDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(file, TableDocument.type, options);
        }
        
        public static TableDocument parse(final URL u) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(u, TableDocument.type, null);
        }
        
        public static TableDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(u, TableDocument.type, options);
        }
        
        public static TableDocument parse(final InputStream is) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(is, TableDocument.type, null);
        }
        
        public static TableDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(is, TableDocument.type, options);
        }
        
        public static TableDocument parse(final Reader r) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(r, TableDocument.type, null);
        }
        
        public static TableDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TableDocument)getTypeLoader().parse(r, TableDocument.type, options);
        }
        
        public static TableDocument parse(final XMLStreamReader sr) throws XmlException {
            return (TableDocument)getTypeLoader().parse(sr, TableDocument.type, null);
        }
        
        public static TableDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TableDocument)getTypeLoader().parse(sr, TableDocument.type, options);
        }
        
        public static TableDocument parse(final Node node) throws XmlException {
            return (TableDocument)getTypeLoader().parse(node, TableDocument.type, null);
        }
        
        public static TableDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (TableDocument)getTypeLoader().parse(node, TableDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
