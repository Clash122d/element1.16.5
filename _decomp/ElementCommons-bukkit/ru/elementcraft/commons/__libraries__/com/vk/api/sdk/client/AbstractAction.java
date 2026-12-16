// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

public abstract class AbstractAction
{
    private VkApiClient vkApiClient;
    
    public AbstractAction(final VkApiClient vkApiClient) {
        this.vkApiClient = vkApiClient;
    }
    
    protected VkApiClient getClient() {
        return this.vkApiClient;
    }
}
