// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.text.AttributedCharacterIterator;
import org.apache.batik.bridge.TextNode;
import org.apache.batik.bridge.TextPainter;
import org.apache.batik.bridge.StrokingTextPainter;

public class FlowExtTextPainter extends StrokingTextPainter
{
    protected static TextPainter singleton;
    
    public static TextPainter getInstance() {
        return FlowExtTextPainter.singleton;
    }
    
    @Override
    public List getTextRuns(final TextNode node, final AttributedCharacterIterator aci) {
        List textRuns = node.getTextRuns();
        if (textRuns != null) {
            return textRuns;
        }
        final AttributedCharacterIterator[] chunkACIs = this.getTextChunkACIs(aci);
        textRuns = this.computeTextRuns(node, aci, chunkACIs);
        aci.first();
        final List rgns = (List)aci.getAttribute(FlowExtTextPainter.FLOW_REGIONS);
        if (rgns != null) {
            final Iterator i = textRuns.iterator();
            final List chunkLayouts = new ArrayList();
            TextRun tr = i.next();
            List layouts = new ArrayList();
            chunkLayouts.add(layouts);
            layouts.add(tr.getLayout());
            while (i.hasNext()) {
                tr = i.next();
                if (tr.isFirstRunInChunk()) {
                    layouts = new ArrayList();
                    chunkLayouts.add(layouts);
                }
                layouts.add(tr.getLayout());
            }
            FlowExtGlyphLayout.textWrapTextChunk(chunkACIs, chunkLayouts, rgns);
        }
        node.setTextRuns(textRuns);
        return textRuns;
    }
    
    static {
        FlowExtTextPainter.singleton = new FlowExtTextPainter();
    }
}
