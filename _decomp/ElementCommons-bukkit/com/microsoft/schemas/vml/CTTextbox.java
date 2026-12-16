// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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
import com.microsoft.schemas.office.office.STInsetMode;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTxbxContent;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextbox extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextboxf712type");
    
    CTTxbxContent getTxbxContent();
    
    boolean isSetTxbxContent();
    
    void setTxbxContent(final CTTxbxContent p0);
    
    CTTxbxContent addNewTxbxContent();
    
    void unsetTxbxContent();
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    String getStyle();
    
    XmlString xgetStyle();
    
    boolean isSetStyle();
    
    void setStyle(final String p0);
    
    void xsetStyle(final XmlString p0);
    
    void unsetStyle();
    
    String getInset();
    
    XmlString xgetInset();
    
    boolean isSetInset();
    
    void setInset(final String p0);
    
    void xsetInset(final XmlString p0);
    
    void unsetInset();
    
    STTrueFalse.Enum getSingleclick();
    
    STTrueFalse xgetSingleclick();
    
    boolean isSetSingleclick();
    
    void setSingleclick(final STTrueFalse.Enum p0);
    
    void xsetSingleclick(final STTrueFalse p0);
    
    void unsetSingleclick();
    
    STInsetMode.Enum getInsetmode();
    
    STInsetMode xgetInsetmode();
    
    boolean isSetInsetmode();
    
    void setInsetmode(final STInsetMode.Enum p0);
    
    void xsetInsetmode(final STInsetMode p0);
    
    void unsetInsetmode();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextbox newInstance() {
            return (CTTextbox)getTypeLoader().newInstance(CTTextbox.type, null);
        }
        
        public static CTTextbox newInstance(final XmlOptions options) {
            return (CTTextbox)getTypeLoader().newInstance(CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final String xmlAsString) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(xmlAsString, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(xmlAsString, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final File file) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(file, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(file, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final URL u) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(u, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(u, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final InputStream is) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(is, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(is, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final Reader r) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(r, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextbox)getTypeLoader().parse(r, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(sr, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(sr, CTTextbox.type, options);
        }
        
        public static CTTextbox parse(final Node node) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(node, CTTextbox.type, null);
        }
        
        public static CTTextbox parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextbox)getTypeLoader().parse(node, CTTextbox.type, options);
        }
        
        private Factory() {
        }
    }
}
