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

public interface STFixedPercentage extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stfixedpercentagef0cftype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STFixedPercentage newValue(final Object obj) {
            return (STFixedPercentage)STFixedPercentage.type.newValue(obj);
        }
        
        public static STFixedPercentage newInstance() {
            return (STFixedPercentage)getTypeLoader().newInstance(STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage newInstance(final XmlOptions options) {
            return (STFixedPercentage)getTypeLoader().newInstance(STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final String xmlAsString) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(xmlAsString, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(xmlAsString, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final File file) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(file, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(file, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final URL u) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(u, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(u, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final InputStream is) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(is, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(is, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final Reader r) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(r, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STFixedPercentage)getTypeLoader().parse(r, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final XMLStreamReader sr) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(sr, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(sr, STFixedPercentage.type, options);
        }
        
        public static STFixedPercentage parse(final Node node) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(node, STFixedPercentage.type, null);
        }
        
        public static STFixedPercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (STFixedPercentage)getTypeLoader().parse(node, STFixedPercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
