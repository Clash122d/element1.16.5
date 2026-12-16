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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSdtEndPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtendprbc6etype");
    
    List<CTRPr> getRPrList();
    
    CTRPr[] getRPrArray();
    
    CTRPr getRPrArray(final int p0);
    
    int sizeOfRPrArray();
    
    void setRPrArray(final CTRPr[] p0);
    
    void setRPrArray(final int p0, final CTRPr p1);
    
    CTRPr insertNewRPr(final int p0);
    
    CTRPr addNewRPr();
    
    void removeRPr(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtEndPr newInstance() {
            return (CTSdtEndPr)getTypeLoader().newInstance(CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr newInstance(final XmlOptions options) {
            return (CTSdtEndPr)getTypeLoader().newInstance(CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final String xmlAsString) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(xmlAsString, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(xmlAsString, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final File file) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(file, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(file, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final URL u) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(u, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(u, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(is, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(is, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final Reader r) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(r, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtEndPr)getTypeLoader().parse(r, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(sr, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(sr, CTSdtEndPr.type, options);
        }
        
        public static CTSdtEndPr parse(final Node node) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(node, CTSdtEndPr.type, null);
        }
        
        public static CTSdtEndPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtEndPr)getTypeLoader().parse(node, CTSdtEndPr.type, options);
        }
        
        private Factory() {
        }
    }
}
