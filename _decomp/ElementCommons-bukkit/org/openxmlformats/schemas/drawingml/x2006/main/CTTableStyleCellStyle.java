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

public interface CTTableStyleCellStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablestylecellstyle1fddtype");
    
    CTTableCellBorderStyle getTcBdr();
    
    boolean isSetTcBdr();
    
    void setTcBdr(final CTTableCellBorderStyle p0);
    
    CTTableCellBorderStyle addNewTcBdr();
    
    void unsetTcBdr();
    
    CTFillProperties getFill();
    
    boolean isSetFill();
    
    void setFill(final CTFillProperties p0);
    
    CTFillProperties addNewFill();
    
    void unsetFill();
    
    CTStyleMatrixReference getFillRef();
    
    boolean isSetFillRef();
    
    void setFillRef(final CTStyleMatrixReference p0);
    
    CTStyleMatrixReference addNewFillRef();
    
    void unsetFillRef();
    
    CTCell3D getCell3D();
    
    boolean isSetCell3D();
    
    void setCell3D(final CTCell3D p0);
    
    CTCell3D addNewCell3D();
    
    void unsetCell3D();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableStyleCellStyle newInstance() {
            return (CTTableStyleCellStyle)getTypeLoader().newInstance(CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle newInstance(final XmlOptions options) {
            return (CTTableStyleCellStyle)getTypeLoader().newInstance(CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final String xmlAsString) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(xmlAsString, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(xmlAsString, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final File file) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(file, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(file, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final URL u) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(u, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(u, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(is, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(is, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(r, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(r, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(sr, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(sr, CTTableStyleCellStyle.type, options);
        }
        
        public static CTTableStyleCellStyle parse(final Node node) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(node, CTTableStyleCellStyle.type, null);
        }
        
        public static CTTableStyleCellStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableStyleCellStyle)getTypeLoader().parse(node, CTTableStyleCellStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
