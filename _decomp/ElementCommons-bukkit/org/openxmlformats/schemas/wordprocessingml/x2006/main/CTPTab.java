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

public interface CTPTab extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctptaba283type");
    
    STPTabAlignment.Enum getAlignment();
    
    STPTabAlignment xgetAlignment();
    
    void setAlignment(final STPTabAlignment.Enum p0);
    
    void xsetAlignment(final STPTabAlignment p0);
    
    STPTabRelativeTo.Enum getRelativeTo();
    
    STPTabRelativeTo xgetRelativeTo();
    
    void setRelativeTo(final STPTabRelativeTo.Enum p0);
    
    void xsetRelativeTo(final STPTabRelativeTo p0);
    
    STPTabLeader.Enum getLeader();
    
    STPTabLeader xgetLeader();
    
    void setLeader(final STPTabLeader.Enum p0);
    
    void xsetLeader(final STPTabLeader p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPTab newInstance() {
            return (CTPTab)getTypeLoader().newInstance(CTPTab.type, null);
        }
        
        public static CTPTab newInstance(final XmlOptions options) {
            return (CTPTab)getTypeLoader().newInstance(CTPTab.type, options);
        }
        
        public static CTPTab parse(final String xmlAsString) throws XmlException {
            return (CTPTab)getTypeLoader().parse(xmlAsString, CTPTab.type, null);
        }
        
        public static CTPTab parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPTab)getTypeLoader().parse(xmlAsString, CTPTab.type, options);
        }
        
        public static CTPTab parse(final File file) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(file, CTPTab.type, null);
        }
        
        public static CTPTab parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(file, CTPTab.type, options);
        }
        
        public static CTPTab parse(final URL u) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(u, CTPTab.type, null);
        }
        
        public static CTPTab parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(u, CTPTab.type, options);
        }
        
        public static CTPTab parse(final InputStream is) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(is, CTPTab.type, null);
        }
        
        public static CTPTab parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(is, CTPTab.type, options);
        }
        
        public static CTPTab parse(final Reader r) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(r, CTPTab.type, null);
        }
        
        public static CTPTab parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPTab)getTypeLoader().parse(r, CTPTab.type, options);
        }
        
        public static CTPTab parse(final XMLStreamReader sr) throws XmlException {
            return (CTPTab)getTypeLoader().parse(sr, CTPTab.type, null);
        }
        
        public static CTPTab parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPTab)getTypeLoader().parse(sr, CTPTab.type, options);
        }
        
        public static CTPTab parse(final Node node) throws XmlException {
            return (CTPTab)getTypeLoader().parse(node, CTPTab.type, null);
        }
        
        public static CTPTab parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPTab)getTypeLoader().parse(node, CTPTab.type, options);
        }
        
        private Factory() {
        }
    }
}
