// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.XmlInteger;

public interface STUnqualifiedPercentage extends XmlInteger
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stunqualifiedpercentage47e5type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STUnqualifiedPercentage newValue(final Object obj) {
            return (STUnqualifiedPercentage)STUnqualifiedPercentage.type.newValue(obj);
        }
        
        public static STUnqualifiedPercentage newInstance() {
            return (STUnqualifiedPercentage)getTypeLoader().newInstance(STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage newInstance(final XmlOptions options) {
            return (STUnqualifiedPercentage)getTypeLoader().newInstance(STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final String xmlAsString) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(xmlAsString, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(xmlAsString, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final File file) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(file, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(file, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final URL u) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(u, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(u, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final InputStream is) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(is, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(is, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final Reader r) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(r, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(r, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final XMLStreamReader sr) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(sr, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(sr, STUnqualifiedPercentage.type, options);
        }
        
        public static STUnqualifiedPercentage parse(final Node node) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(node, STUnqualifiedPercentage.type, null);
        }
        
        public static STUnqualifiedPercentage parse(final Node node, final XmlOptions options) throws XmlException {
            return (STUnqualifiedPercentage)getTypeLoader().parse(node, STUnqualifiedPercentage.type, options);
        }
        
        private Factory() {
        }
    }
}
