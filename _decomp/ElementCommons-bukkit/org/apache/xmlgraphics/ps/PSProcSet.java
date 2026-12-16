// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

public class PSProcSet extends PSResource
{
    private float version;
    private int revision;
    
    public PSProcSet(final String name) {
        this(name, 1.0f, 0);
    }
    
    public PSProcSet(final String name, final float version, final int revision) {
        super("procset", name);
        this.version = version;
        this.revision = revision;
    }
    
    public float getVersion() {
        return this.version;
    }
    
    public int getRevision() {
        return this.revision;
    }
    
    @Override
    public String getResourceSpecification() {
        final StringBuffer sb = new StringBuffer();
        sb.append(this.getType()).append(" ").append(PSGenerator.convertStringToDSC(this.getName()));
        sb.append(" ").append(PSGenerator.convertRealToDSC(this.getVersion()));
        sb.append(" ").append(Integer.toString(this.getRevision()));
        return sb.toString();
    }
}
