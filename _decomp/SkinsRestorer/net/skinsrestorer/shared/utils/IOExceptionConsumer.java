// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.io.IOException;

public interface IOExceptionConsumer<C>
{
    void accept(final C c) throws IOException;
}
