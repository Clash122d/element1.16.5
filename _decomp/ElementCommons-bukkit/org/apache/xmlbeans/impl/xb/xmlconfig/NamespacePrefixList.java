// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xmlconfig;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLCONFIG.TypeSystemHolder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface NamespacePrefixList extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("namespaceprefixlistec0ctype");
    
    List getListValue();
    
    List xgetListValue();
    
    void setListValue(final List<?> p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static NamespacePrefixList newValue(final Object obj) {
            return (NamespacePrefixList)NamespacePrefixList.type.newValue(obj);
        }
        
        public static NamespacePrefixList newInstance() {
            return (NamespacePrefixList)getTypeLoader().newInstance(NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList newInstance(final XmlOptions options) {
            return (NamespacePrefixList)getTypeLoader().newInstance(NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final String xmlAsString) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(xmlAsString, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(xmlAsString, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final File file) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(file, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(file, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final URL u) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(u, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(u, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final InputStream is) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(is, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(is, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final Reader r) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(r, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NamespacePrefixList)getTypeLoader().parse(r, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final XMLStreamReader sr) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(sr, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(sr, NamespacePrefixList.type, options);
        }
        
        public static NamespacePrefixList parse(final Node node) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(node, NamespacePrefixList.type, null);
        }
        
        public static NamespacePrefixList parse(final Node node, final XmlOptions options) throws XmlException {
            return (NamespacePrefixList)getTypeLoader().parse(node, NamespacePrefixList.type, options);
        }
        
        private Factory() {
        }
    }
}
