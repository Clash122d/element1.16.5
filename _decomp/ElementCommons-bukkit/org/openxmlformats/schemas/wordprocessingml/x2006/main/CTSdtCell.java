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

public interface CTSdtCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsdtcell626dtype");
    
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
    
    CTSdtContentCell getSdtContent();
    
    boolean isSetSdtContent();
    
    void setSdtContent(final CTSdtContentCell p0);
    
    CTSdtContentCell addNewSdtContent();
    
    void unsetSdtContent();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSdtCell newInstance() {
            return (CTSdtCell)getTypeLoader().newInstance(CTSdtCell.type, null);
        }
        
        public static CTSdtCell newInstance(final XmlOptions options) {
            return (CTSdtCell)getTypeLoader().newInstance(CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final String xmlAsString) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(xmlAsString, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(xmlAsString, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final File file) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(file, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(file, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final URL u) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(u, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(u, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final InputStream is) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(is, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(is, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final Reader r) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(r, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSdtCell)getTypeLoader().parse(r, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(sr, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(sr, CTSdtCell.type, options);
        }
        
        public static CTSdtCell parse(final Node node) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(node, CTSdtCell.type, null);
        }
        
        public static CTSdtCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSdtCell)getTypeLoader().parse(node, CTSdtCell.type, options);
        }
        
        private Factory() {
        }
    }
}
