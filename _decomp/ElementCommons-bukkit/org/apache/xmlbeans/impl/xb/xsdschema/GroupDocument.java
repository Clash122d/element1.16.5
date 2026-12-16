// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface GroupDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("group6eb6doctype");
    
    NamedGroup getGroup();
    
    void setGroup(final NamedGroup p0);
    
    NamedGroup addNewGroup();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static GroupDocument newInstance() {
            return (GroupDocument)getTypeLoader().newInstance(GroupDocument.type, null);
        }
        
        public static GroupDocument newInstance(final XmlOptions options) {
            return (GroupDocument)getTypeLoader().newInstance(GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final String xmlAsString) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(xmlAsString, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(xmlAsString, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final File file) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(file, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(file, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final URL u) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(u, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(u, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final InputStream is) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(is, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(is, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final Reader r) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(r, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (GroupDocument)getTypeLoader().parse(r, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final XMLStreamReader sr) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(sr, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(sr, GroupDocument.type, options);
        }
        
        public static GroupDocument parse(final Node node) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(node, GroupDocument.type, null);
        }
        
        public static GroupDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (GroupDocument)getTypeLoader().parse(node, GroupDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
