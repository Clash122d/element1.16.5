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
import org.apache.xmlbeans.XmlString;

public interface STCellRef extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcellrefe4e0type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCellRef newValue(final Object obj) {
            return (STCellRef)STCellRef.type.newValue(obj);
        }
        
        public static STCellRef newInstance() {
            return (STCellRef)getTypeLoader().newInstance(STCellRef.type, null);
        }
        
        public static STCellRef newInstance(final XmlOptions options) {
            return (STCellRef)getTypeLoader().newInstance(STCellRef.type, options);
        }
        
        public static STCellRef parse(final String xmlAsString) throws XmlException {
            return (STCellRef)getTypeLoader().parse(xmlAsString, STCellRef.type, null);
        }
        
        public static STCellRef parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCellRef)getTypeLoader().parse(xmlAsString, STCellRef.type, options);
        }
        
        public static STCellRef parse(final File file) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(file, STCellRef.type, null);
        }
        
        public static STCellRef parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(file, STCellRef.type, options);
        }
        
        public static STCellRef parse(final URL u) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(u, STCellRef.type, null);
        }
        
        public static STCellRef parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(u, STCellRef.type, options);
        }
        
        public static STCellRef parse(final InputStream is) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(is, STCellRef.type, null);
        }
        
        public static STCellRef parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(is, STCellRef.type, options);
        }
        
        public static STCellRef parse(final Reader r) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(r, STCellRef.type, null);
        }
        
        public static STCellRef parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCellRef)getTypeLoader().parse(r, STCellRef.type, options);
        }
        
        public static STCellRef parse(final XMLStreamReader sr) throws XmlException {
            return (STCellRef)getTypeLoader().parse(sr, STCellRef.type, null);
        }
        
        public static STCellRef parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCellRef)getTypeLoader().parse(sr, STCellRef.type, options);
        }
        
        public static STCellRef parse(final Node node) throws XmlException {
            return (STCellRef)getTypeLoader().parse(node, STCellRef.type, null);
        }
        
        public static STCellRef parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCellRef)getTypeLoader().parse(node, STCellRef.type, options);
        }
        
        private Factory() {
        }
    }
}
