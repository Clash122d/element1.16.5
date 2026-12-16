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
import org.apache.xmlbeans.XmlAnySimpleType;

public interface STAdjCoordinate extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stadjcoordinated920type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STAdjCoordinate newValue(final Object obj) {
            return (STAdjCoordinate)STAdjCoordinate.type.newValue(obj);
        }
        
        public static STAdjCoordinate newInstance() {
            return (STAdjCoordinate)getTypeLoader().newInstance(STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate newInstance(final XmlOptions options) {
            return (STAdjCoordinate)getTypeLoader().newInstance(STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final String xmlAsString) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(xmlAsString, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(xmlAsString, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final File file) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(file, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(file, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final URL u) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(u, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(u, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final InputStream is) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(is, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(is, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final Reader r) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(r, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STAdjCoordinate)getTypeLoader().parse(r, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final XMLStreamReader sr) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(sr, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(sr, STAdjCoordinate.type, options);
        }
        
        public static STAdjCoordinate parse(final Node node) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(node, STAdjCoordinate.type, null);
        }
        
        public static STAdjCoordinate parse(final Node node, final XmlOptions options) throws XmlException {
            return (STAdjCoordinate)getTypeLoader().parse(node, STAdjCoordinate.type, options);
        }
        
        private Factory() {
        }
    }
}
