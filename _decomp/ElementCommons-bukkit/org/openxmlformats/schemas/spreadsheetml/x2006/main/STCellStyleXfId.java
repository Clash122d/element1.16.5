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
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STCellStyleXfId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcellstylexfid70c7type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STCellStyleXfId newValue(final Object obj) {
            return (STCellStyleXfId)STCellStyleXfId.type.newValue(obj);
        }
        
        public static STCellStyleXfId newInstance() {
            return (STCellStyleXfId)getTypeLoader().newInstance(STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId newInstance(final XmlOptions options) {
            return (STCellStyleXfId)getTypeLoader().newInstance(STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final String xmlAsString) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(xmlAsString, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(xmlAsString, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final File file) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(file, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(file, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final URL u) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(u, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(u, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final InputStream is) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(is, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(is, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final Reader r) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(r, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STCellStyleXfId)getTypeLoader().parse(r, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final XMLStreamReader sr) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(sr, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(sr, STCellStyleXfId.type, options);
        }
        
        public static STCellStyleXfId parse(final Node node) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(node, STCellStyleXfId.type, null);
        }
        
        public static STCellStyleXfId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STCellStyleXfId)getTypeLoader().parse(node, STCellStyleXfId.type, options);
        }
        
        private Factory() {
        }
    }
}
