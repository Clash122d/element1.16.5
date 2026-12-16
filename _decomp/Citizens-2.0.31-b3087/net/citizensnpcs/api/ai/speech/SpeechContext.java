// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.npc.NPC;
import java.util.Collections;
import java.util.List;

public class SpeechContext implements Iterable<Talkable>
{
    private String message;
    private List<Talkable> recipients;
    private Talkable talker;
    
    public SpeechContext() {
        this.recipients = Collections.emptyList();
        this.talker = null;
    }
    
    public SpeechContext(final NPC talker, final String message) {
        this.recipients = Collections.emptyList();
        this.talker = null;
        if (talker != null) {
            this.setTalker(talker.getEntity());
        }
        this.message = message;
    }
    
    public SpeechContext(final NPC talker, final String message, final LivingEntity recipient) {
        this(talker, message);
        if (recipient != null) {
            this.addRecipient(recipient);
        }
    }
    
    public SpeechContext(final String message) {
        this.recipients = Collections.emptyList();
        this.talker = null;
        this.message = message;
    }
    
    public SpeechContext(final String message, final LivingEntity recipient) {
        this.recipients = Collections.emptyList();
        this.talker = null;
        this.message = message;
        if (recipient != null) {
            this.addRecipient(recipient);
        }
    }
    
    public SpeechContext addRecipient(final Entity entity) {
        if (this.recipients.isEmpty()) {
            this.recipients = new ArrayList<Talkable>();
        }
        this.recipients.add(new TalkableEntity(entity));
        return this;
    }
    
    @Deprecated
    public SpeechContext addRecipient(final LivingEntity entity) {
        return this.addRecipient((Entity)entity);
    }
    
    public SpeechContext addRecipients(final List<Talkable> talkables) {
        if (this.recipients.isEmpty()) {
            this.recipients = new ArrayList<Talkable>();
        }
        this.recipients.addAll(talkables);
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public Talkable getTalker() {
        return this.talker;
    }
    
    public boolean hasRecipients() {
        return !this.recipients.isEmpty();
    }
    
    @Override
    public Iterator<Talkable> iterator() {
        final Iterator<Talkable> itr = this.recipients.iterator();
        return itr;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public void setTalker(final Entity entity) {
        this.talker = new TalkableEntity(entity);
    }
    
    @Deprecated
    public void setTalker(final LivingEntity entity) {
        this.setTalker((Entity)entity);
    }
    
    public int size() {
        return this.recipients.size();
    }
}
