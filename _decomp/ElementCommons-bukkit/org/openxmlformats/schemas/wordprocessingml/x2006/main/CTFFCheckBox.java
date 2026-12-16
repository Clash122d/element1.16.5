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

public interface CTFFCheckBox extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctffcheckboxf3a5type");
    
    CTHpsMeasure getSize();
    
    boolean isSetSize();
    
    void setSize(final CTHpsMeasure p0);
    
    CTHpsMeasure addNewSize();
    
    void unsetSize();
    
    CTOnOff getSizeAuto();
    
    boolean isSetSizeAuto();
    
    void setSizeAuto(final CTOnOff p0);
    
    CTOnOff addNewSizeAuto();
    
    void unsetSizeAuto();
    
    CTOnOff getDefault();
    
    boolean isSetDefault();
    
    void setDefault(final CTOnOff p0);
    
    CTOnOff addNewDefault();
    
    void unsetDefault();
    
    CTOnOff getChecked();
    
    boolean isSetChecked();
    
    void setChecked(final CTOnOff p0);
    
    CTOnOff addNewChecked();
    
    void unsetChecked();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFFCheckBox newInstance() {
            return (CTFFCheckBox)getTypeLoader().newInstance(CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox newInstance(final XmlOptions options) {
            return (CTFFCheckBox)getTypeLoader().newInstance(CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final String xmlAsString) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(xmlAsString, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(xmlAsString, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final File file) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(file, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(file, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final URL u) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(u, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(u, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final InputStream is) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(is, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(is, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final Reader r) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(r, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFFCheckBox)getTypeLoader().parse(r, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final XMLStreamReader sr) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(sr, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(sr, CTFFCheckBox.type, options);
        }
        
        public static CTFFCheckBox parse(final Node node) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(node, CTFFCheckBox.type, null);
        }
        
        public static CTFFCheckBox parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFFCheckBox)getTypeLoader().parse(node, CTFFCheckBox.type, options);
        }
        
        private Factory() {
        }
    }
}
