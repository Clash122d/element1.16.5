// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old;

import ru.cwcode.tkach.locale.LegacyToMiniMessageReplacer;
import ru.cwcode.tkach.locale.paper.papi.PapiProcessor;
import ru.cwcode.tkach.locale.paper.papi.PapiWrapper;
import net.kyori.adventure.audience.Audience;

public class MessagePreprocessor implements ru.cwcode.tkach.locale.platform.MessagePreprocessor
{
    @Override
    public String preprocess(final String message, final Audience receiver) {
        final String papiProcessed = PapiWrapper.isPapiLoaded() ? PapiProcessor.process(message, receiver) : message;
        return LegacyToMiniMessageReplacer.replace(papiProcessed);
    }
}
