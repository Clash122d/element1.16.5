// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlObject;

public interface CTTLTimeNodeParallel extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttltimenodeparallelf917type");
    
    CTTLCommonTimeNodeData getCTn();
    
    void setCTn(final CTTLCommonTimeNodeData p0);
    
    CTTLCommonTimeNodeData addNewCTn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLTimeNodeParallel newInstance() {
            return (CTTLTimeNodeParallel)getTypeLoader().newInstance(CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel newInstance(final XmlOptions options) {
            return (CTTLTimeNodeParallel)getTypeLoader().newInstance(CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final String xmlAsString) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(xmlAsString, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(xmlAsString, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final File file) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(file, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(file, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final URL u) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(u, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(u, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final InputStream is) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(is, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(is, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final Reader r) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(r, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(r, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(sr, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(sr, CTTLTimeNodeParallel.type, options);
        }
        
        public static CTTLTimeNodeParallel parse(final Node node) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(node, CTTLTimeNodeParallel.type, null);
        }
        
        public static CTTLTimeNodeParallel parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLTimeNodeParallel)getTypeLoader().parse(node, CTTLTimeNodeParallel.type, options);
        }
        
        private Factory() {
        }
    }
}
