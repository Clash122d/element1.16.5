// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.text;

import java.io.Writer;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.IOException;
import java.util.HashMap;
import java.io.StringWriter;
import java.util.ArrayList;
import java.awt.geom.Rectangle2D;
import java.util.Map;
import java.util.List;

public class PDFTextStripperByArea extends PDFTextStripper
{
    private final List<String> regions;
    private final Map<String, Rectangle2D> regionArea;
    private final Map<String, ArrayList<List<TextPosition>>> regionCharacterList;
    private final Map<String, StringWriter> regionText;
    
    public PDFTextStripperByArea() throws IOException {
        this.regions = new ArrayList<String>();
        this.regionArea = new HashMap<String, Rectangle2D>();
        this.regionCharacterList = new HashMap<String, ArrayList<List<TextPosition>>>();
        this.regionText = new HashMap<String, StringWriter>();
        super.setShouldSeparateByBeads(false);
    }
    
    @Override
    public final void setShouldSeparateByBeads(final boolean aShouldSeparateByBeads) {
    }
    
    public void addRegion(final String regionName, final Rectangle2D rect) {
        this.regions.add(regionName);
        this.regionArea.put(regionName, rect);
    }
    
    public void removeRegion(final String regionName) {
        this.regions.remove(regionName);
        this.regionArea.remove(regionName);
    }
    
    public List<String> getRegions() {
        return this.regions;
    }
    
    public String getTextForRegion(final String regionName) {
        final StringWriter text = this.regionText.get(regionName);
        return text.toString();
    }
    
    public void extractRegions(final PDPage page) throws IOException {
        for (final String region : this.regions) {
            this.setStartPage(this.getCurrentPageNo());
            this.setEndPage(this.getCurrentPageNo());
            final String regionName = region;
            final ArrayList<List<TextPosition>> regionCharactersByArticle = new ArrayList<List<TextPosition>>();
            regionCharactersByArticle.add(new ArrayList<TextPosition>());
            this.regionCharacterList.put(regionName, regionCharactersByArticle);
            this.regionText.put(regionName, new StringWriter());
        }
        if (page.hasContents()) {
            this.processPage(page);
        }
    }
    
    @Override
    protected void processTextPosition(final TextPosition text) {
        for (final Map.Entry<String, Rectangle2D> regionAreaEntry : this.regionArea.entrySet()) {
            final Rectangle2D rect = regionAreaEntry.getValue();
            if (rect.contains(text.getX(), text.getY())) {
                this.charactersByArticle = this.regionCharacterList.get(regionAreaEntry.getKey());
                super.processTextPosition(text);
            }
        }
    }
    
    @Override
    protected void writePage() throws IOException {
        for (final String region : this.regionArea.keySet()) {
            this.charactersByArticle = this.regionCharacterList.get(region);
            this.output = this.regionText.get(region);
            super.writePage();
        }
    }
}
