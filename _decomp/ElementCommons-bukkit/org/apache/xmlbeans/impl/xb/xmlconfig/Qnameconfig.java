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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlQName;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface Qnameconfig extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("qnameconfig463ftype");
    
    QName getName();
    
    XmlQName xgetName();
    
    boolean isSetName();
    
    void setName(final QName p0);
    
    void xsetName(final XmlQName p0);
    
    void unsetName();
    
    String getJavaname();
    
    XmlString xgetJavaname();
    
    boolean isSetJavaname();
    
    void setJavaname(final String p0);
    
    void xsetJavaname(final XmlString p0);
    
    void unsetJavaname();
    
    List getTarget();
    
    Qnametargetlist xgetTarget();
    
    boolean isSetTarget();
    
    void setTarget(final List p0);
    
    void xsetTarget(final Qnametargetlist p0);
    
    void unsetTarget();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static Qnameconfig newInstance() {
            return (Qnameconfig)getTypeLoader().newInstance(Qnameconfig.type, null);
        }
        
        public static Qnameconfig newInstance(final XmlOptions options) {
            return (Qnameconfig)getTypeLoader().newInstance(Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final String xmlAsString) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(xmlAsString, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(xmlAsString, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final File file) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(file, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(file, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final URL u) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(u, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(u, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final InputStream is) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(is, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(is, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final Reader r) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(r, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (Qnameconfig)getTypeLoader().parse(r, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final XMLStreamReader sr) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(sr, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(sr, Qnameconfig.type, options);
        }
        
        public static Qnameconfig parse(final Node node) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(node, Qnameconfig.type, null);
        }
        
        public static Qnameconfig parse(final Node node, final XmlOptions options) throws XmlException {
            return (Qnameconfig)getTypeLoader().parse(node, Qnameconfig.type, options);
        }
        
        private Factory() {
        }
    }
}
