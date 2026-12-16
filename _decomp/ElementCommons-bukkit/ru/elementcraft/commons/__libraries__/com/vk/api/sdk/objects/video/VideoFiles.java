// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class VideoFiles implements Validable
{
    @SerializedName("external")
    private URI external;
    @SerializedName("flv_320")
    private URI flv320;
    @SerializedName("mp4_1080")
    private URI mp41080;
    @SerializedName("mp4_144")
    private URI mp4144;
    @SerializedName("mp4_1440")
    private URI mp41440;
    @SerializedName("mp4_2160")
    private URI mp42160;
    @SerializedName("mp4_240")
    private URI mp4240;
    @SerializedName("mp4_360")
    private URI mp4360;
    @SerializedName("mp4_480")
    private URI mp4480;
    @SerializedName("mp4_720")
    private URI mp4720;
    
    public URI getExternal() {
        return this.external;
    }
    
    public VideoFiles setExternal(final URI external) {
        this.external = external;
        return this;
    }
    
    public URI getFlv320() {
        return this.flv320;
    }
    
    public VideoFiles setFlv320(final URI flv320) {
        this.flv320 = flv320;
        return this;
    }
    
    public URI getMp41080() {
        return this.mp41080;
    }
    
    public VideoFiles setMp41080(final URI mp41080) {
        this.mp41080 = mp41080;
        return this;
    }
    
    public URI getMp4144() {
        return this.mp4144;
    }
    
    public VideoFiles setMp4144(final URI mp4144) {
        this.mp4144 = mp4144;
        return this;
    }
    
    public URI getMp41440() {
        return this.mp41440;
    }
    
    public VideoFiles setMp41440(final URI mp41440) {
        this.mp41440 = mp41440;
        return this;
    }
    
    public URI getMp42160() {
        return this.mp42160;
    }
    
    public VideoFiles setMp42160(final URI mp42160) {
        this.mp42160 = mp42160;
        return this;
    }
    
    public URI getMp4240() {
        return this.mp4240;
    }
    
    public VideoFiles setMp4240(final URI mp4240) {
        this.mp4240 = mp4240;
        return this;
    }
    
    public URI getMp4360() {
        return this.mp4360;
    }
    
    public VideoFiles setMp4360(final URI mp4360) {
        this.mp4360 = mp4360;
        return this;
    }
    
    public URI getMp4480() {
        return this.mp4480;
    }
    
    public VideoFiles setMp4480(final URI mp4480) {
        this.mp4480 = mp4480;
        return this;
    }
    
    public URI getMp4720() {
        return this.mp4720;
    }
    
    public VideoFiles setMp4720(final URI mp4720) {
        this.mp4720 = mp4720;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mp42160, this.mp41080, this.external, this.mp4144, this.mp4720, this.flv320, this.mp4480, this.mp41440, this.mp4360, this.mp4240);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoFiles videoFiles = (VideoFiles)o;
        return Objects.equals(this.mp4480, videoFiles.mp4480) && Objects.equals(this.mp4360, videoFiles.mp4360) && Objects.equals(this.external, videoFiles.external) && Objects.equals(this.mp41080, videoFiles.mp41080) && Objects.equals(this.flv320, videoFiles.flv320) && Objects.equals(this.mp4720, videoFiles.mp4720) && Objects.equals(this.mp41440, videoFiles.mp41440) && Objects.equals(this.mp4144, videoFiles.mp4144) && Objects.equals(this.mp4240, videoFiles.mp4240) && Objects.equals(this.mp42160, videoFiles.mp42160);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoFiles{");
        sb.append("mp4480=").append(this.mp4480);
        sb.append(", mp4360=").append(this.mp4360);
        sb.append(", external=").append(this.external);
        sb.append(", mp41080=").append(this.mp41080);
        sb.append(", flv320=").append(this.flv320);
        sb.append(", mp4720=").append(this.mp4720);
        sb.append(", mp41440=").append(this.mp41440);
        sb.append(", mp4144=").append(this.mp4144);
        sb.append(", mp4240=").append(this.mp4240);
        sb.append(", mp42160=").append(this.mp42160);
        sb.append('}');
        return sb.toString();
    }
}
