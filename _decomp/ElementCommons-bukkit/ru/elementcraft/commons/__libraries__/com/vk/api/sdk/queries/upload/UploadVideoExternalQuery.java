// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import java.lang.reflect.Type;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;

public class UploadVideoExternalQuery extends UploadQueryBuilder<UploadVideoExternalQuery, OkResponse>
{
    public UploadVideoExternalQuery(final VkApiClient client, final String uploadUrl) {
        super(client, uploadUrl, null, OkResponse.class);
    }
    
    @Override
    protected UploadVideoExternalQuery getThis() {
        return this;
    }
}
