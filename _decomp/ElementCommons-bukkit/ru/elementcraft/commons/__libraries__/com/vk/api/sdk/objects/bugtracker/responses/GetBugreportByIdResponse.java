// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.Bugreport;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetBugreportByIdResponse implements Validable
{
    @SerializedName("bugreport")
    private Bugreport bugreport;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public Bugreport getBugreport() {
        return this.bugreport;
    }
    
    public GetBugreportByIdResponse setBugreport(final Bugreport bugreport) {
        this.bugreport = bugreport;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetBugreportByIdResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.bugreport, this.profiles);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetBugreportByIdResponse getBugreportByIdResponse = (GetBugreportByIdResponse)o;
        return Objects.equals(this.bugreport, getBugreportByIdResponse.bugreport) && Objects.equals(this.profiles, getBugreportByIdResponse.profiles);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetBugreportByIdResponse{");
        sb.append("bugreport=").append(this.bugreport);
        sb.append(", profiles=").append(this.profiles);
        sb.append('}');
        return sb.toString();
    }
}
