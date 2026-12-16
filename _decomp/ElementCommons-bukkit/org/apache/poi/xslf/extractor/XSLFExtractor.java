// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.extractor;

import org.apache.poi.ooxml.POIXMLDocument;
import org.apache.poi.extractor.POITextExtractor;
import org.apache.poi.ooxml.extractor.POIXMLPropertiesTextExtractor;
import org.apache.poi.sl.usermodel.SlideShow;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.ooxml.extractor.POIXMLTextExtractor;
import org.apache.poi.xslf.usermodel.XSLFTextParagraph;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.sl.extractor.SlideShowExtractor;

public class XSLFExtractor extends SlideShowExtractor<XSLFShape, XSLFTextParagraph> implements POIXMLTextExtractor
{
    public XSLFExtractor(final XMLSlideShow slideshow) {
        super(slideshow);
    }
    
    @Override
    public XMLSlideShow getDocument() {
        return (XMLSlideShow)this.slideshow;
    }
    
    @Override
    public POIXMLPropertiesTextExtractor getMetadataTextExtractor() {
        return super.getMetadataTextExtractor();
    }
}
