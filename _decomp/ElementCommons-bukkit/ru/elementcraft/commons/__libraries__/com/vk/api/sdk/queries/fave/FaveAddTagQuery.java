// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.AddTagPosition;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.responses.AddTagResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveAddTagQuery extends AbstractQueryBuilder<FaveAddTagQuery, AddTagResponse>
{
    public FaveAddTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.addTag", AddTagResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("name")
    public FaveAddTagQuery name(final String value) {
        return ((AbstractQueryBuilder<FaveAddTagQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("position")
    public FaveAddTagQuery position(final AddTagPosition value) {
        return ((AbstractQueryBuilder<FaveAddTagQuery, R>)this).unsafeParam("position", (EnumParam)value);
    }
    
    @Override
    protected FaveAddTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
