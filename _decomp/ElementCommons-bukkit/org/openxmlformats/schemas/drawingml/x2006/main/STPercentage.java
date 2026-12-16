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

public interface STPercentage extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpercentage0a85type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPercentage newValue(final Object obj) {
            return (STPercentage)STPercentage.type.newValue(obj);
        }
        
        public static STPercentage newInstance() {
            return (STPercentage)getTypeLoader().newInstance(STPercentage.type, null);
        }
        
        public static STPercentage newInstance(final XmlOptions options) {
            return (STPercentage)getTypeLoader().newInstance(STPercentage.type, options);
        }
        
        public static STPercentage parse(final String xmlAsString) throws XmlException {
            return (STPercentage)getTypeLoader().parse(xmlAsString, STPercentage.type, null);
        }
        
        public static STPercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPercentage)getTypeLoader().parse(xmlAsString, STPercentage.type, options);
        }
        
        public static STPercentage parse(final File file) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(file, STPercentage.type, null);
        }
        
        public static STPercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(file, STPercentage.type, options);
        }
        
        public static STPercentage parse(final URL u) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(u, STPercentage.type, null);
        }
        
        public static STPercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(u, STPercentage.type, options);
        }
        
        public static STPercentage parse(final InputStream is) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(is, STPercentage.type, null);
        }
        
        public static STPercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(is, STPercentage.type, options);
        }
        
        public static STPercentage parse(final Reader r) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(r, STPercentage.type, null);
        }
        
        public static STPercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPercentage)getTypeLoader().parse(r, STPercentage.type, options);
        }
        
        public static STPercentage parse(final XMLStreamReader sr) throws XmlException {
            return (STPercentage)getTypeLoader().parse(sr, STPercentage.type, null);
        }
        
        public static STPercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPercentage)getTypeLoader().parse(sr, STPercentage.type, options);
        }
        
        public static STPercentage parse(final Node node) throws XmlException {
            return (STPercentage)getTypeLoader().parse(node, STPercentage.type, null);
        }
        
        public static STPercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPercentage)getTypeLoader().parse(node, STPercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
