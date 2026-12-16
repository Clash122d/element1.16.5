// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import ru.cwcode.cwutils.text.StringUtils;
import ru.cwcode.commands.arguments.basic.StringArg;

public class SafetyStringArg extends StringArg
{
    public SafetyStringArg() {
    }
    
    public SafetyStringArg(final String placeholder) {
        this.placeholder = placeholder;
    }
    
    @Override
    public boolean valid(final String raw) {
        return super.valid(raw) && StringUtils.isSafetyString(raw);
    }
}
