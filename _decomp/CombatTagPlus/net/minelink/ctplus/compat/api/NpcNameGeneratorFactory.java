// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.compat.api;

public final class NpcNameGeneratorFactory
{
    private static NpcNameGenerator nameGenerator;
    
    public static NpcNameGenerator getNameGenerator() {
        return NpcNameGeneratorFactory.nameGenerator;
    }
    
    public static void setNameGenerator(final NpcNameGenerator nameGenerator) {
        NpcNameGeneratorFactory.nameGenerator = nameGenerator;
    }
}
