// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocUploadResponse implements Validable
{
    @SerializedName("file")
    private String file;
    
    public String getFile() {
        return this.file;
    }
    
    public DocUploadResponse setFile(final String file) {
        this.file = file;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.file);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocUploadResponse docUploadResponse = (DocUploadResponse)o;
        return Objects.equals(this.file, docUploadResponse.file);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocUploadResponse{");
        sb.append("file='").append(this.file).append("'");
        sb.append('}');
        return sb.toString();
    }
}
