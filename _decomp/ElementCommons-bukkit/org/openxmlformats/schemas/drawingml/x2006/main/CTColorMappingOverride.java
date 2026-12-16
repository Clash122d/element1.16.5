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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTColorMappingOverride extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolormappingoverridea2b2type");
    
    CTEmptyElement getMasterClrMapping();
    
    boolean isSetMasterClrMapping();
    
    void setMasterClrMapping(final CTEmptyElement p0);
    
    CTEmptyElement addNewMasterClrMapping();
    
    void unsetMasterClrMapping();
    
    CTColorMapping getOverrideClrMapping();
    
    boolean isSetOverrideClrMapping();
    
    void setOverrideClrMapping(final CTColorMapping p0);
    
    CTColorMapping addNewOverrideClrMapping();
    
    void unsetOverrideClrMapping();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColorMappingOverride newInstance() {
            return (CTColorMappingOverride)getTypeLoader().newInstance(CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride newInstance(final XmlOptions options) {
            return (CTColorMappingOverride)getTypeLoader().newInstance(CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final String xmlAsString) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(xmlAsString, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(xmlAsString, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final File file) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(file, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(file, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final URL u) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(u, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(u, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final InputStream is) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(is, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(is, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final Reader r) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(r, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMappingOverride)getTypeLoader().parse(r, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final XMLStreamReader sr) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(sr, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(sr, CTColorMappingOverride.type, options);
        }
        
        public static CTColorMappingOverride parse(final Node node) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(node, CTColorMappingOverride.type, null);
        }
        
        public static CTColorMappingOverride parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColorMappingOverride)getTypeLoader().parse(node, CTColorMappingOverride.type, options);
        }
        
        private Factory() {
        }
    }
}
