// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.gvt.text.GVTAttributedCharacterIterator;
import java.awt.geom.Rectangle2D;
import org.apache.batik.gvt.font.GVTLineMetrics;
import java.text.CharacterIterator;
import java.util.Map;
import org.apache.batik.gvt.font.AWTGVTFont;
import java.awt.geom.Point2D;
import java.awt.font.FontRenderContext;
import org.apache.batik.gvt.font.GVTGlyphVector;
import org.apache.batik.gvt.font.GVTFont;
import java.text.AttributedCharacterIterator;

public class GlyphIterator
{
    public static final AttributedCharacterIterator.Attribute PREFORMATTED;
    public static final AttributedCharacterIterator.Attribute FLOW_LINE_BREAK;
    public static final AttributedCharacterIterator.Attribute TEXT_COMPOUND_ID;
    public static final AttributedCharacterIterator.Attribute GVT_FONT;
    public static final char SOFT_HYPHEN = '\u00ad';
    public static final char ZERO_WIDTH_SPACE = '\u200b';
    public static final char ZERO_WIDTH_JOINER = '\u200d';
    int idx;
    int chIdx;
    int lineIdx;
    int aciIdx;
    int charCount;
    float adv;
    float adj;
    int runLimit;
    int lineBreakRunLimit;
    int lineBreakCount;
    GVTFont font;
    int fontStart;
    float maxAscent;
    float maxDescent;
    float maxFontSize;
    float width;
    char ch;
    int numGlyphs;
    AttributedCharacterIterator aci;
    GVTGlyphVector gv;
    float[] gp;
    FontRenderContext frc;
    int[] leftShiftIdx;
    float[] leftShiftAmt;
    int leftShift;
    Point2D gvBase;
    
    public GlyphIterator(final AttributedCharacterIterator aci, final GVTGlyphVector gv) {
        this.idx = -1;
        this.chIdx = -1;
        this.lineIdx = -1;
        this.aciIdx = -1;
        this.charCount = -1;
        this.adv = 0.0f;
        this.adj = 0.0f;
        this.runLimit = 0;
        this.lineBreakRunLimit = 0;
        this.lineBreakCount = 0;
        this.font = null;
        this.fontStart = 0;
        this.maxAscent = 0.0f;
        this.maxDescent = 0.0f;
        this.maxFontSize = 0.0f;
        this.width = 0.0f;
        this.ch = '\0';
        this.numGlyphs = 0;
        this.leftShiftIdx = null;
        this.leftShiftAmt = null;
        this.leftShift = 0;
        this.gvBase = null;
        this.aci = aci;
        this.gv = gv;
        this.idx = 0;
        this.chIdx = 0;
        this.lineIdx = 0;
        this.aciIdx = aci.getBeginIndex();
        this.charCount = gv.getCharacterCount(this.idx, this.idx);
        this.ch = aci.first();
        this.frc = gv.getFontRenderContext();
        this.font = (GVTFont)aci.getAttribute(GlyphIterator.GVT_FONT);
        if (this.font == null) {
            this.font = new AWTGVTFont(aci.getAttributes());
        }
        this.fontStart = this.aciIdx;
        this.maxFontSize = -3.4028235E38f;
        this.maxAscent = -3.4028235E38f;
        this.maxDescent = -3.4028235E38f;
        this.runLimit = aci.getRunLimit(GlyphIterator.TEXT_COMPOUND_ID);
        this.lineBreakRunLimit = aci.getRunLimit(GlyphIterator.FLOW_LINE_BREAK);
        final Object o = aci.getAttribute(GlyphIterator.FLOW_LINE_BREAK);
        this.lineBreakCount = ((o != null) ? 1 : 0);
        this.numGlyphs = gv.getNumGlyphs();
        this.gp = gv.getGlyphPositions(0, this.numGlyphs + 1, null);
        this.gvBase = new Point2D.Float(this.gp[0], this.gp[1]);
        this.adv = this.getCharWidth();
        this.adj = this.getCharAdvance();
    }
    
    public GlyphIterator(final GlyphIterator gi) {
        this.idx = -1;
        this.chIdx = -1;
        this.lineIdx = -1;
        this.aciIdx = -1;
        this.charCount = -1;
        this.adv = 0.0f;
        this.adj = 0.0f;
        this.runLimit = 0;
        this.lineBreakRunLimit = 0;
        this.lineBreakCount = 0;
        this.font = null;
        this.fontStart = 0;
        this.maxAscent = 0.0f;
        this.maxDescent = 0.0f;
        this.maxFontSize = 0.0f;
        this.width = 0.0f;
        this.ch = '\0';
        this.numGlyphs = 0;
        this.leftShiftIdx = null;
        this.leftShiftAmt = null;
        this.leftShift = 0;
        this.gvBase = null;
        gi.copy(this);
    }
    
    public GlyphIterator copy() {
        return new GlyphIterator(this);
    }
    
    public GlyphIterator copy(final GlyphIterator gi) {
        if (gi == null) {
            return new GlyphIterator(this);
        }
        gi.idx = this.idx;
        gi.chIdx = this.chIdx;
        gi.aciIdx = this.aciIdx;
        gi.charCount = this.charCount;
        gi.adv = this.adv;
        gi.adj = this.adj;
        gi.runLimit = this.runLimit;
        gi.ch = this.ch;
        gi.numGlyphs = this.numGlyphs;
        gi.gp = this.gp;
        gi.gvBase = this.gvBase;
        gi.lineBreakRunLimit = this.lineBreakRunLimit;
        gi.lineBreakCount = this.lineBreakCount;
        gi.frc = this.frc;
        gi.font = this.font;
        gi.fontStart = this.fontStart;
        gi.maxAscent = this.maxAscent;
        gi.maxDescent = this.maxDescent;
        gi.maxFontSize = this.maxFontSize;
        gi.leftShift = this.leftShift;
        gi.leftShiftIdx = this.leftShiftIdx;
        gi.leftShiftAmt = this.leftShiftAmt;
        return gi;
    }
    
    public int getGlyphIndex() {
        return this.idx;
    }
    
    public char getChar() {
        return this.ch;
    }
    
    public int getACIIndex() {
        return this.aciIdx;
    }
    
    public float getAdv() {
        return this.adv;
    }
    
    public Point2D getOrigin() {
        return this.gvBase;
    }
    
    public float getAdj() {
        return this.adj;
    }
    
    public float getMaxFontSize() {
        if (this.aciIdx >= this.fontStart) {
            final int newFS = this.aciIdx + this.charCount;
            this.updateLineMetrics(newFS);
            this.fontStart = newFS;
        }
        return this.maxFontSize;
    }
    
    public float getMaxAscent() {
        if (this.aciIdx >= this.fontStart) {
            final int newFS = this.aciIdx + this.charCount;
            this.updateLineMetrics(newFS);
            this.fontStart = newFS;
        }
        return this.maxAscent;
    }
    
    public float getMaxDescent() {
        if (this.aciIdx >= this.fontStart) {
            final int newFS = this.aciIdx + this.charCount;
            this.updateLineMetrics(newFS);
            this.fontStart = newFS;
        }
        return this.maxDescent;
    }
    
    public boolean isLastChar() {
        return this.idx == this.numGlyphs - 1;
    }
    
    public boolean done() {
        return this.idx >= this.numGlyphs;
    }
    
    public boolean isBreakChar() {
        switch (this.ch) {
            case '\u200b': {
                return true;
            }
            case '\u200d': {
                return false;
            }
            case '\u00ad': {
                return true;
            }
            case '\t':
            case ' ': {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    protected boolean isPrinting(final char tstCH) {
        switch (this.ch) {
            case '\u200b': {
                return false;
            }
            case '\u200d': {
                return false;
            }
            case '\u00ad': {
                return true;
            }
            case '\t':
            case ' ': {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public int getLineBreaks() {
        int ret = 0;
        if (this.aciIdx + this.charCount >= this.lineBreakRunLimit) {
            ret = this.lineBreakCount;
            this.aci.setIndex(this.aciIdx + this.charCount);
            this.lineBreakRunLimit = this.aci.getRunLimit(GlyphIterator.FLOW_LINE_BREAK);
            this.aci.setIndex(this.aciIdx);
            final Object o = this.aci.getAttribute(GlyphIterator.FLOW_LINE_BREAK);
            this.lineBreakCount = ((o != null) ? 1 : 0);
        }
        return ret;
    }
    
    public void nextChar() {
        if (this.ch == '\u00ad' || this.ch == '\u200b' || this.ch == '\u200d') {
            this.gv.setGlyphVisible(this.idx, false);
            final float chAdv = this.getCharAdvance();
            this.adj -= chAdv;
            this.addLeftShift(this.idx, chAdv);
        }
        this.aciIdx += this.charCount;
        this.ch = this.aci.setIndex(this.aciIdx);
        ++this.idx;
        this.charCount = this.gv.getCharacterCount(this.idx, this.idx);
        if (this.idx == this.numGlyphs) {
            return;
        }
        if (this.aciIdx >= this.runLimit) {
            this.updateLineMetrics(this.aciIdx);
            this.runLimit = this.aci.getRunLimit(GlyphIterator.TEXT_COMPOUND_ID);
            this.font = (GVTFont)this.aci.getAttribute(GlyphIterator.GVT_FONT);
            if (this.font == null) {
                this.font = new AWTGVTFont(this.aci.getAttributes());
            }
            this.fontStart = this.aciIdx;
        }
        final float chAdv = this.getCharAdvance();
        this.adj += chAdv;
        if (this.isPrinting()) {
            this.chIdx = this.idx;
            final float chW = this.getCharWidth();
            this.adv = this.adj - (chAdv - chW);
        }
    }
    
    protected void addLeftShift(final int idx, final float chAdv) {
        if (this.leftShiftIdx == null) {
            (this.leftShiftIdx = new int[1])[0] = idx;
            (this.leftShiftAmt = new float[1])[0] = chAdv;
        }
        else {
            final int[] newLeftShiftIdx = new int[this.leftShiftIdx.length + 1];
            System.arraycopy(this.leftShiftIdx, 0, newLeftShiftIdx, 0, this.leftShiftIdx.length);
            newLeftShiftIdx[this.leftShiftIdx.length] = idx;
            this.leftShiftIdx = newLeftShiftIdx;
            final float[] newLeftShiftAmt = new float[this.leftShiftAmt.length + 1];
            System.arraycopy(this.leftShiftAmt, 0, newLeftShiftAmt, 0, this.leftShiftAmt.length);
            newLeftShiftAmt[this.leftShiftAmt.length] = chAdv;
            this.leftShiftAmt = newLeftShiftAmt;
        }
    }
    
    protected void updateLineMetrics(final int end) {
        final GVTLineMetrics glm = this.font.getLineMetrics(this.aci, this.fontStart, end, this.frc);
        final float ascent = glm.getAscent();
        final float descent = glm.getDescent();
        final float fontSz = this.font.getSize();
        if (ascent > this.maxAscent) {
            this.maxAscent = ascent;
        }
        if (descent > this.maxDescent) {
            this.maxDescent = descent;
        }
        if (fontSz > this.maxFontSize) {
            this.maxFontSize = fontSz;
        }
    }
    
    public LineInfo newLine(final Point2D.Float loc, final float lineWidth, final boolean partial, final Point2D.Float verticalAlignOffset) {
        if (this.ch == '\u00ad') {
            this.gv.setGlyphVisible(this.idx, true);
        }
        int lsi = 0;
        int nextLSI;
        if (this.leftShiftIdx != null) {
            nextLSI = this.leftShiftIdx[lsi];
        }
        else {
            nextLSI = this.idx + 1;
        }
        for (int ci = this.lineIdx; ci <= this.idx; ++ci) {
            if (ci == nextLSI) {
                this.leftShift += (int)this.leftShiftAmt[lsi++];
                if (lsi < this.leftShiftIdx.length) {
                    nextLSI = this.leftShiftIdx[lsi];
                }
            }
            this.gv.setGlyphPosition(ci, new Point2D.Float(this.gp[2 * ci] - this.leftShift, this.gp[2 * ci + 1]));
        }
        this.leftShiftIdx = null;
        this.leftShiftAmt = null;
        float lineInfoChW;
        int hideIdx;
        if (this.chIdx != 0 || this.isPrinting()) {
            lineInfoChW = this.getCharWidth(this.chIdx);
            hideIdx = this.chIdx + 1;
        }
        else {
            lineInfoChW = 0.0f;
            hideIdx = 0;
        }
        int lineInfoIdx = this.idx + 1;
        final float lineInfoAdv = this.adv;
        float lineInfoAdj = this.adj;
        while (!this.done()) {
            this.adv = 0.0f;
            this.adj = 0.0f;
            if (this.ch == '\u200b' || this.ch == '\u200d') {
                this.gv.setGlyphVisible(this.idx, false);
            }
            this.ch = '\0';
            this.nextChar();
            if (this.isPrinting()) {
                break;
            }
            lineInfoIdx = this.idx + 1;
            lineInfoAdj += this.adj;
        }
        for (int i = hideIdx; i < lineInfoIdx; ++i) {
            this.gv.setGlyphVisible(i, false);
        }
        this.maxAscent = -3.4028235E38f;
        this.maxDescent = -3.4028235E38f;
        this.maxFontSize = -3.4028235E38f;
        final LineInfo ret = new LineInfo(loc, this.aci, this.gv, this.lineIdx, lineInfoIdx, lineInfoAdj, lineInfoAdv, lineInfoChW, lineWidth, partial, verticalAlignOffset);
        this.lineIdx = this.idx;
        return ret;
    }
    
    public boolean isPrinting() {
        return this.aci.getAttribute(GlyphIterator.PREFORMATTED) == Boolean.TRUE || this.isPrinting(this.ch);
    }
    
    public float getCharAdvance() {
        return this.getCharAdvance(this.idx);
    }
    
    public float getCharWidth() {
        return this.getCharWidth(this.idx);
    }
    
    protected float getCharAdvance(final int gvIdx) {
        return this.gp[2 * gvIdx + 2] - this.gp[2 * gvIdx];
    }
    
    protected float getCharWidth(final int gvIdx) {
        final Rectangle2D lcBound = this.gv.getGlyphVisualBounds(gvIdx).getBounds2D();
        final Point2D lcLoc = this.gv.getGlyphPosition(gvIdx);
        return (float)(lcBound.getX() + lcBound.getWidth() - lcLoc.getX());
    }
    
    static {
        PREFORMATTED = GVTAttributedCharacterIterator.TextAttribute.PREFORMATTED;
        FLOW_LINE_BREAK = GVTAttributedCharacterIterator.TextAttribute.FLOW_LINE_BREAK;
        TEXT_COMPOUND_ID = GVTAttributedCharacterIterator.TextAttribute.TEXT_COMPOUND_ID;
        GVT_FONT = GVTAttributedCharacterIterator.TextAttribute.GVT_FONT;
    }
}
