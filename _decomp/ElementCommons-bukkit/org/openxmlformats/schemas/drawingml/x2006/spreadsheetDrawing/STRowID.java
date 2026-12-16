// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.apache.xmlbeans.XmlInt;

public interface STRowID extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("strowidf4cftype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STRowID newValue(final Object obj) {
            return (STRowID)STRowID.type.newValue(obj);
        }
        
        public static STRowID newInstance() {
            return (STRowID)getTypeLoader().newInstance(STRowID.type, null);
        }
        
        public static STRowID newInstance(final XmlOptions options) {
            return (STRowID)getTypeLoader().newInstance(STRowID.type, options);
        }
        
        public static STRowID parse(final String xmlAsString) throws XmlException {
            return (STRowID)getTypeLoader().parse(xmlAsString, STRowID.type, null);
        }
        
        public static STRowID parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STRowID)getTypeLoader().parse(xmlAsString, STRowID.type, options);
        }
        
        public static STRowID parse(final File file) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(file, STRowID.type, null);
        }
        
        public static STRowID parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(file, STRowID.type, options);
        }
        
        public static STRowID parse(final URL u) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(u, STRowID.type, null);
        }
        
        public static STRowID parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(u, STRowID.type, options);
        }
        
        public static STRowID parse(final InputStream is) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(is, STRowID.type, null);
        }
        
        public static STRowID parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(is, STRowID.type, options);
        }
        
        public static STRowID parse(final Reader r) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(r, STRowID.type, null);
        }
        
        public static STRowID parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STRowID)getTypeLoader().parse(r, STRowID.type, options);
        }
        
        public static STRowID parse(final XMLStreamReader sr) throws XmlException {
            return (STRowID)getTypeLoader().parse(sr, STRowID.type, null);
        }
        
        public static STRowID parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STRowID)getTypeLoader().parse(sr, STRowID.type, options);
        }
        
        public static STRowID parse(final Node node) throws XmlException {
            return (STRowID)getTypeLoader().parse(node, STRowID.type, null);
        }
        
        public static STRowID parse(final Node node, final XmlOptions options) throws XmlException {
            return (STRowID)getTypeLoader().parse(node, STRowID.type, options);
        }
        
        private Factory() {
        }
    }
}
