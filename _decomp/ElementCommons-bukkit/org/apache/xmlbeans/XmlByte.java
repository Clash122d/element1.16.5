// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans;

import javax.xml.stream.XMLStreamReader;
import org.w3c.dom.Node;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;

public interface XmlByte extends XmlShort
{
    public static final SchemaType type = XmlBeans.getBuiltinTypeSystem().typeForHandle("_BI_byte");
    
    byte getByteValue();
    
    void setByteValue(final byte p0);
    
    public static final class Factory
    {
        static XmlByte newInstance() {
            return (XmlByte)XmlBeans.getContextTypeLoader().newInstance(XmlByte.type, null);
        }
        
        static XmlByte newInstance(final XmlOptions options) {
            return (XmlByte)XmlBeans.getContextTypeLoader().newInstance(XmlByte.type, options);
        }
        
        static XmlByte newValue(final Object obj) {
            return (XmlByte)XmlByte.type.newValue(obj);
        }
        
        static XmlByte parse(final String s) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(s, XmlByte.type, null);
        }
        
        static XmlByte parse(final String s, final XmlOptions options) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(s, XmlByte.type, options);
        }
        
        static XmlByte parse(final File f) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(f, XmlByte.type, null);
        }
        
        static XmlByte parse(final File f, final XmlOptions options) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(f, XmlByte.type, options);
        }
        
        static XmlByte parse(final URL u) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(u, XmlByte.type, null);
        }
        
        static XmlByte parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(u, XmlByte.type, options);
        }
        
        static XmlByte parse(final InputStream is) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(is, XmlByte.type, null);
        }
        
        static XmlByte parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(is, XmlByte.type, options);
        }
        
        static XmlByte parse(final Reader r) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(r, XmlByte.type, null);
        }
        
        static XmlByte parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(r, XmlByte.type, options);
        }
        
        static XmlByte parse(final Node node) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(node, XmlByte.type, null);
        }
        
        static XmlByte parse(final Node node, final XmlOptions options) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(node, XmlByte.type, options);
        }
        
        static XmlByte parse(final XMLStreamReader xsr) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(xsr, XmlByte.type, null);
        }
        
        static XmlByte parse(final XMLStreamReader xsr, final XmlOptions options) throws XmlException {
            return (XmlByte)XmlBeans.getContextTypeLoader().parse(xsr, XmlByte.type, options);
        }
        
        private Factory() {
        }
    }
}
