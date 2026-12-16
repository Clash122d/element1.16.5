// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.paste;

import java.net.URL;
import java.util.concurrent.Callable;

public interface Paster
{
    Callable<URL> paste(final String content);
}
