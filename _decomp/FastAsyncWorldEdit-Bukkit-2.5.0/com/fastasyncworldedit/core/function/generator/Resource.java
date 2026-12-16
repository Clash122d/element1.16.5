// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.generator;

import com.sk89q.worldedit.WorldEditException;
import java.util.Random;

public interface Resource
{
    boolean spawn(final Random random, final int x, final int z) throws WorldEditException;
}
