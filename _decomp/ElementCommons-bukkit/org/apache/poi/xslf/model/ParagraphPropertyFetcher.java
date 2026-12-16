// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.model;

import java.util.function.Consumer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import javax.xml.stream.XMLStreamReader;
import org.apache.poi.ooxml.util.XPathHelper;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.poi.xslf.usermodel.XSLFSheet;
import org.apache.poi.xslf.usermodel.XSLFSlideMaster;
import org.apache.xmlbeans.XmlException;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFTextParagraph;
import javax.xml.namespace.QName;
import org.apache.poi.util.Internal;

@Internal
public final class ParagraphPropertyFetcher<T> extends PropertyFetcher<T>
{
    static final String PML_NS = "http://schemas.openxmlformats.org/presentationml/2006/main";
    static final String DML_NS = "http://schemas.openxmlformats.org/drawingml/2006/main";
    private static final QName[] TX_BODY;
    private static final QName[] LST_STYLE;
    private final XSLFTextParagraph para;
    int _level;
    private final ParaPropFetcher<T> fetcher;
    
    public ParagraphPropertyFetcher(final XSLFTextParagraph para, final ParaPropFetcher<T> fetcher) {
        this.para = para;
        this._level = para.getIndentLevel();
        this.fetcher = fetcher;
    }
    
    @Override
    public boolean fetch(final XSLFShape shape) {
        try {
            this.fetchProp(select(shape, this._level));
        }
        catch (final XmlException ex) {}
        return this.isSet();
    }
    
    public T fetchProperty(final XSLFShape shape) {
        final XSLFSheet sheet = shape.getSheet();
        if (!(sheet instanceof XSLFSlideMaster)) {
            this.fetchParagraphProp();
            this.fetchShapeProp(shape);
            this.fetchThemeProp(shape);
        }
        this.fetchMasterProp();
        return this.isSet() ? this.getValue() : null;
    }
    
    private void fetchParagraphProp() {
        this.fetchProp(this.para.getXmlObject().getPPr());
    }
    
    private void fetchShapeProp(final XSLFShape shape) {
        if (!this.isSet()) {
            shape.fetchShapeProperty(this);
        }
    }
    
    private void fetchThemeProp(final XSLFShape shape) {
        if (!this.isSet()) {
            this.fetchProp(getThemeProps(shape, this._level));
        }
    }
    
    private void fetchMasterProp() {
        if (!this.isSet()) {
            this.fetchProp(this.para.getDefaultMasterStyle());
        }
    }
    
    private void fetchProp(final CTTextParagraphProperties props) {
        if (props != null) {
            this.fetcher.fetch(props, this::setValue);
        }
    }
    
    static CTTextParagraphProperties select(final XSLFShape shape, final int level) throws XmlException {
        final QName[] lvlProp = { new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl" + (level + 1) + "pPr") };
        return XPathHelper.selectProperty(shape.getXmlObject(), CTTextParagraphProperties.class, ParagraphPropertyFetcher::parse, new QName[][] { ParagraphPropertyFetcher.TX_BODY, ParagraphPropertyFetcher.LST_STYLE, lvlProp });
    }
    
    static CTTextParagraphProperties parse(final XMLStreamReader reader) throws XmlException {
        final CTTextParagraph para = CTTextParagraph.Factory.parse(reader);
        return (para != null && para.isSetPPr()) ? para.getPPr() : null;
    }
    
    static CTTextParagraphProperties getThemeProps(final XSLFShape shape, final int _level) {
        if (shape.isPlaceholder()) {
            return null;
        }
        final XMLSlideShow ppt = shape.getSheet().getSlideShow();
        final CTTextListStyle dts = ppt.getCTPresentation().getDefaultTextStyle();
        if (dts == null) {
            return null;
        }
        switch (_level) {
            case 0: {
                return dts.getLvl1PPr();
            }
            case 1: {
                return dts.getLvl2PPr();
            }
            case 2: {
                return dts.getLvl3PPr();
            }
            case 3: {
                return dts.getLvl4PPr();
            }
            case 4: {
                return dts.getLvl5PPr();
            }
            case 5: {
                return dts.getLvl6PPr();
            }
            case 6: {
                return dts.getLvl7PPr();
            }
            case 7: {
                return dts.getLvl8PPr();
            }
            case 8: {
                return dts.getLvl9PPr();
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        TX_BODY = new QName[] { new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "txBody") };
        LST_STYLE = new QName[] { new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lstStyle") };
    }
    
    public interface ParaPropFetcher<S>
    {
        void fetch(final CTTextParagraphProperties p0, final Consumer<S> p1);
    }
}
