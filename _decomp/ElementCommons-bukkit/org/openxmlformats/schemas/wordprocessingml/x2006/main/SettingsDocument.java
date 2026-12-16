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

public interface SettingsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("settings9dd1doctype");
    
    CTSettings getSettings();
    
    void setSettings(final CTSettings p0);
    
    CTSettings addNewSettings();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static SettingsDocument newInstance() {
            return (SettingsDocument)getTypeLoader().newInstance(SettingsDocument.type, null);
        }
        
        public static SettingsDocument newInstance(final XmlOptions options) {
            return (SettingsDocument)getTypeLoader().newInstance(SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final String xmlAsString) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(xmlAsString, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(xmlAsString, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final File file) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(file, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(file, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final URL u) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(u, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(u, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final InputStream is) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(is, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(is, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final Reader r) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(r, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (SettingsDocument)getTypeLoader().parse(r, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(sr, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(sr, SettingsDocument.type, options);
        }
        
        public static SettingsDocument parse(final Node node) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(node, SettingsDocument.type, null);
        }
        
        public static SettingsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (SettingsDocument)getTypeLoader().parse(node, SettingsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
