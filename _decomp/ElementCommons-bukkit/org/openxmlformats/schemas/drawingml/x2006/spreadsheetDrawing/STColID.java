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

public interface STColID extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stcolidb7f5type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STColID newValue(final Object obj) {
            return (STColID)STColID.type.newValue(obj);
        }
        
        public static STColID newInstance() {
            return (STColID)getTypeLoader().newInstance(STColID.type, null);
        }
        
        public static STColID newInstance(final XmlOptions options) {
            return (STColID)getTypeLoader().newInstance(STColID.type, options);
        }
        
        public static STColID parse(final String xmlAsString) throws XmlException {
            return (STColID)getTypeLoader().parse(xmlAsString, STColID.type, null);
        }
        
        public static STColID parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STColID)getTypeLoader().parse(xmlAsString, STColID.type, options);
        }
        
        public static STColID parse(final File file) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(file, STColID.type, null);
        }
        
        public static STColID parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(file, STColID.type, options);
        }
        
        public static STColID parse(final URL u) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(u, STColID.type, null);
        }
        
        public static STColID parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(u, STColID.type, options);
        }
        
        public static STColID parse(final InputStream is) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(is, STColID.type, null);
        }
        
        public static STColID parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(is, STColID.type, options);
        }
        
        public static STColID parse(final Reader r) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(r, STColID.type, null);
        }
        
        public static STColID parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STColID)getTypeLoader().parse(r, STColID.type, options);
        }
        
        public static STColID parse(final XMLStreamReader sr) throws XmlException {
            return (STColID)getTypeLoader().parse(sr, STColID.type, null);
        }
        
        public static STColID parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STColID)getTypeLoader().parse(sr, STColID.type, options);
        }
        
        public static STColID parse(final Node node) throws XmlException {
            return (STColID)getTypeLoader().parse(node, STColID.type, null);
        }
        
        public static STColID parse(final Node node, final XmlOptions options) throws XmlException {
            return (STColID)getTypeLoader().parse(node, STColID.type, options);
        }
        
        private Factory() {
        }
    }
}
