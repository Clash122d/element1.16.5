// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctproperties3f10type");
    
    String getTemplate();
    
    XmlString xgetTemplate();
    
    boolean isSetTemplate();
    
    void setTemplate(final String p0);
    
    void xsetTemplate(final XmlString p0);
    
    void unsetTemplate();
    
    String getManager();
    
    XmlString xgetManager();
    
    boolean isSetManager();
    
    void setManager(final String p0);
    
    void xsetManager(final XmlString p0);
    
    void unsetManager();
    
    String getCompany();
    
    XmlString xgetCompany();
    
    boolean isSetCompany();
    
    void setCompany(final String p0);
    
    void xsetCompany(final XmlString p0);
    
    void unsetCompany();
    
    int getPages();
    
    XmlInt xgetPages();
    
    boolean isSetPages();
    
    void setPages(final int p0);
    
    void xsetPages(final XmlInt p0);
    
    void unsetPages();
    
    int getWords();
    
    XmlInt xgetWords();
    
    boolean isSetWords();
    
    void setWords(final int p0);
    
    void xsetWords(final XmlInt p0);
    
    void unsetWords();
    
    int getCharacters();
    
    XmlInt xgetCharacters();
    
    boolean isSetCharacters();
    
    void setCharacters(final int p0);
    
    void xsetCharacters(final XmlInt p0);
    
    void unsetCharacters();
    
    String getPresentationFormat();
    
    XmlString xgetPresentationFormat();
    
    boolean isSetPresentationFormat();
    
    void setPresentationFormat(final String p0);
    
    void xsetPresentationFormat(final XmlString p0);
    
    void unsetPresentationFormat();
    
    int getLines();
    
    XmlInt xgetLines();
    
    boolean isSetLines();
    
    void setLines(final int p0);
    
    void xsetLines(final XmlInt p0);
    
    void unsetLines();
    
    int getParagraphs();
    
    XmlInt xgetParagraphs();
    
    boolean isSetParagraphs();
    
    void setParagraphs(final int p0);
    
    void xsetParagraphs(final XmlInt p0);
    
    void unsetParagraphs();
    
    int getSlides();
    
    XmlInt xgetSlides();
    
    boolean isSetSlides();
    
    void setSlides(final int p0);
    
    void xsetSlides(final XmlInt p0);
    
    void unsetSlides();
    
    int getNotes();
    
    XmlInt xgetNotes();
    
    boolean isSetNotes();
    
    void setNotes(final int p0);
    
    void xsetNotes(final XmlInt p0);
    
    void unsetNotes();
    
    int getTotalTime();
    
    XmlInt xgetTotalTime();
    
    boolean isSetTotalTime();
    
    void setTotalTime(final int p0);
    
    void xsetTotalTime(final XmlInt p0);
    
    void unsetTotalTime();
    
    int getHiddenSlides();
    
    XmlInt xgetHiddenSlides();
    
    boolean isSetHiddenSlides();
    
    void setHiddenSlides(final int p0);
    
    void xsetHiddenSlides(final XmlInt p0);
    
    void unsetHiddenSlides();
    
    int getMMClips();
    
    XmlInt xgetMMClips();
    
    boolean isSetMMClips();
    
    void setMMClips(final int p0);
    
    void xsetMMClips(final XmlInt p0);
    
    void unsetMMClips();
    
    boolean getScaleCrop();
    
    XmlBoolean xgetScaleCrop();
    
    boolean isSetScaleCrop();
    
    void setScaleCrop(final boolean p0);
    
    void xsetScaleCrop(final XmlBoolean p0);
    
    void unsetScaleCrop();
    
    CTVectorVariant getHeadingPairs();
    
    boolean isSetHeadingPairs();
    
    void setHeadingPairs(final CTVectorVariant p0);
    
    CTVectorVariant addNewHeadingPairs();
    
    void unsetHeadingPairs();
    
    CTVectorLpstr getTitlesOfParts();
    
    boolean isSetTitlesOfParts();
    
    void setTitlesOfParts(final CTVectorLpstr p0);
    
    CTVectorLpstr addNewTitlesOfParts();
    
    void unsetTitlesOfParts();
    
    boolean getLinksUpToDate();
    
    XmlBoolean xgetLinksUpToDate();
    
    boolean isSetLinksUpToDate();
    
    void setLinksUpToDate(final boolean p0);
    
    void xsetLinksUpToDate(final XmlBoolean p0);
    
    void unsetLinksUpToDate();
    
    int getCharactersWithSpaces();
    
    XmlInt xgetCharactersWithSpaces();
    
    boolean isSetCharactersWithSpaces();
    
    void setCharactersWithSpaces(final int p0);
    
    void xsetCharactersWithSpaces(final XmlInt p0);
    
    void unsetCharactersWithSpaces();
    
    boolean getSharedDoc();
    
    XmlBoolean xgetSharedDoc();
    
    boolean isSetSharedDoc();
    
    void setSharedDoc(final boolean p0);
    
    void xsetSharedDoc(final XmlBoolean p0);
    
    void unsetSharedDoc();
    
    String getHyperlinkBase();
    
    XmlString xgetHyperlinkBase();
    
    boolean isSetHyperlinkBase();
    
    void setHyperlinkBase(final String p0);
    
    void xsetHyperlinkBase(final XmlString p0);
    
    void unsetHyperlinkBase();
    
    CTVectorVariant getHLinks();
    
    boolean isSetHLinks();
    
    void setHLinks(final CTVectorVariant p0);
    
    CTVectorVariant addNewHLinks();
    
    void unsetHLinks();
    
    boolean getHyperlinksChanged();
    
    XmlBoolean xgetHyperlinksChanged();
    
    boolean isSetHyperlinksChanged();
    
    void setHyperlinksChanged(final boolean p0);
    
    void xsetHyperlinksChanged(final XmlBoolean p0);
    
    void unsetHyperlinksChanged();
    
    CTDigSigBlob getDigSig();
    
    boolean isSetDigSig();
    
    void setDigSig(final CTDigSigBlob p0);
    
    CTDigSigBlob addNewDigSig();
    
    void unsetDigSig();
    
    String getApplication();
    
    XmlString xgetApplication();
    
    boolean isSetApplication();
    
    void setApplication(final String p0);
    
    void xsetApplication(final XmlString p0);
    
    void unsetApplication();
    
    String getAppVersion();
    
    XmlString xgetAppVersion();
    
    boolean isSetAppVersion();
    
    void setAppVersion(final String p0);
    
    void xsetAppVersion(final XmlString p0);
    
    void unsetAppVersion();
    
    int getDocSecurity();
    
    XmlInt xgetDocSecurity();
    
    boolean isSetDocSecurity();
    
    void setDocSecurity(final int p0);
    
    void xsetDocSecurity(final XmlInt p0);
    
    void unsetDocSecurity();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTProperties newInstance() {
            return (CTProperties)getTypeLoader().newInstance(CTProperties.type, null);
        }
        
        public static CTProperties newInstance(final XmlOptions options) {
            return (CTProperties)getTypeLoader().newInstance(CTProperties.type, options);
        }
        
        public static CTProperties parse(final String xmlAsString) throws XmlException {
            return (CTProperties)getTypeLoader().parse(xmlAsString, CTProperties.type, null);
        }
        
        public static CTProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(xmlAsString, CTProperties.type, options);
        }
        
        public static CTProperties parse(final File file) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(file, CTProperties.type, null);
        }
        
        public static CTProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(file, CTProperties.type, options);
        }
        
        public static CTProperties parse(final URL u) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(u, CTProperties.type, null);
        }
        
        public static CTProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(u, CTProperties.type, options);
        }
        
        public static CTProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(is, CTProperties.type, null);
        }
        
        public static CTProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(is, CTProperties.type, options);
        }
        
        public static CTProperties parse(final Reader r) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(r, CTProperties.type, null);
        }
        
        public static CTProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTProperties)getTypeLoader().parse(r, CTProperties.type, options);
        }
        
        public static CTProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTProperties)getTypeLoader().parse(sr, CTProperties.type, null);
        }
        
        public static CTProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(sr, CTProperties.type, options);
        }
        
        public static CTProperties parse(final Node node) throws XmlException {
            return (CTProperties)getTypeLoader().parse(node, CTProperties.type, null);
        }
        
        public static CTProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTProperties)getTypeLoader().parse(node, CTProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
