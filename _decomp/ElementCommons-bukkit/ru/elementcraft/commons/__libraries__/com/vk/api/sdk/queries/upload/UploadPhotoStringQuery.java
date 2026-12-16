// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.upload;

import java.lang.reflect.Type;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;

public class UploadPhotoStringQuery extends UploadQueryBuilder<UploadPhotoStringQuery, String>
{
    public UploadPhotoStringQuery(final VkApiClient client, final String uploadUrl, final Map<String, File> files) {
        super(client, uploadUrl, files, String.class);
    }
    
    @Override
    protected UploadPhotoStringQuery getThis() {
        return this;
    }
}
