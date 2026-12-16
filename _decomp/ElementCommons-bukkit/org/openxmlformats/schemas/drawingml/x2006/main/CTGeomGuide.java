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
import org.apache.xmlbeans.XmlObject;

public interface CTGeomGuide extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgeomguidef191type");
    
    String getName();
    
    STGeomGuideName xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STGeomGuideName p0);
    
    String getFmla();
    
    STGeomGuideFormula xgetFmla();
    
    void setFmla(final String p0);
    
    void xsetFmla(final STGeomGuideFormula p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGeomGuide newInstance() {
            return (CTGeomGuide)getTypeLoader().newInstance(CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide newInstance(final XmlOptions options) {
            return (CTGeomGuide)getTypeLoader().newInstance(CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final String xmlAsString) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(xmlAsString, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(xmlAsString, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final File file) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(file, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(file, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final URL u) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(u, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(u, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final InputStream is) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(is, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(is, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final Reader r) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(r, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuide)getTypeLoader().parse(r, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final XMLStreamReader sr) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(sr, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(sr, CTGeomGuide.type, options);
        }
        
        public static CTGeomGuide parse(final Node node) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(node, CTGeomGuide.type, null);
        }
        
        public static CTGeomGuide parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGeomGuide)getTypeLoader().parse(node, CTGeomGuide.type, options);
        }
        
        private Factory() {
        }
    }
}
