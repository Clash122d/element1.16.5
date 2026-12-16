// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsGetUploadURLQuery extends AbstractQueryBuilder<LeadFormsGetUploadURLQuery, URI>
{
    public LeadFormsGetUploadURLQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.getUploadURL", URI.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected LeadFormsGetUploadURLQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
