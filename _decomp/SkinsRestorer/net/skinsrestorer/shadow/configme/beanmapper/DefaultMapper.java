// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public final class DefaultMapper extends MapperImpl
{
    private static DefaultMapper instance;
    
    private DefaultMapper() {
    }
    
    @NotNull
    public static Mapper getInstance() {
        if (DefaultMapper.instance == null) {
            DefaultMapper.instance = new DefaultMapper();
        }
        return DefaultMapper.instance;
    }
}
