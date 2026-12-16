// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.SetChatPhotoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSetChatPhotoQuery extends AbstractQueryBuilder<MessagesSetChatPhotoQuery, SetChatPhotoResponse>
{
    public MessagesSetChatPhotoQuery(final VkApiClient client, final GroupActor actor, final String file) {
        super(client, "messages.setChatPhoto", SetChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
        this.file(file);
    }
    
    public MessagesSetChatPhotoQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.setChatPhoto", SetChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesSetChatPhotoQuery(final VkApiClient client, final UserActor actor, final String file) {
        super(client, "messages.setChatPhoto", SetChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
        this.file(file);
    }
    
    public MessagesSetChatPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.setChatPhoto", SetChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("file")
    public MessagesSetChatPhotoQuery file(final String value) {
        return ((AbstractQueryBuilder<MessagesSetChatPhotoQuery, R>)this).unsafeParam("file", value);
    }
    
    @Override
    protected MessagesSetChatPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("file", "access_token");
    }
}
