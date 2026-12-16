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
import org.apache.xmlbeans.XmlByte;

public interface STPitchFamily extends XmlByte
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpitchfamily7765type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPitchFamily newValue(final Object obj) {
            return (STPitchFamily)STPitchFamily.type.newValue(obj);
        }
        
        public static STPitchFamily newInstance() {
            return (STPitchFamily)getTypeLoader().newInstance(STPitchFamily.type, null);
        }
        
        public static STPitchFamily newInstance(final XmlOptions options) {
            return (STPitchFamily)getTypeLoader().newInstance(STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final String xmlAsString) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(xmlAsString, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(xmlAsString, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final File file) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(file, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(file, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final URL u) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(u, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(u, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final InputStream is) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(is, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(is, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final Reader r) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(r, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPitchFamily)getTypeLoader().parse(r, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final XMLStreamReader sr) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(sr, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(sr, STPitchFamily.type, options);
        }
        
        public static STPitchFamily parse(final Node node) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(node, STPitchFamily.type, null);
        }
        
        public static STPitchFamily parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPitchFamily)getTypeLoader().parse(node, STPitchFamily.type, options);
        }
        
        private Factory() {
        }
    }
}
