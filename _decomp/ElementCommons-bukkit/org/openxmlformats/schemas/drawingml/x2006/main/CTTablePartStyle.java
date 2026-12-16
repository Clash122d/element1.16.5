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

public interface CTTablePartStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablepartstylef22btype");
    
    CTTableStyleTextStyle getTcTxStyle();
    
    boolean isSetTcTxStyle();
    
    void setTcTxStyle(final CTTableStyleTextStyle p0);
    
    CTTableStyleTextStyle addNewTcTxStyle();
    
    void unsetTcTxStyle();
    
    CTTableStyleCellStyle getTcStyle();
    
    boolean isSetTcStyle();
    
    void setTcStyle(final CTTableStyleCellStyle p0);
    
    CTTableStyleCellStyle addNewTcStyle();
    
    void unsetTcStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTablePartStyle newInstance() {
            return (CTTablePartStyle)getTypeLoader().newInstance(CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle newInstance(final XmlOptions options) {
            return (CTTablePartStyle)getTypeLoader().newInstance(CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final String xmlAsString) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(xmlAsString, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(xmlAsString, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final File file) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(file, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(file, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final URL u) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(u, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(u, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(is, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(is, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(r, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTablePartStyle)getTypeLoader().parse(r, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(sr, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(sr, CTTablePartStyle.type, options);
        }
        
        public static CTTablePartStyle parse(final Node node) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(node, CTTablePartStyle.type, null);
        }
        
        public static CTTablePartStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTablePartStyle)getTypeLoader().parse(node, CTTablePartStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
