// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev;

import dev.norska.uar.ndev.handlers.HooksHandler;
import dev.norska.uar.ndev.handlers.UpdateHandler;
import dev.norska.uar.ndev.handlers.SoundFeedbackHandler;
import dev.norska.uar.ndev.handlers.MessageFeedbackHandler;
import dev.norska.uar.ndev.handlers.ConfigHandler;
import dev.norska.uar.ndev.handlers.CacheHandler;

public class NorskaHandler
{
    private final CacheHandler cacheHandler;
    private final ConfigHandler configurationHandler;
    private final MessageFeedbackHandler messageFeedbackHandler;
    private final SoundFeedbackHandler soundFeedbackHandler;
    private final UpdateHandler updateHandler;
    private final HooksHandler hooksHandler;
    
    public NorskaHandler() {
        this.cacheHandler = new CacheHandler();
        this.configurationHandler = new ConfigHandler();
        this.messageFeedbackHandler = new MessageFeedbackHandler();
        this.soundFeedbackHandler = new SoundFeedbackHandler();
        this.updateHandler = new UpdateHandler();
        this.hooksHandler = new HooksHandler();
    }
    
    public CacheHandler getCacheHandler() {
        return this.cacheHandler;
    }
    
    public ConfigHandler getConfigurationHandler() {
        return this.configurationHandler;
    }
    
    public MessageFeedbackHandler getMessageFeedbackHandler() {
        return this.messageFeedbackHandler;
    }
    
    public SoundFeedbackHandler getSoundFeedbackHandler() {
        return this.soundFeedbackHandler;
    }
    
    public UpdateHandler getUpdateHandler() {
        return this.updateHandler;
    }
    
    public HooksHandler getHooksHandler() {
        return this.hooksHandler;
    }
}
