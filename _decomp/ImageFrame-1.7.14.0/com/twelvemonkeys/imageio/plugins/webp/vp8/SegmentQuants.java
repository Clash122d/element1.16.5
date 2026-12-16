// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

import java.io.IOException;

final class SegmentQuants
{
    private int qIndex;
    private final SegmentQuant[] segQuants;
    
    public SegmentQuants() {
        this.segQuants = new SegmentQuant[4];
        for (int i = 0; i < 4; ++i) {
            this.segQuants[i] = new SegmentQuant();
        }
    }
    
    private static DeltaQ get_delta_q(final BoolDecoder boolDecoder, final int n) throws IOException {
        final DeltaQ deltaQ = new DeltaQ();
        deltaQ.v = 0;
        deltaQ.update = false;
        if (boolDecoder.readBit() > 0) {
            deltaQ.v = boolDecoder.readLiteral(4);
            if (boolDecoder.readBit() > 0) {
                deltaQ.v = -deltaQ.v;
            }
        }
        if (deltaQ.v != n) {
            deltaQ.update = true;
        }
        return deltaQ;
    }
    
    public int getqIndex() {
        return this.qIndex;
    }
    
    public SegmentQuant[] getSegQuants() {
        return this.segQuants;
    }
    
    public void parse(final BoolDecoder boolDecoder, final boolean b, final boolean b2) throws IOException {
        this.qIndex = boolDecoder.readLiteral(7);
        final boolean b3 = false;
        final DeltaQ get_delta_q = get_delta_q(boolDecoder, 0);
        final int v = get_delta_q.v;
        final boolean b4 = b3 || get_delta_q.update;
        final DeltaQ get_delta_q2 = get_delta_q(boolDecoder, 0);
        final int v2 = get_delta_q2.v;
        final boolean b5 = b4 || get_delta_q2.update;
        final DeltaQ get_delta_q3 = get_delta_q(boolDecoder, 0);
        final int v3 = get_delta_q3.v;
        final boolean b6 = b5 || get_delta_q3.update;
        final DeltaQ get_delta_q4 = get_delta_q(boolDecoder, 0);
        final int v4 = get_delta_q4.v;
        final boolean b7 = b6 || get_delta_q4.update;
        final DeltaQ get_delta_q5 = get_delta_q(boolDecoder, 0);
        final int v5 = get_delta_q5.v;
        final boolean b8 = b7 || get_delta_q5.update;
        for (final SegmentQuant segmentQuant : this.segQuants) {
            if (!b) {
                segmentQuant.setQindex(this.qIndex);
            }
            else if (!b2) {
                segmentQuant.setQindex(segmentQuant.getQindex() + this.qIndex);
            }
            segmentQuant.setY1dc(v);
            segmentQuant.setY2dc(v2);
            segmentQuant.setY2ac_delta_q(v3);
            segmentQuant.setUvdc_delta_q(v4);
            segmentQuant.setUvac_delta_q(v5);
        }
    }
}
