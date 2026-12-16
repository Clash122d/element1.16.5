// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public enum PhoneticMatcher
{
    DM_EN("dm:en"), 
    DM_FR("dm:fr"), 
    DM_PT("dm:pt"), 
    DM_ES("dm:es");
    
    private final String value;
    
    private PhoneticMatcher(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
