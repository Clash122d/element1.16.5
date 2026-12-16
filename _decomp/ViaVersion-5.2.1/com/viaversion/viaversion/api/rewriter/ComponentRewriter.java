// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.rewriter;

import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;

public interface ComponentRewriter
{
    void processTag(final UserConnection p0, final Tag p1);
    
    void processText(final UserConnection p0, final JsonElement p1);
}
