// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

class E
{
    int t;
    final /* synthetic */ C U;
    
    E(final C u) {
        this.U = u;
    }
    
    @Override
    public String toString() {
        final byte[] bytes = new byte[6];
        this.t = -222749479;
        bytes[0] = (byte)(this.t >>> 15);
        this.t = 467161821;
        bytes[1] = (byte)(this.t >>> 14);
        this.t = -71289015;
        bytes[2] = (byte)(this.t >>> 7);
        this.t = -756342161;
        bytes[3] = (byte)(this.t >>> 11);
        this.t = -1399880833;
        bytes[4] = (byte)(this.t >>> 3);
        this.t = -1261848857;
        bytes[5] = (byte)(this.t >>> 7);
        return new String(bytes);
    }
}
