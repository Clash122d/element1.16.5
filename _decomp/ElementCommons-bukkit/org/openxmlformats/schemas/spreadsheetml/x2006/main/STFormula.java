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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;

public interface STFormula extends STXstring
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stformula7e35type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFormula newValue(final Object obj) {
            return (STFormula)STFormula.type.newValue(obj);
        }
        
        public static STFormula newInstance() {
            return (STFormula)getTypeLoader().newInstance(STFormula.type, null);
        }
        
        public static STFormula newInstance(final XmlOptions options) {
            return (STFormula)getTypeLoader().newInstance(STFormula.type, options);
        }
        
        public static STFormula parse(final String xmlAsString) throws XmlException {
            return (STFormula)getTypeLoader().parse(xmlAsString, STFormula.type, null);
        }
        
        public static STFormula parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFormula)getTypeLoader().parse(xmlAsString, STFormula.type, options);
        }
        
        public static STFormula parse(final File file) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(file, STFormula.type, null);
        }
        
        public static STFormula parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(file, STFormula.type, options);
        }
        
        public static STFormula parse(final URL u) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(u, STFormula.type, null);
        }
        
        public static STFormula parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(u, STFormula.type, options);
        }
        
        public static STFormula parse(final InputStream is) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(is, STFormula.type, null);
        }
        
        public static STFormula parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(is, STFormula.type, options);
        }
        
        public static STFormula parse(final Reader r) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(r, STFormula.type, null);
        }
        
        public static STFormula parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFormula)getTypeLoader().parse(r, STFormula.type, options);
        }
        
        public static STFormula parse(final XMLStreamReader sr) throws XmlException {
            return (STFormula)getTypeLoader().parse(sr, STFormula.type, null);
        }
        
        public static STFormula parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFormula)getTypeLoader().parse(sr, STFormula.type, options);
        }
        
        public static STFormula parse(final Node node) throws XmlException {
            return (STFormula)getTypeLoader().parse(node, STFormula.type, null);
        }
        
        public static STFormula parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFormula)getTypeLoader().parse(node, STFormula.type, options);
        }
        
        private Factory() {
        }
    }
}
