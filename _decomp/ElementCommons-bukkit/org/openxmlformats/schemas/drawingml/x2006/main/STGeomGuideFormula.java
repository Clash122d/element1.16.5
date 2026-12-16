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
import org.apache.xmlbeans.XmlString;

public interface STGeomGuideFormula extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stgeomguideformula4b51type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STGeomGuideFormula newValue(final Object obj) {
            return (STGeomGuideFormula)STGeomGuideFormula.type.newValue(obj);
        }
        
        public static STGeomGuideFormula newInstance() {
            return (STGeomGuideFormula)getTypeLoader().newInstance(STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula newInstance(final XmlOptions options) {
            return (STGeomGuideFormula)getTypeLoader().newInstance(STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final String xmlAsString) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(xmlAsString, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(xmlAsString, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final File file) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(file, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(file, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final URL u) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(u, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(u, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final InputStream is) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(is, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(is, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final Reader r) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(r, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STGeomGuideFormula)getTypeLoader().parse(r, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final XMLStreamReader sr) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(sr, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(sr, STGeomGuideFormula.type, options);
        }
        
        public static STGeomGuideFormula parse(final Node node) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(node, STGeomGuideFormula.type, null);
        }
        
        public static STGeomGuideFormula parse(final Node node, final XmlOptions options) throws XmlException {
            return (STGeomGuideFormula)getTypeLoader().parse(node, STGeomGuideFormula.type, options);
        }
        
        private Factory() {
        }
    }
}
