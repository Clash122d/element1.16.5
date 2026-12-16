// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate32;

public interface STSlideSizeCoordinate extends STPositiveCoordinate32
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stslidesizecoordinate24b5type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STSlideSizeCoordinate newValue(final Object obj) {
            return (STSlideSizeCoordinate)STSlideSizeCoordinate.type.newValue(obj);
        }
        
        public static STSlideSizeCoordinate newInstance() {
            return (STSlideSizeCoordinate)getTypeLoader().newInstance(STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate newInstance(final XmlOptions options) {
            return (STSlideSizeCoordinate)getTypeLoader().newInstance(STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final String xmlAsString) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(xmlAsString, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(xmlAsString, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final File file) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(file, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(file, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final URL u) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(u, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(u, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final InputStream is) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(is, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(is, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final Reader r) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(r, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(r, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final XMLStreamReader sr) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(sr, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(sr, STSlideSizeCoordinate.type, options);
        }
        
        public static STSlideSizeCoordinate parse(final Node node) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(node, STSlideSizeCoordinate.type, null);
        }
        
        public static STSlideSizeCoordinate parse(final Node node, final XmlOptions options) throws XmlException {
            return (STSlideSizeCoordinate)getTypeLoader().parse(node, STSlideSizeCoordinate.type, options);
        }
        
        private Factory() {
        }
    }
}
