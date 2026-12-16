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
import org.apache.xmlbeans.XmlInt;

public interface STTextBulletStartAtNum extends XmlInt
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("sttextbulletstartatnum562btype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STTextBulletStartAtNum newValue(final Object obj) {
            return (STTextBulletStartAtNum)STTextBulletStartAtNum.type.newValue(obj);
        }
        
        public static STTextBulletStartAtNum newInstance() {
            return (STTextBulletStartAtNum)getTypeLoader().newInstance(STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum newInstance(final XmlOptions options) {
            return (STTextBulletStartAtNum)getTypeLoader().newInstance(STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final String xmlAsString) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(xmlAsString, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(xmlAsString, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final File file) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(file, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(file, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final URL u) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(u, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(u, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final InputStream is) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(is, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(is, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final Reader r) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(r, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(r, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final XMLStreamReader sr) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(sr, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(sr, STTextBulletStartAtNum.type, options);
        }
        
        public static STTextBulletStartAtNum parse(final Node node) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(node, STTextBulletStartAtNum.type, null);
        }
        
        public static STTextBulletStartAtNum parse(final Node node, final XmlOptions options) throws XmlException {
            return (STTextBulletStartAtNum)getTypeLoader().parse(node, STTextBulletStartAtNum.type, options);
        }
        
        private Factory() {
        }
    }
}
