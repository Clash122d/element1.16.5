// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.velocity;

import ru.cwcode.tkach.locale.LegacyToMiniMessageReplacer;
import net.kyori.adventure.audience.Audience;

public class MessagePreprocessor implements ru.cwcode.tkach.locale.platform.MessagePreprocessor
{
    @Override
    public String preprocess(final String message, final Audience receiver) {
        return LegacyToMiniMessageReplacer.replace(message);
    }
}
