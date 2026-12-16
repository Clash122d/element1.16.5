// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.requests.mineskin;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.api.property.SkinVariant;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class MineSkinUrlRequest
{
    @Nullable
    private final SkinVariant variant;
    @Nullable
    private final String name;
    @Nullable
    private final Integer visibility;
    @Nullable
    private final String url;
    
    public MineSkinUrlRequest(@Nullable final SkinVariant variant, @Nullable final String name, @Nullable final Integer visibility, @Nullable final String url) {
        this.variant = variant;
        this.name = name;
        this.visibility = visibility;
        this.url = url;
    }
}
