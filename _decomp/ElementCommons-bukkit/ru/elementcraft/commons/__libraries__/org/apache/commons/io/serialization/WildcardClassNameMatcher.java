// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.serialization;

import ru.elementcraft.commons.__libraries__.org.apache.commons.io.FilenameUtils;

final class WildcardClassNameMatcher implements ClassNameMatcher
{
    private final String pattern;
    
    public WildcardClassNameMatcher(final String pattern) {
        this.pattern = pattern;
    }
    
    @Override
    public boolean matches(final String className) {
        return FilenameUtils.wildcardMatch(className, this.pattern);
    }
}
