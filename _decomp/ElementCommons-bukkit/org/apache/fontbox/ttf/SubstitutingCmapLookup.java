// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.List;

public class SubstitutingCmapLookup implements CmapLookup
{
    private final CmapSubtable cmap;
    private final GlyphSubstitutionTable gsub;
    private final List<String> enabledFeatures;
    
    public SubstitutingCmapLookup(final CmapSubtable cmap, final GlyphSubstitutionTable gsub, final List<String> enabledFeatures) {
        this.cmap = cmap;
        this.gsub = gsub;
        this.enabledFeatures = enabledFeatures;
    }
    
    @Override
    public int getGlyphId(final int characterCode) {
        final int gid = this.cmap.getGlyphId(characterCode);
        final String[] scriptTags = OpenTypeScript.getScriptTags(characterCode);
        return this.gsub.getSubstitution(gid, scriptTags, this.enabledFeatures);
    }
    
    @Override
    public List<Integer> getCharCodes(final int gid) {
        return this.cmap.getCharCodes(this.gsub.getUnsubstitution(gid));
    }
}
