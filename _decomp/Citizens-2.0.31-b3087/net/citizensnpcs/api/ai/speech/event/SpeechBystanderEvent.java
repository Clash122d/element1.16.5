// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech.event;

import net.citizensnpcs.api.ai.speech.SpeechContext;
import net.citizensnpcs.api.ai.speech.Talkable;

public class SpeechBystanderEvent extends SpeechEvent
{
    public SpeechBystanderEvent(final Talkable target, final SpeechContext context, final String message) {
        super(target, context, message);
    }
}
