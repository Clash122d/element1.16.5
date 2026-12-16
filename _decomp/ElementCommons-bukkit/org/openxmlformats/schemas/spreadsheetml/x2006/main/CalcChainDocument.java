// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CalcChainDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("calcchainfc37doctype");
    
    CTCalcChain getCalcChain();
    
    void setCalcChain(final CTCalcChain p0);
    
    CTCalcChain addNewCalcChain();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CalcChainDocument newInstance() {
            return (CalcChainDocument)getTypeLoader().newInstance(CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument newInstance(final XmlOptions options) {
            return (CalcChainDocument)getTypeLoader().newInstance(CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final String xmlAsString) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(xmlAsString, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(xmlAsString, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final File file) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(file, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(file, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final URL u) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(u, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(u, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final InputStream is) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(is, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(is, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final Reader r) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(r, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CalcChainDocument)getTypeLoader().parse(r, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final XMLStreamReader sr) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(sr, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(sr, CalcChainDocument.type, options);
        }
        
        public static CalcChainDocument parse(final Node node) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(node, CalcChainDocument.type, null);
        }
        
        public static CalcChainDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (CalcChainDocument)getTypeLoader().parse(node, CalcChainDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
