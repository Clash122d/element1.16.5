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

public interface CTPPrDefault extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpprdefaultf839type");
    
    CTPPrGeneral getPPr();
    
    boolean isSetPPr();
    
    void setPPr(final CTPPrGeneral p0);
    
    CTPPrGeneral addNewPPr();
    
    void unsetPPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPPrDefault newInstance() {
            return (CTPPrDefault)getTypeLoader().newInstance(CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault newInstance(final XmlOptions options) {
            return (CTPPrDefault)getTypeLoader().newInstance(CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final String xmlAsString) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(xmlAsString, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(xmlAsString, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final File file) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(file, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(file, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final URL u) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(u, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(u, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final InputStream is) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(is, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(is, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final Reader r) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(r, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPPrDefault)getTypeLoader().parse(r, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final XMLStreamReader sr) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(sr, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(sr, CTPPrDefault.type, options);
        }
        
        public static CTPPrDefault parse(final Node node) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(node, CTPPrDefault.type, null);
        }
        
        public static CTPPrDefault parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPPrDefault)getTypeLoader().parse(node, CTPPrDefault.type, options);
        }
        
        private Factory() {
        }
    }
}
