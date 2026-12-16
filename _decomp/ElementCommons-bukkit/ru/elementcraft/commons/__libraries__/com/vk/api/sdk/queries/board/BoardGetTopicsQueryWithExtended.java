// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.GetTopicsPreview;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.GetTopicsOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses.GetTopicsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardGetTopicsQueryWithExtended extends AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, GetTopicsExtendedResponse>
{
    public BoardGetTopicsQueryWithExtended(final VkApiClient client, final ServiceActor actor, final Long groupId) {
        super(client, "board.getTopics", GetTopicsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.extended(true);
    }
    
    public BoardGetTopicsQueryWithExtended(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "board.getTopics", GetTopicsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.extended(true);
    }
    
    @ApiParam("group_id")
    public BoardGetTopicsQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("order")
    public BoardGetTopicsQueryWithExtended order(final GetTopicsOrder value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("order", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public BoardGetTopicsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public BoardGetTopicsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected BoardGetTopicsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("preview")
    public BoardGetTopicsQueryWithExtended preview(final GetTopicsPreview value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("preview", (EnumParam)value);
    }
    
    @ApiParam("preview_length")
    public BoardGetTopicsQueryWithExtended previewLength(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("topic_ids")
    public BoardGetTopicsQueryWithExtended topicIds(final Integer... value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("topic_ids", value);
    }
    
    @ApiParam("topic_ids")
    public BoardGetTopicsQueryWithExtended topicIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQueryWithExtended, R>)this).unsafeParam("topic_ids", value);
    }
    
    @Override
    protected BoardGetTopicsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
