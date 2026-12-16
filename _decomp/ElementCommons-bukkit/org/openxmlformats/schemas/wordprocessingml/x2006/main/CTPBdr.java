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

public interface CTPBdr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpbdre388type");
    
    CTBorder getTop();
    
    boolean isSetTop();
    
    void setTop(final CTBorder p0);
    
    CTBorder addNewTop();
    
    void unsetTop();
    
    CTBorder getLeft();
    
    boolean isSetLeft();
    
    void setLeft(final CTBorder p0);
    
    CTBorder addNewLeft();
    
    void unsetLeft();
    
    CTBorder getBottom();
    
    boolean isSetBottom();
    
    void setBottom(final CTBorder p0);
    
    CTBorder addNewBottom();
    
    void unsetBottom();
    
    CTBorder getRight();
    
    boolean isSetRight();
    
    void setRight(final CTBorder p0);
    
    CTBorder addNewRight();
    
    void unsetRight();
    
    CTBorder getBetween();
    
    boolean isSetBetween();
    
    void setBetween(final CTBorder p0);
    
    CTBorder addNewBetween();
    
    void unsetBetween();
    
    CTBorder getBar();
    
    boolean isSetBar();
    
    void setBar(final CTBorder p0);
    
    CTBorder addNewBar();
    
    void unsetBar();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPBdr newInstance() {
            return (CTPBdr)getTypeLoader().newInstance(CTPBdr.type, null);
        }
        
        public static CTPBdr newInstance(final XmlOptions options) {
            return (CTPBdr)getTypeLoader().newInstance(CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final String xmlAsString) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(xmlAsString, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(xmlAsString, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final File file) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(file, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(file, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final URL u) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(u, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(u, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final InputStream is) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(is, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(is, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final Reader r) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(r, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPBdr)getTypeLoader().parse(r, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final XMLStreamReader sr) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(sr, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(sr, CTPBdr.type, options);
        }
        
        public static CTPBdr parse(final Node node) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(node, CTPBdr.type, null);
        }
        
        public static CTPBdr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPBdr)getTypeLoader().parse(node, CTPBdr.type, options);
        }
        
        private Factory() {
        }
    }
}
