// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.docs;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.GetMessagesUploadServerType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.GetUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DocsGetMessagesUploadServerQuery extends AbstractQueryBuilder<DocsGetMessagesUploadServerQuery, GetUploadServerResponse>
{
    public DocsGetMessagesUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "docs.getMessagesUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public DocsGetMessagesUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "docs.getMessagesUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public DocsGetMessagesUploadServerQuery type(final GetMessagesUploadServerType value) {
        return ((AbstractQueryBuilder<DocsGetMessagesUploadServerQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("peer_id")
    public DocsGetMessagesUploadServerQuery peerId(final Integer value) {
        return ((AbstractQueryBuilder<DocsGetMessagesUploadServerQuery, R>)this).unsafeParam("peer_id", (int)value);
    }
    
    @Override
    protected DocsGetMessagesUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
