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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextParagraph extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextparagraphcaf2type");
    
    CTTextParagraphProperties getPPr();
    
    boolean isSetPPr();
    
    void setPPr(final CTTextParagraphProperties p0);
    
    CTTextParagraphProperties addNewPPr();
    
    void unsetPPr();
    
    List<CTRegularTextRun> getRList();
    
    CTRegularTextRun[] getRArray();
    
    CTRegularTextRun getRArray(final int p0);
    
    int sizeOfRArray();
    
    void setRArray(final CTRegularTextRun[] p0);
    
    void setRArray(final int p0, final CTRegularTextRun p1);
    
    CTRegularTextRun insertNewR(final int p0);
    
    CTRegularTextRun addNewR();
    
    void removeR(final int p0);
    
    List<CTTextLineBreak> getBrList();
    
    CTTextLineBreak[] getBrArray();
    
    CTTextLineBreak getBrArray(final int p0);
    
    int sizeOfBrArray();
    
    void setBrArray(final CTTextLineBreak[] p0);
    
    void setBrArray(final int p0, final CTTextLineBreak p1);
    
    CTTextLineBreak insertNewBr(final int p0);
    
    CTTextLineBreak addNewBr();
    
    void removeBr(final int p0);
    
    List<CTTextField> getFldList();
    
    CTTextField[] getFldArray();
    
    CTTextField getFldArray(final int p0);
    
    int sizeOfFldArray();
    
    void setFldArray(final CTTextField[] p0);
    
    void setFldArray(final int p0, final CTTextField p1);
    
    CTTextField insertNewFld(final int p0);
    
    CTTextField addNewFld();
    
    void removeFld(final int p0);
    
    CTTextCharacterProperties getEndParaRPr();
    
    boolean isSetEndParaRPr();
    
    void setEndParaRPr(final CTTextCharacterProperties p0);
    
    CTTextCharacterProperties addNewEndParaRPr();
    
    void unsetEndParaRPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextParagraph newInstance() {
            return (CTTextParagraph)getTypeLoader().newInstance(CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph newInstance(final XmlOptions options) {
            return (CTTextParagraph)getTypeLoader().newInstance(CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final String xmlAsString) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(xmlAsString, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(xmlAsString, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final File file) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(file, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(file, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final URL u) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(u, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(u, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final InputStream is) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(is, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(is, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final Reader r) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(r, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextParagraph)getTypeLoader().parse(r, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(sr, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(sr, CTTextParagraph.type, options);
        }
        
        public static CTTextParagraph parse(final Node node) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(node, CTTextParagraph.type, null);
        }
        
        public static CTTextParagraph parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextParagraph)getTypeLoader().parse(node, CTTextParagraph.type, options);
        }
        
        private Factory() {
        }
    }
}
