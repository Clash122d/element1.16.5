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

public interface Qnametargetlist extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("qnametargetlist16actype");
    
    List getListValue();
    
    List xgetListValue();
    
    void setListValue(final List<?> p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static Qnametargetlist newValue(final Object obj) {
            return (Qnametargetlist)Qnametargetlist.type.newValue(obj);
        }
        
        public static Qnametargetlist newInstance() {
            return (Qnametargetlist)getTypeLoader().newInstance(Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist newInstance(final XmlOptions options) {
            return (Qnametargetlist)getTypeLoader().newInstance(Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final String xmlAsString) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(xmlAsString, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(xmlAsString, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final File file) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(file, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(file, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final URL u) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(u, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(u, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final InputStream is) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(is, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(is, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final Reader r) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(r, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (Qnametargetlist)getTypeLoader().parse(r, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final XMLStreamReader sr) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(sr, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(sr, Qnametargetlist.type, options);
        }
        
        public static Qnametargetlist parse(final Node node) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(node, Qnametargetlist.type, null);
        }
        
        public static Qnametargetlist parse(final Node node, final XmlOptions options) throws XmlException {
            return (Qnametargetlist)getTypeLoader().parse(node, Qnametargetlist.type, options);
        }
        
        private Factory() {
        }
    }
}
