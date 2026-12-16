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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPrintOptions extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctprintoptions943atype");
    
    boolean getHorizontalCentered();
    
    XmlBoolean xgetHorizontalCentered();
    
    boolean isSetHorizontalCentered();
    
    void setHorizontalCentered(final boolean p0);
    
    void xsetHorizontalCentered(final XmlBoolean p0);
    
    void unsetHorizontalCentered();
    
    boolean getVerticalCentered();
    
    XmlBoolean xgetVerticalCentered();
    
    boolean isSetVerticalCentered();
    
    void setVerticalCentered(final boolean p0);
    
    void xsetVerticalCentered(final XmlBoolean p0);
    
    void unsetVerticalCentered();
    
    boolean getHeadings();
    
    XmlBoolean xgetHeadings();
    
    boolean isSetHeadings();
    
    void setHeadings(final boolean p0);
    
    void xsetHeadings(final XmlBoolean p0);
    
    void unsetHeadings();
    
    boolean getGridLines();
    
    XmlBoolean xgetGridLines();
    
    boolean isSetGridLines();
    
    void setGridLines(final boolean p0);
    
    void xsetGridLines(final XmlBoolean p0);
    
    void unsetGridLines();
    
    boolean getGridLinesSet();
    
    XmlBoolean xgetGridLinesSet();
    
    boolean isSetGridLinesSet();
    
    void setGridLinesSet(final boolean p0);
    
    void xsetGridLinesSet(final XmlBoolean p0);
    
    void unsetGridLinesSet();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPrintOptions newInstance() {
            return (CTPrintOptions)getTypeLoader().newInstance(CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions newInstance(final XmlOptions options) {
            return (CTPrintOptions)getTypeLoader().newInstance(CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final String xmlAsString) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(xmlAsString, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(xmlAsString, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final File file) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(file, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(file, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final URL u) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(u, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(u, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final InputStream is) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(is, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(is, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final Reader r) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(r, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPrintOptions)getTypeLoader().parse(r, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final XMLStreamReader sr) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(sr, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(sr, CTPrintOptions.type, options);
        }
        
        public static CTPrintOptions parse(final Node node) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(node, CTPrintOptions.type, null);
        }
        
        public static CTPrintOptions parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPrintOptions)getTypeLoader().parse(node, CTPrintOptions.type, options);
        }
        
        private Factory() {
        }
    }
}
