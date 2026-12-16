// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.UploadResult;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.SaveResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesSaveQuery extends AbstractQueryBuilder<StoriesSaveQuery, SaveResponse>
{
    public StoriesSaveQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StoriesSaveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.save", SaveResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public StoriesSaveQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("upload_results")
    public StoriesSaveQuery uploadResults(final String... value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("upload_results", value);
    }
    
    @ApiParam("upload_results")
    public StoriesSaveQuery uploadResults(final List<String> value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("upload_results", value);
    }
    
    @ApiParam("upload_results_json")
    public StoriesSaveQuery uploadResultsJson(final UploadResult... value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("upload_results_json", new Gson().toJson(value));
    }
    
    @ApiParam("upload_results_json")
    public StoriesSaveQuery uploadResultsJson(final List<UploadResult> value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("upload_results_json", new Gson().toJson(value));
    }
    
    @ApiParam("fields")
    public StoriesSaveQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesSaveQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesSaveQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesSaveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
