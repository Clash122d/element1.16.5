// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.util.List;

public interface ITranslatableText extends IResolvable
{
    List<TranslatableText> getLines();
    
    default int getLineCount() {
        return this.getLines().size();
    }
    
    public static final class TranslatableText
    {
        private final String key;
        private final Object[] args;
        
        public TranslatableText(final String key, final Object[] args) {
            this.key = key;
            this.args = args;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public Object[] getArgs() {
            return this.args;
        }
    }
}
