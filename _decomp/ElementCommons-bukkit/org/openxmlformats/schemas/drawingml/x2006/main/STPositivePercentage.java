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

public interface STPositivePercentage extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpositivepercentagedb9etype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPositivePercentage newValue(final Object obj) {
            return (STPositivePercentage)STPositivePercentage.type.newValue(obj);
        }
        
        public static STPositivePercentage newInstance() {
            return (STPositivePercentage)getTypeLoader().newInstance(STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage newInstance(final XmlOptions options) {
            return (STPositivePercentage)getTypeLoader().newInstance(STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final String xmlAsString) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(xmlAsString, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(xmlAsString, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final File file) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(file, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(file, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final URL u) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(u, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(u, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final InputStream is) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(is, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(is, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final Reader r) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(r, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPositivePercentage)getTypeLoader().parse(r, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final XMLStreamReader sr) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(sr, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(sr, STPositivePercentage.type, options);
        }
        
        public static STPositivePercentage parse(final Node node) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(node, STPositivePercentage.type, null);
        }
        
        public static STPositivePercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPositivePercentage)getTypeLoader().parse(node, STPositivePercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
