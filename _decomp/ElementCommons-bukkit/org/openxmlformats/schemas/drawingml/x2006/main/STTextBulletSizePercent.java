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
import org.apache.xmlbeans.XmlString;

public interface STTextBulletSizePercent extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextbulletsizepercentb516type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextBulletSizePercent newValue(final Object obj) {
            return (STTextBulletSizePercent)STTextBulletSizePercent.type.newValue(obj);
        }
        
        public static STTextBulletSizePercent newInstance() {
            return (STTextBulletSizePercent)getTypeLoader().newInstance(STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent newInstance(final XmlOptions options) {
            return (STTextBulletSizePercent)getTypeLoader().newInstance(STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final String xmlAsString) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(xmlAsString, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(xmlAsString, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final File file) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(file, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(file, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final URL u) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(u, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(u, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final InputStream is) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(is, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(is, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final Reader r) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(r, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletSizePercent)getTypeLoader().parse(r, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final XMLStreamReader sr) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(sr, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(sr, STTextBulletSizePercent.type, options);
        }
        
        public static STTextBulletSizePercent parse(final Node node) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(node, STTextBulletSizePercent.type, null);
        }
        
        public static STTextBulletSizePercent parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextBulletSizePercent)getTypeLoader().parse(node, STTextBulletSizePercent.type, options);
        }
        
        private Factory() {
        }
    }
}
