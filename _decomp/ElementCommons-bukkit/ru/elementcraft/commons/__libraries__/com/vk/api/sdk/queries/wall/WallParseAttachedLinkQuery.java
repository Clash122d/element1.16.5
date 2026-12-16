// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.ParseAttachedLinkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallParseAttachedLinkQuery extends AbstractQueryBuilder<WallParseAttachedLinkQuery, ParseAttachedLinkResponse>
{
    public WallParseAttachedLinkQuery(final VkApiClient client, final UserActor actor, final JsonObject... links) {
        super(client, "wall.parseAttachedLink", ParseAttachedLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.links(links);
    }
    
    public WallParseAttachedLinkQuery(final VkApiClient client, final UserActor actor, final List<JsonObject> links) {
        super(client, "wall.parseAttachedLink", ParseAttachedLinkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.links(links);
    }
    
    public WallParseAttachedLinkQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.parseAttachedLink", ParseAttachedLinkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public WallParseAttachedLinkQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("name_case")
    public WallParseAttachedLinkQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("links")
    public WallParseAttachedLinkQuery links(final JsonObject... value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("links", new Gson().toJson(value));
    }
    
    @ApiParam("links")
    public WallParseAttachedLinkQuery links(final List<JsonObject> value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("links", new Gson().toJson(value));
    }
    
    @ApiParam("fields")
    public WallParseAttachedLinkQuery fields(final String... value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public WallParseAttachedLinkQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<WallParseAttachedLinkQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallParseAttachedLinkQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("links", "access_token");
    }
}
