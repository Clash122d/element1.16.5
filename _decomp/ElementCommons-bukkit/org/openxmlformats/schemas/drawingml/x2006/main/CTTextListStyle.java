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

public interface CTTextListStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextliststyleab77type");
    
    CTTextParagraphProperties getDefPPr();
    
    boolean isSetDefPPr();
    
    void setDefPPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewDefPPr();
    
    void unsetDefPPr();
    
    CTTextParagraphProperties getLvl1PPr();
    
    boolean isSetLvl1PPr();
    
    void setLvl1PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl1PPr();
    
    void unsetLvl1PPr();
    
    CTTextParagraphProperties getLvl2PPr();
    
    boolean isSetLvl2PPr();
    
    void setLvl2PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl2PPr();
    
    void unsetLvl2PPr();
    
    CTTextParagraphProperties getLvl3PPr();
    
    boolean isSetLvl3PPr();
    
    void setLvl3PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl3PPr();
    
    void unsetLvl3PPr();
    
    CTTextParagraphProperties getLvl4PPr();
    
    boolean isSetLvl4PPr();
    
    void setLvl4PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl4PPr();
    
    void unsetLvl4PPr();
    
    CTTextParagraphProperties getLvl5PPr();
    
    boolean isSetLvl5PPr();
    
    void setLvl5PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl5PPr();
    
    void unsetLvl5PPr();
    
    CTTextParagraphProperties getLvl6PPr();
    
    boolean isSetLvl6PPr();
    
    void setLvl6PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl6PPr();
    
    void unsetLvl6PPr();
    
    CTTextParagraphProperties getLvl7PPr();
    
    boolean isSetLvl7PPr();
    
    void setLvl7PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl7PPr();
    
    void unsetLvl7PPr();
    
    CTTextParagraphProperties getLvl8PPr();
    
    boolean isSetLvl8PPr();
    
    void setLvl8PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl8PPr();
    
    void unsetLvl8PPr();
    
    CTTextParagraphProperties getLvl9PPr();
    
    boolean isSetLvl9PPr();
    
    void setLvl9PPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewLvl9PPr();
    
    void unsetLvl9PPr();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextListStyle newInstance() {
            return (CTTextListStyle)getTypeLoader().newInstance(CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle newInstance(final XmlOptions options) {
            return (CTTextListStyle)getTypeLoader().newInstance(CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final String xmlAsString) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(xmlAsString, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(xmlAsString, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final File file) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(file, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(file, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final URL u) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(u, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(u, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(is, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(is, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final Reader r) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(r, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextListStyle)getTypeLoader().parse(r, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(sr, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(sr, CTTextListStyle.type, options);
        }
        
        public static CTTextListStyle parse(final Node node) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(node, CTTextListStyle.type, null);
        }
        
        public static CTTextListStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextListStyle)getTypeLoader().parse(node, CTTextListStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
