// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import java.util.Iterator;
import org.apache.batik.gvt.font.MultiGlyphVector;
import java.util.LinkedList;
import org.apache.batik.gvt.font.GVTGlyphVector;
import java.util.List;
import java.awt.font.FontRenderContext;
import java.awt.geom.Point2D;
import java.text.AttributedCharacterIterator;
import org.apache.batik.bridge.GlyphLayout;

public class FlowExtGlyphLayout extends GlyphLayout
{
    public FlowExtGlyphLayout(final AttributedCharacterIterator aci, final int[] charMap, final Point2D offset, final FontRenderContext frc) {
        super(aci, charMap, offset, frc);
    }
    
    public static void textWrapTextChunk(final AttributedCharacterIterator[] acis, final List chunkLayouts, final List flowRects) {
        final GVTGlyphVector[] gvs = new GVTGlyphVector[acis.length];
        final List[] chunkLineInfos = new List[acis.length];
        final GlyphIterator[] gis = new GlyphIterator[acis.length];
        final Iterator clIter = chunkLayouts.iterator();
        final Iterator flowRectsIter = flowRects.iterator();
        RegionInfo currentRegion = null;
        float height = 0.0f;
        if (flowRectsIter.hasNext()) {
            currentRegion = flowRectsIter.next();
            height = (float)currentRegion.getHeight();
        }
        final boolean lineHeightRelative = true;
        final float lineHeight = 1.0f;
        float nextLineMult = 0.0f;
        float dy = 0.0f;
        Point2D.Float verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
        float prevBotMargin = 0.0f;
        int chunk = 0;
        while (clIter.hasNext()) {
            final AttributedCharacterIterator aci = acis[chunk];
            if (currentRegion != null) {
                final List extraP = (List)aci.getAttribute(FlowExtGlyphLayout.FLOW_EMPTY_PARAGRAPH);
                if (extraP != null) {
                    for (final Object anExtraP : extraP) {
                        final MarginInfo emi = (MarginInfo)anExtraP;
                        final float inc = (prevBotMargin > emi.getTopMargin()) ? prevBotMargin : emi.getTopMargin();
                        if (dy + inc <= height && !emi.isFlowRegionBreak()) {
                            dy += inc;
                            prevBotMargin = emi.getBottomMargin();
                        }
                        else {
                            if (!flowRectsIter.hasNext()) {
                                currentRegion = null;
                                break;
                            }
                            currentRegion = flowRectsIter.next();
                            height = (float)currentRegion.getHeight();
                            verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
                            dy = 0.0f;
                            prevBotMargin = 0.0f;
                        }
                    }
                    if (currentRegion == null) {
                        break;
                    }
                }
            }
            final List gvl = new LinkedList();
            final List layouts = clIter.next();
            for (final Object layout : layouts) {
                final GlyphLayout gl = (GlyphLayout)layout;
                gvl.add(gl.getGlyphVector());
            }
            final GVTGlyphVector gv = new MultiGlyphVector(gvl);
            gvs[chunk] = gv;
            final int numGlyphs = gv.getNumGlyphs();
            aci.first();
            final MarginInfo mi = (MarginInfo)aci.getAttribute(FlowExtGlyphLayout.FLOW_PARAGRAPH);
            if (mi != null) {
                if (currentRegion == null) {
                    for (int idx = 0; idx < numGlyphs; ++idx) {
                        gv.setGlyphVisible(idx, false);
                    }
                }
                else {
                    final float inc2 = (prevBotMargin > mi.getTopMargin()) ? prevBotMargin : mi.getTopMargin();
                    if (dy + inc2 <= height) {
                        dy += inc2;
                    }
                    else {
                        if (!flowRectsIter.hasNext()) {
                            currentRegion = null;
                            break;
                        }
                        currentRegion = flowRectsIter.next();
                        height = (float)currentRegion.getHeight();
                        verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
                        dy = mi.getTopMargin();
                    }
                    prevBotMargin = mi.getBottomMargin();
                    float leftMargin = mi.getLeftMargin();
                    float rightMargin = mi.getRightMargin();
                    if (layouts.get(0).isLeftToRight()) {
                        leftMargin += mi.getIndent();
                    }
                    else {
                        rightMargin += mi.getIndent();
                    }
                    float x0 = (float)currentRegion.getX() + leftMargin;
                    float y0 = (float)currentRegion.getY();
                    float width = (float)(currentRegion.getWidth() - (leftMargin + rightMargin));
                    height = (float)currentRegion.getHeight();
                    final List lineInfos = new LinkedList();
                    chunkLineInfos[chunk] = lineInfos;
                    float prevDesc = 0.0f;
                    GlyphIterator gi = new GlyphIterator(aci, gv);
                    gis[chunk] = gi;
                    GlyphIterator breakGI = null;
                    GlyphIterator newBreakGI = null;
                    if (!gi.done() && !gi.isPrinting()) {
                        updateVerticalAlignOffset(verticalAlignOffset, currentRegion, dy);
                        lineInfos.add(gi.newLine(new Point2D.Float(x0, y0 + dy), width, true, verticalAlignOffset));
                    }
                    GlyphIterator lineGI = gi.copy();
                    boolean firstLine = true;
                    while (!gi.done()) {
                        boolean doBreak = false;
                        boolean partial = false;
                        if (gi.isPrinting() && gi.getAdv() > width) {
                            if (breakGI == null) {
                                if (!flowRectsIter.hasNext()) {
                                    currentRegion = null;
                                    gi = lineGI.copy(gi);
                                    break;
                                }
                                currentRegion = flowRectsIter.next();
                                x0 = (float)currentRegion.getX() + leftMargin;
                                y0 = (float)currentRegion.getY();
                                width = (float)(currentRegion.getWidth() - (leftMargin + rightMargin));
                                height = (float)currentRegion.getHeight();
                                verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
                                dy = (firstLine ? mi.getTopMargin() : 0.0f);
                                prevDesc = 0.0f;
                                gi = lineGI.copy(gi);
                                continue;
                            }
                            else {
                                gi = breakGI.copy(gi);
                                nextLineMult = 1.0f;
                                doBreak = true;
                                partial = false;
                            }
                        }
                        else if (gi.isLastChar()) {
                            nextLineMult = 1.0f;
                            doBreak = true;
                            partial = true;
                        }
                        final int lnBreaks = gi.getLineBreaks();
                        if (lnBreaks != 0) {
                            if (doBreak) {
                                --nextLineMult;
                            }
                            nextLineMult += lnBreaks;
                            doBreak = true;
                            partial = true;
                        }
                        if (!doBreak) {
                            if (gi.isBreakChar() || breakGI == null || !breakGI.isBreakChar()) {
                                newBreakGI = gi.copy(newBreakGI);
                                gi.nextChar();
                                if (gi.getChar() == '\u200d') {
                                    continue;
                                }
                                final GlyphIterator tmpGI = breakGI;
                                breakGI = newBreakGI;
                                newBreakGI = tmpGI;
                            }
                            else {
                                gi.nextChar();
                            }
                        }
                        else {
                            final float lineSize = gi.getMaxAscent() + gi.getMaxDescent();
                            float lineBoxHeight;
                            if (lineHeightRelative) {
                                lineBoxHeight = gi.getMaxFontSize() * lineHeight;
                            }
                            else {
                                lineBoxHeight = lineHeight;
                            }
                            final float halfLeading = (lineBoxHeight - lineSize) / 2.0f;
                            final float ladv = prevDesc + halfLeading + gi.getMaxAscent();
                            final float newDesc = halfLeading + gi.getMaxDescent();
                            dy += ladv;
                            float bottomEdge = newDesc;
                            if (newDesc < gi.getMaxDescent()) {
                                bottomEdge = gi.getMaxDescent();
                            }
                            if (dy + bottomEdge > height) {
                                if (!flowRectsIter.hasNext()) {
                                    currentRegion = null;
                                    gi = lineGI.copy(gi);
                                    break;
                                }
                                final float oldWidth = width;
                                currentRegion = flowRectsIter.next();
                                x0 = (float)currentRegion.getX() + leftMargin;
                                y0 = (float)currentRegion.getY();
                                width = (float)(currentRegion.getWidth() - (leftMargin + rightMargin));
                                height = (float)currentRegion.getHeight();
                                verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
                                dy = (firstLine ? mi.getTopMargin() : 0.0f);
                                prevDesc = 0.0f;
                                if (oldWidth <= width && lnBreaks == 0) {
                                    continue;
                                }
                                gi = lineGI.copy(gi);
                            }
                            else {
                                prevDesc = newDesc + (nextLineMult - 1.0f) * lineBoxHeight;
                                nextLineMult = 0.0f;
                                updateVerticalAlignOffset(verticalAlignOffset, currentRegion, dy + bottomEdge);
                                lineInfos.add(gi.newLine(new Point2D.Float(x0, y0 + dy), width, partial, verticalAlignOffset));
                                x0 -= leftMargin;
                                width += leftMargin + rightMargin;
                                leftMargin = mi.getLeftMargin();
                                rightMargin = mi.getRightMargin();
                                x0 += leftMargin;
                                width -= leftMargin + rightMargin;
                                firstLine = false;
                                lineGI = gi.copy(lineGI);
                                breakGI = null;
                            }
                        }
                    }
                    dy += prevDesc;
                    int idx2 = gi.getGlyphIndex();
                    while (idx2 < numGlyphs) {
                        gv.setGlyphVisible(idx2++, false);
                    }
                    if (mi.isFlowRegionBreak()) {
                        currentRegion = null;
                        if (flowRectsIter.hasNext()) {
                            currentRegion = flowRectsIter.next();
                            height = (float)currentRegion.getHeight();
                            dy = 0.0f;
                            prevBotMargin = 0.0f;
                            verticalAlignOffset = new Point2D.Float(0.0f, 0.0f);
                        }
                    }
                }
            }
            ++chunk;
        }
        for (chunk = 0; chunk < acis.length; ++chunk) {
            final List lineInfos2 = chunkLineInfos[chunk];
            if (lineInfos2 != null) {
                final AttributedCharacterIterator aci2 = acis[chunk];
                aci2.first();
                final MarginInfo mi2 = (MarginInfo)aci2.getAttribute(FlowExtGlyphLayout.FLOW_PARAGRAPH);
                if (mi2 != null) {
                    final int justification = mi2.getJustification();
                    final GVTGlyphVector gv2 = gvs[chunk];
                    if (gv2 == null) {
                        break;
                    }
                    final GlyphIterator gi2 = gis[chunk];
                    layoutChunk(gv2, gi2.getOrigin(), justification, lineInfos2);
                }
            }
        }
    }
    
    public static void updateVerticalAlignOffset(final Point2D.Float verticalAlignOffset, final RegionInfo region, final float maxDescent) {
        final float freeSpace = (float)region.getHeight() - maxDescent;
        verticalAlignOffset.setLocation(0.0f, region.getVerticalAlignment() * freeSpace);
    }
    
    public static void layoutChunk(final GVTGlyphVector gv, final Point2D origin, final int justification, final List lineInfos) {
        final Iterator lInfoIter = lineInfos.iterator();
        final int numGlyphs = gv.getNumGlyphs();
        final float[] gp = gv.getGlyphPositions(0, numGlyphs + 1, null);
        Point2D.Float lineLoc = null;
        float lineAdv = 0.0f;
        float lineVAdv = 0.0f;
        float xOrig = (float)origin.getX();
        final float yOrig = (float)origin.getY();
        float xScale = 1.0f;
        float xAdj = 0.0f;
        float charW = 0.0f;
        float lineWidth = 0.0f;
        boolean partial = false;
        float verticalAlignOffset = 0.0f;
        int lineEnd = 0;
        final Point2D.Float pos = new Point2D.Float();
        int i;
        for (i = 0; i < numGlyphs; ++i) {
            if (i == lineEnd) {
                xOrig += lineAdv;
                if (!lInfoIter.hasNext()) {
                    break;
                }
                final LineInfo li = lInfoIter.next();
                lineEnd = li.getEndIdx();
                lineLoc = li.getLocation();
                lineAdv = li.getAdvance();
                lineVAdv = li.getVisualAdvance();
                charW = li.getLastCharWidth();
                lineWidth = li.getLineWidth();
                partial = li.isPartialLine();
                verticalAlignOffset = li.getVerticalAlignOffset().y;
                xAdj = 0.0f;
                xScale = 1.0f;
                switch (justification) {
                    case 1: {
                        xAdj = (lineWidth - lineVAdv) / 2.0f;
                        break;
                    }
                    case 2: {
                        xAdj = lineWidth - lineVAdv;
                        break;
                    }
                    case 3: {
                        if (!partial && lineEnd != i + 1) {
                            xScale = (lineWidth - charW) / (lineVAdv - charW);
                            break;
                        }
                        break;
                    }
                }
            }
            pos.x = lineLoc.x + (gp[2 * i] - xOrig) * xScale + xAdj;
            pos.y = lineLoc.y + (gp[2 * i + 1] - yOrig + verticalAlignOffset);
            gv.setGlyphPosition(i, pos);
        }
        pos.x = xOrig;
        pos.y = yOrig;
        if (lineLoc != null) {
            pos.x = lineLoc.x + (gp[2 * i] - xOrig) * xScale + xAdj;
            pos.y = lineLoc.y + (gp[2 * i + 1] - yOrig) + verticalAlignOffset;
        }
        gv.setGlyphPosition(i, pos);
    }
}
