// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hpsf.extractor;

import java.io.Closeable;
import org.apache.poi.extractor.POITextExtractor;
import org.apache.poi.hpsf.Property;
import org.apache.poi.hpsf.wellknown.PropertyIDMap;
import org.apache.poi.hpsf.SummaryInformation;
import java.util.Iterator;
import org.apache.poi.hpsf.CustomProperties;
import org.apache.poi.hpsf.DocumentSummaryInformation;
import org.apache.poi.hpsf.PropertySet;
import org.apache.poi.hpsf.HPSFPropertiesOnlyDocument;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.POIDocument;
import org.apache.poi.extractor.POIOLE2TextExtractor;

public class HPSFPropertiesExtractor implements POIOLE2TextExtractor
{
    private final POIDocument document;
    private boolean doCloseFilesystem;
    
    public HPSFPropertiesExtractor(final POIOLE2TextExtractor mainExtractor) {
        this.doCloseFilesystem = true;
        this.document = mainExtractor.getDocument();
    }
    
    public HPSFPropertiesExtractor(final POIDocument document) {
        this.doCloseFilesystem = true;
        this.document = document;
    }
    
    public HPSFPropertiesExtractor(final POIFSFileSystem fs) {
        this.doCloseFilesystem = true;
        this.document = new HPSFPropertiesOnlyDocument(fs);
    }
    
    public String getDocumentSummaryInformationText() {
        if (this.document == null) {
            return "";
        }
        final DocumentSummaryInformation dsi = this.document.getDocumentSummaryInformation();
        final StringBuilder text = new StringBuilder();
        text.append(getPropertiesText(dsi));
        final CustomProperties cps = (dsi == null) ? null : dsi.getCustomProperties();
        if (cps != null) {
            for (final String key : cps.nameSet()) {
                final String val = getPropertyValueText(cps.get(key));
                text.append(key).append(" = ").append(val).append("\n");
            }
        }
        return text.toString();
    }
    
    public String getSummaryInformationText() {
        if (this.document == null) {
            return "";
        }
        final SummaryInformation si = this.document.getSummaryInformation();
        return getPropertiesText(si);
    }
    
    private static String getPropertiesText(final PropertySet ps) {
        if (ps == null) {
            return "";
        }
        final StringBuilder text = new StringBuilder();
        final PropertyIDMap idMap = ps.getPropertySetIDMap();
        final Property[] properties;
        final Property[] props = properties = ps.getProperties();
        for (final Property prop : properties) {
            String type = Long.toString(prop.getID());
            final Object typeObj = (idMap == null) ? null : idMap.get((Object)prop.getID());
            if (typeObj != null) {
                type = typeObj.toString();
            }
            final String val = getPropertyValueText(prop.getValue());
            text.append(type).append(" = ").append(val).append("\n");
        }
        return text.toString();
    }
    
    @Override
    public String getText() {
        return this.getSummaryInformationText() + this.getDocumentSummaryInformationText();
    }
    
    @Override
    public POITextExtractor getMetadataTextExtractor() {
        throw new IllegalStateException("You already have the Metadata Text Extractor, not recursing!");
    }
    
    private static String getPropertyValueText(final Object val) {
        return (val == null) ? "(not set)" : PropertySet.getPropertyStringValue(val);
    }
    
    @Override
    public boolean equals(final Object o) {
        return super.equals(o);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    @Override
    public POIDocument getDocument() {
        return this.document;
    }
    
    @Override
    public void setCloseFilesystem(final boolean doCloseFilesystem) {
        this.doCloseFilesystem = doCloseFilesystem;
    }
    
    @Override
    public boolean isCloseFilesystem() {
        return this.doCloseFilesystem;
    }
    
    @Override
    public POIDocument getFilesystem() {
        return this.document;
    }
}
