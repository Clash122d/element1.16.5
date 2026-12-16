// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.io.IOException;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class GlyfCompositeDescript extends GlyfDescript
{
    private static final Log LOG;
    private final List<GlyfCompositeComp> components;
    private final Map<Integer, GlyphDescription> descriptions;
    private GlyphTable glyphTable;
    private boolean beingResolved;
    private boolean resolved;
    private int pointCount;
    private int contourCount;
    
    GlyfCompositeDescript(final TTFDataStream bais, final GlyphTable glyphTable) throws IOException {
        super((short)(-1), bais);
        this.components = new ArrayList<GlyfCompositeComp>();
        this.descriptions = new HashMap<Integer, GlyphDescription>();
        this.glyphTable = null;
        this.beingResolved = false;
        this.resolved = false;
        this.pointCount = -1;
        this.contourCount = -1;
        this.glyphTable = glyphTable;
        GlyfCompositeComp comp;
        do {
            comp = new GlyfCompositeComp(bais);
            this.components.add(comp);
        } while ((comp.getFlags() & 0x20) != 0x0);
        if ((comp.getFlags() & 0x100) != 0x0) {
            this.readInstructions(bais, bais.readUnsignedShort());
        }
        this.initDescriptions();
    }
    
    @Override
    public void resolve() {
        if (this.resolved) {
            return;
        }
        if (this.beingResolved) {
            GlyfCompositeDescript.LOG.error("Circular reference in GlyfCompositeDesc");
            return;
        }
        this.beingResolved = true;
        int firstIndex = 0;
        int firstContour = 0;
        for (final GlyfCompositeComp comp : this.components) {
            comp.setFirstIndex(firstIndex);
            comp.setFirstContour(firstContour);
            final GlyphDescription desc = this.descriptions.get(comp.getGlyphIndex());
            if (desc != null) {
                desc.resolve();
                firstIndex += desc.getPointCount();
                firstContour += desc.getContourCount();
            }
        }
        this.resolved = true;
        this.beingResolved = false;
    }
    
    @Override
    public int getEndPtOfContours(final int i) {
        final GlyfCompositeComp c = this.getCompositeCompEndPt(i);
        if (c != null) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            return gd.getEndPtOfContours(i - c.getFirstContour()) + c.getFirstIndex();
        }
        return 0;
    }
    
    @Override
    public byte getFlags(final int i) {
        final GlyfCompositeComp c = this.getCompositeComp(i);
        if (c != null) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            return gd.getFlags(i - c.getFirstIndex());
        }
        return 0;
    }
    
    @Override
    public short getXCoordinate(final int i) {
        final GlyfCompositeComp c = this.getCompositeComp(i);
        if (c != null) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            final int n = i - c.getFirstIndex();
            final int x = gd.getXCoordinate(n);
            final int y = gd.getYCoordinate(n);
            short x2 = (short)c.scaleX(x, y);
            x2 += (short)c.getXTranslate();
            return x2;
        }
        return 0;
    }
    
    @Override
    public short getYCoordinate(final int i) {
        final GlyfCompositeComp c = this.getCompositeComp(i);
        if (c != null) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            final int n = i - c.getFirstIndex();
            final int x = gd.getXCoordinate(n);
            final int y = gd.getYCoordinate(n);
            short y2 = (short)c.scaleY(x, y);
            y2 += (short)c.getYTranslate();
            return y2;
        }
        return 0;
    }
    
    @Override
    public boolean isComposite() {
        return true;
    }
    
    @Override
    public int getPointCount() {
        if (!this.resolved) {
            GlyfCompositeDescript.LOG.error("getPointCount called on unresolved GlyfCompositeDescript");
        }
        if (this.pointCount < 0) {
            final GlyfCompositeComp c = this.components.get(this.components.size() - 1);
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            if (gd == null) {
                GlyfCompositeDescript.LOG.error("GlyphDescription for index " + c.getGlyphIndex() + " is null, returning 0");
                this.pointCount = 0;
            }
            else {
                this.pointCount = c.getFirstIndex() + gd.getPointCount();
            }
        }
        return this.pointCount;
    }
    
    @Override
    public int getContourCount() {
        if (!this.resolved) {
            GlyfCompositeDescript.LOG.error("getContourCount called on unresolved GlyfCompositeDescript");
        }
        if (this.contourCount < 0) {
            final GlyfCompositeComp c = this.components.get(this.components.size() - 1);
            this.contourCount = c.getFirstContour() + this.descriptions.get(c.getGlyphIndex()).getContourCount();
        }
        return this.contourCount;
    }
    
    public int getComponentCount() {
        return this.components.size();
    }
    
    private GlyfCompositeComp getCompositeComp(final int i) {
        for (final GlyfCompositeComp c : this.components) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            if (c.getFirstIndex() <= i && gd != null && i < c.getFirstIndex() + gd.getPointCount()) {
                return c;
            }
        }
        return null;
    }
    
    private GlyfCompositeComp getCompositeCompEndPt(final int i) {
        for (final GlyfCompositeComp c : this.components) {
            final GlyphDescription gd = this.descriptions.get(c.getGlyphIndex());
            if (c.getFirstContour() <= i && gd != null && i < c.getFirstContour() + gd.getContourCount()) {
                return c;
            }
        }
        return null;
    }
    
    private void initDescriptions() {
        for (final GlyfCompositeComp component : this.components) {
            try {
                final int index = component.getGlyphIndex();
                final GlyphData glyph = this.glyphTable.getGlyph(index);
                if (glyph == null) {
                    continue;
                }
                this.descriptions.put(index, glyph.getDescription());
            }
            catch (final IOException e) {
                GlyfCompositeDescript.LOG.error(e);
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(GlyfCompositeDescript.class);
    }
}
