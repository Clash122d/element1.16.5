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
import org.apache.xmlbeans.XmlObject;

public interface CTRPrDefault extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrprdefault5ebbtype");
    
    CTRPr getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTRPr p0);
    
    CTRPr addNewRPr();
    
    void unsetRPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRPrDefault newInstance() {
            return (CTRPrDefault)getTypeLoader().newInstance(CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault newInstance(final XmlOptions options) {
            return (CTRPrDefault)getTypeLoader().newInstance(CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final String xmlAsString) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(xmlAsString, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(xmlAsString, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final File file) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(file, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(file, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final URL u) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(u, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(u, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final InputStream is) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(is, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(is, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final Reader r) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(r, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRPrDefault)getTypeLoader().parse(r, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final XMLStreamReader sr) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(sr, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(sr, CTRPrDefault.type, options);
        }
        
        public static CTRPrDefault parse(final Node node) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(node, CTRPrDefault.type, null);
        }
        
        public static CTRPrDefault parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRPrDefault)getTypeLoader().parse(node, CTRPrDefault.type, options);
        }
        
        private Factory() {
        }
    }
}
