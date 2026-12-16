// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextField extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextfield187etype");
    
    CTTextCharacterProperties getRPr();
    
    boolean isSetRPr();
    
    void setRPr(final CTTextCharacterProperties p0);
    
    CTTextCharacterProperties addNewRPr();
    
    void unsetRPr();
    
    CTTextParagraphProperties getPPr();
    
    boolean isSetPPr();
    
    void setPPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewPPr();
    
    void unsetPPr();
    
    String getT();
    
    XmlString xgetT();
    
    boolean isSetT();
    
    void setT(final String p0);
    
    void xsetT(final XmlString p0);
    
    void unsetT();
    
    String getId();
    
    STGuid xgetId();
    
    void setId(final String p0);
    
    void xsetId(final STGuid p0);
    
    String getType();
    
    XmlString xgetType();
    
    boolean isSetType();
    
    void setType(final String p0);
    
    void xsetType(final XmlString p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextField newInstance() {
            return (CTTextField)getTypeLoader().newInstance(CTTextField.type, null);
        }
        
        public static CTTextField newInstance(final XmlOptions options) {
            return (CTTextField)getTypeLoader().newInstance(CTTextField.type, options);
        }
        
        public static CTTextField parse(final String xmlAsString) throws XmlException {
            return (CTTextField)getTypeLoader().parse(xmlAsString, CTTextField.type, null);
        }
        
        public static CTTextField parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextField)getTypeLoader().parse(xmlAsString, CTTextField.type, options);
        }
        
        public static CTTextField parse(final File file) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(file, CTTextField.type, null);
        }
        
        public static CTTextField parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(file, CTTextField.type, options);
        }
        
        public static CTTextField parse(final URL u) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(u, CTTextField.type, null);
        }
        
        public static CTTextField parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(u, CTTextField.type, options);
        }
        
        public static CTTextField parse(final InputStream is) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(is, CTTextField.type, null);
        }
        
        public static CTTextField parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(is, CTTextField.type, options);
        }
        
        public static CTTextField parse(final Reader r) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(r, CTTextField.type, null);
        }
        
        public static CTTextField parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextField)getTypeLoader().parse(r, CTTextField.type, options);
        }
        
        public static CTTextField parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextField)getTypeLoader().parse(sr, CTTextField.type, null);
        }
        
        public static CTTextField parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextField)getTypeLoader().parse(sr, CTTextField.type, options);
        }
        
        public static CTTextField parse(final Node node) throws XmlException {
            return (CTTextField)getTypeLoader().parse(node, CTTextField.type, null);
        }
        
        public static CTTextField parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextField)getTypeLoader().parse(node, CTTextField.type, options);
        }
        
        private Factory() {
        }
    }
}
