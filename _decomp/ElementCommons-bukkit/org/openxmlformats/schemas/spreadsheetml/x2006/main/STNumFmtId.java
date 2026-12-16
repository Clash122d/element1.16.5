// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;

public interface STNumFmtId extends XmlUnsignedInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stnumfmtid76fbtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STNumFmtId newValue(final Object obj) {
            return (STNumFmtId)STNumFmtId.type.newValue(obj);
        }
        
        public static STNumFmtId newInstance() {
            return (STNumFmtId)getTypeLoader().newInstance(STNumFmtId.type, null);
        }
        
        public static STNumFmtId newInstance(final XmlOptions options) {
            return (STNumFmtId)getTypeLoader().newInstance(STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final String xmlAsString) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(xmlAsString, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(xmlAsString, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final File file) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(file, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(file, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final URL u) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(u, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(u, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final InputStream is) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(is, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(is, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final Reader r) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(r, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STNumFmtId)getTypeLoader().parse(r, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final XMLStreamReader sr) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(sr, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(sr, STNumFmtId.type, options);
        }
        
        public static STNumFmtId parse(final Node node) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(node, STNumFmtId.type, null);
        }
        
        public static STNumFmtId parse(final Node node, final XmlOptions options) throws XmlException {
            return (STNumFmtId)getTypeLoader().parse(node, STNumFmtId.type, options);
        }
        
        private Factory() {
        }
    }
}
