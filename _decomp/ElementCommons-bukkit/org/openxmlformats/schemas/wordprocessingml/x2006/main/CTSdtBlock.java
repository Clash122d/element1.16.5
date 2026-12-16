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

public interface CTSdtBlock extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtblock221etype");
    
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
    
    CTSdtContentBlock getSdtContent();
    
    boolean isSetSdtContent();
    
    void setSdtContent(final CTSdtContentBlock p0);
    
    CTSdtContentBlock addNewSdtContent();
    
    void unsetSdtContent();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtBlock newInstance() {
            return (CTSdtBlock)getTypeLoader().newInstance(CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock newInstance(final XmlOptions options) {
            return (CTSdtBlock)getTypeLoader().newInstance(CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final String xmlAsString) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(xmlAsString, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(xmlAsString, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final File file) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(file, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(file, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final URL u) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(u, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(u, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(is, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(is, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final Reader r) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(r, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtBlock)getTypeLoader().parse(r, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(sr, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(sr, CTSdtBlock.type, options);
        }
        
        public static CTSdtBlock parse(final Node node) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(node, CTSdtBlock.type, null);
        }
        
        public static CTSdtBlock parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtBlock)getTypeLoader().parse(node, CTSdtBlock.type, options);
        }
        
        private Factory() {
        }
    }
}
