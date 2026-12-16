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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPivotTableStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpivottablestyle0f84type");
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    boolean getShowRowHeaders();
    
    XmlBoolean xgetShowRowHeaders();
    
    boolean isSetShowRowHeaders();
    
    void setShowRowHeaders(final boolean p0);
    
    void xsetShowRowHeaders(final XmlBoolean p0);
    
    void unsetShowRowHeaders();
    
    boolean getShowColHeaders();
    
    XmlBoolean xgetShowColHeaders();
    
    boolean isSetShowColHeaders();
    
    void setShowColHeaders(final boolean p0);
    
    void xsetShowColHeaders(final XmlBoolean p0);
    
    void unsetShowColHeaders();
    
    boolean getShowRowStripes();
    
    XmlBoolean xgetShowRowStripes();
    
    boolean isSetShowRowStripes();
    
    void setShowRowStripes(final boolean p0);
    
    void xsetShowRowStripes(final XmlBoolean p0);
    
    void unsetShowRowStripes();
    
    boolean getShowColStripes();
    
    XmlBoolean xgetShowColStripes();
    
    boolean isSetShowColStripes();
    
    void setShowColStripes(final boolean p0);
    
    void xsetShowColStripes(final XmlBoolean p0);
    
    void unsetShowColStripes();
    
    boolean getShowLastColumn();
    
    XmlBoolean xgetShowLastColumn();
    
    boolean isSetShowLastColumn();
    
    void setShowLastColumn(final boolean p0);
    
    void xsetShowLastColumn(final XmlBoolean p0);
    
    void unsetShowLastColumn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPivotTableStyle newInstance() {
            return (CTPivotTableStyle)getTypeLoader().newInstance(CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle newInstance(final XmlOptions options) {
            return (CTPivotTableStyle)getTypeLoader().newInstance(CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final String xmlAsString) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(xmlAsString, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(xmlAsString, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final File file) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(file, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(file, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final URL u) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(u, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(u, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(is, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(is, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final Reader r) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(r, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPivotTableStyle)getTypeLoader().parse(r, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(sr, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(sr, CTPivotTableStyle.type, options);
        }
        
        public static CTPivotTableStyle parse(final Node node) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(node, CTPivotTableStyle.type, null);
        }
        
        public static CTPivotTableStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPivotTableStyle)getTypeLoader().parse(node, CTPivotTableStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
