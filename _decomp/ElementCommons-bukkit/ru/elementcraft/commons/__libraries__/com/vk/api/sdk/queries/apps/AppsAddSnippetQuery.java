// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.AddSnippetButton;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.AddSnippetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsAddSnippetQuery extends AbstractQueryBuilder<AppsAddSnippetQuery, AddSnippetResponse>
{
    public AppsAddSnippetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.addSnippet", AddSnippetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("snippet_id")
    public AppsAddSnippetQuery snippetId(final Integer value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("snippet_id", (int)value);
    }
    
    @ApiParam("title")
    public AppsAddSnippetQuery title(final String value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public AppsAddSnippetQuery description(final String value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("image_url")
    public AppsAddSnippetQuery imageUrl(final String value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("image_url", value);
    }
    
    @ApiParam("small_image_url")
    public AppsAddSnippetQuery smallImageUrl(final String value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("small_image_url", value);
    }
    
    @ApiParam("button")
    public AppsAddSnippetQuery button(final AddSnippetButton value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("button", (EnumParam)value);
    }
    
    @ApiParam("vk_ref")
    public AppsAddSnippetQuery vkRef(final String... value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("vk_ref", value);
    }
    
    @ApiParam("vk_ref")
    public AppsAddSnippetQuery vkRef(final List<String> value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("vk_ref", value);
    }
    
    @ApiParam("group_id")
    public AppsAddSnippetQuery groupId(final Long... value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("group_id")
    public AppsAddSnippetQuery groupId(final List<Long> value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("hash")
    public AppsAddSnippetQuery hash(final String... value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("hash")
    public AppsAddSnippetQuery hash(final List<String> value) {
        return ((AbstractQueryBuilder<AppsAddSnippetQuery, R>)this).unsafeParam("hash", value);
    }
    
    @Override
    protected AppsAddSnippetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
