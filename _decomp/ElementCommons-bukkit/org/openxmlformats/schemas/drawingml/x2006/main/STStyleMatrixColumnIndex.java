// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface STStyleMatrixColumnIndex extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ststylematrixcolumnindex1755type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STStyleMatrixColumnIndex newValue(final Object obj) {
            return (STStyleMatrixColumnIndex)STStyleMatrixColumnIndex.type.newValue(obj);
        }
        
        public static STStyleMatrixColumnIndex newInstance() {
            return (STStyleMatrixColumnIndex)getTypeLoader().newInstance(STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex newInstance(final XmlOptions options) {
            return (STStyleMatrixColumnIndex)getTypeLoader().newInstance(STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final String xmlAsString) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(xmlAsString, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(xmlAsString, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final File file) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(file, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(file, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final URL u) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(u, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(u, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final InputStream is) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(is, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(is, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final Reader r) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(r, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(r, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final XMLStreamReader sr) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(sr, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(sr, STStyleMatrixColumnIndex.type, options);
        }
        
        public static STStyleMatrixColumnIndex parse(final Node node) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(node, STStyleMatrixColumnIndex.type, null);
        }
        
        public static STStyleMatrixColumnIndex parse(final Node node, final XmlOptions options) throws XmlException {
            return (STStyleMatrixColumnIndex)getTypeLoader().parse(node, STStyleMatrixColumnIndex.type, options);
        }
        
        private Factory() {
        }
    }
}
