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

public interface STPositiveFixedPercentage extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivefixedpercentagee756type");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositiveFixedPercentage newValue(final Object obj) {
            return (STPositiveFixedPercentage)STPositiveFixedPercentage.type.newValue(obj);
        }
        
        public static STPositiveFixedPercentage newInstance() {
            return (STPositiveFixedPercentage)getTypeLoader().newInstance(STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage newInstance(final XmlOptions options) {
            return (STPositiveFixedPercentage)getTypeLoader().newInstance(STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final String xmlAsString) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(xmlAsString, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(xmlAsString, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final File file) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(file, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(file, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final URL u) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(u, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(u, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final InputStream is) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(is, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(is, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final Reader r) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(r, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(r, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final XMLStreamReader sr) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(sr, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(sr, STPositiveFixedPercentage.type, options);
        }
        
        public static STPositiveFixedPercentage parse(final Node node) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(node, STPositiveFixedPercentage.type, null);
        }
        
        public static STPositiveFixedPercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositiveFixedPercentage)getTypeLoader().parse(node, STPositiveFixedPercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
