// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.platform;

import java.util.Arrays;
import java.util.List;
import net.kyori.adventure.audience.Audience;

public interface MessagePreprocessor
{
    String preprocess(final String p0, final Audience p1);
    
    default String[] preprocess(final String[] message, final Audience receiver) {
        final String[] preprocessed = new String[message.length];
        for (int i = 0; i < message.length; ++i) {
            preprocessed[i] = this.preprocess(message[i], receiver);
        }
        return preprocessed;
    }
    
    default List<String> preprocess(final List<String> message, final Audience receiver) {
        return Arrays.asList(this.preprocess(message.toArray(new String[0]), receiver));
    }
}
