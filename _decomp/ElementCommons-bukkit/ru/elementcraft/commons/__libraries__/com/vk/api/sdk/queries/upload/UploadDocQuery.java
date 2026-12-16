// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import java.lang.reflect.Type;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses.DocUploadResponse;

public class UploadDocQuery extends UploadQueryBuilder<UploadDocQuery, DocUploadResponse>
{
    public UploadDocQuery(final VkApiClient client, final String uploadUrl, final Map<String, File> files) {
        super(client, uploadUrl, files, DocUploadResponse.class);
    }
    
    @Override
    protected UploadDocQuery getThis() {
        return this;
    }
}
