// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTitle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttitleb54etype");
    
    CTTx getTx();
    
    boolean isSetTx();
    
    void setTx(final CTTx p0);
    
    CTTx addNewTx();
    
    void unsetTx();
    
    CTLayout getLayout();
    
    boolean isSetLayout();
    
    void setLayout(final CTLayout p0);
    
    CTLayout addNewLayout();
    
    void unsetLayout();
    
    CTBoolean getOverlay();
    
    boolean isSetOverlay();
    
    void setOverlay(final CTBoolean p0);
    
    CTBoolean addNewOverlay();
    
    void unsetOverlay();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTTextBody getTxPr();
    
    boolean isSetTxPr();
    
    void setTxPr(final CTTextBody p0);
    
    CTTextBody addNewTxPr();
    
    void unsetTxPr();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTitle newInstance() {
            return (CTTitle)getTypeLoader().newInstance(CTTitle.type, null);
        }
        
        public static CTTitle newInstance(final XmlOptions options) {
            return (CTTitle)getTypeLoader().newInstance(CTTitle.type, options);
        }
        
        public static CTTitle parse(final String xmlAsString) throws XmlException {
            return (CTTitle)getTypeLoader().parse(xmlAsString, CTTitle.type, null);
        }
        
        public static CTTitle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTitle)getTypeLoader().parse(xmlAsString, CTTitle.type, options);
        }
        
        public static CTTitle parse(final File file) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(file, CTTitle.type, null);
        }
        
        public static CTTitle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(file, CTTitle.type, options);
        }
        
        public static CTTitle parse(final URL u) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(u, CTTitle.type, null);
        }
        
        public static CTTitle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(u, CTTitle.type, options);
        }
        
        public static CTTitle parse(final InputStream is) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(is, CTTitle.type, null);
        }
        
        public static CTTitle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(is, CTTitle.type, options);
        }
        
        public static CTTitle parse(final Reader r) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(r, CTTitle.type, null);
        }
        
        public static CTTitle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTitle)getTypeLoader().parse(r, CTTitle.type, options);
        }
        
        public static CTTitle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTitle)getTypeLoader().parse(sr, CTTitle.type, null);
        }
        
        public static CTTitle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTitle)getTypeLoader().parse(sr, CTTitle.type, options);
        }
        
        public static CTTitle parse(final Node node) throws XmlException {
            return (CTTitle)getTypeLoader().parse(node, CTTitle.type, null);
        }
        
        public static CTTitle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTitle)getTypeLoader().parse(node, CTTitle.type, options);
        }
        
        private Factory() {
        }
    }
}
