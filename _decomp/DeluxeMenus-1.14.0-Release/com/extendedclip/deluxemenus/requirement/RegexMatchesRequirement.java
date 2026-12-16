// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.menu.MenuHolder;
import java.util.regex.Pattern;

public class RegexMatchesRequirement extends Requirement
{
    private final Pattern pattern;
    private final String input;
    private final boolean invert;
    
    public RegexMatchesRequirement(final Pattern pattern, final String input, final boolean invert) {
        this.pattern = pattern;
        this.input = input;
        this.invert = invert;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final String toCheck = holder.setPlaceholders(this.input);
        if (this.invert) {
            return !this.pattern.matcher(holder.setPlaceholders(toCheck)).find();
        }
        return this.pattern.matcher(holder.setPlaceholders(toCheck)).find();
    }
}
