// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.JoinChatByInviteLinkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesJoinChatByInviteLinkQuery extends AbstractQueryBuilder<MessagesJoinChatByInviteLinkQuery, JoinChatByInviteLinkResponse>
{
    public MessagesJoinChatByInviteLinkQuery(final VkApiClient client, final UserActor actor, final String link) {
        super(client, "messages.joinChatByInviteLink", JoinChatByInviteLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.link(link);
    }
    
    public MessagesJoinChatByInviteLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.joinChatByInviteLink", JoinChatByInviteLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("link")
    public MessagesJoinChatByInviteLinkQuery link(final String value) {
        return ((AbstractQueryBuilder<MessagesJoinChatByInviteLinkQuery, R>)this).unsafeParam("link", value);
    }
    
    @Override
    protected MessagesJoinChatByInviteLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("link", "access_token");
    }
}
