// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.search.SearchGetHintsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Search extends AbstractAction
{
    public Search(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("search.getHints")
    public SearchGetHintsQuery getHints(final UserActor actor) {
        return new SearchGetHintsQuery(this.getClient(), actor);
    }
}
