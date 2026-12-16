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

public interface CTSdtRun extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtrun5c60type");
    
    CTSdtPr getSdtPr();
    
    boolean isSetSdtPr();
    
    void setSdtPr(final CTSdtPr p0);
    
    CTSdtPr addNewSdtPr();
    
    void unsetSdtPr();
    
    CTSdtEndPr getSdtEndPr();
    
    boolean isSetSdtEndPr();
    
    void setSdtEndPr(final CTSdtEndPr p0);
    
    CTSdtEndPr addNewSdtEndPr();
    
    void unsetSdtEndPr();
    
    CTSdtContentRun getSdtContent();
    
    boolean isSetSdtContent();
    
    void setSdtContent(final CTSdtContentRun p0);
    
    CTSdtContentRun addNewSdtContent();
    
    void unsetSdtContent();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtRun newInstance() {
            return (CTSdtRun)getTypeLoader().newInstance(CTSdtRun.type, null);
        }
        
        public static CTSdtRun newInstance(final XmlOptions options) {
            return (CTSdtRun)getTypeLoader().newInstance(CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final String xmlAsString) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(xmlAsString, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(xmlAsString, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final File file) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(file, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(file, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final URL u) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(u, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(u, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(is, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(is, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final Reader r) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(r, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtRun)getTypeLoader().parse(r, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(sr, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(sr, CTSdtRun.type, options);
        }
        
        public static CTSdtRun parse(final Node node) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(node, CTSdtRun.type, null);
        }
        
        public static CTSdtRun parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtRun)getTypeLoader().parse(node, CTSdtRun.type, options);
        }
        
        private Factory() {
        }
    }
}
