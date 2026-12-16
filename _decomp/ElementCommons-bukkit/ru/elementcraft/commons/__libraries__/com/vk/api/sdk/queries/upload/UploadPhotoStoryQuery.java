// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import java.lang.reflect.Type;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.UploadResponse;

public class UploadPhotoStoryQuery extends UploadQueryBuilder<UploadPhotoStoryQuery, UploadResponse>
{
    public UploadPhotoStoryQuery(final VkApiClient client, final String uploadUrl, final Map<String, File> files) {
        super(client, uploadUrl, files, UploadResponse.class);
    }
    
    @Override
    protected UploadPhotoStoryQuery getThis() {
        return this;
    }
}
