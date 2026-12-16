// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses.mineskin;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MineSkinData
{
    private String uuid;
    private MineSkinTexture texture;
    
    public String getUuid() {
        return this.uuid;
    }
    
    public MineSkinTexture getTexture() {
        return this.texture;
    }
}
