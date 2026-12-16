// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PrettyCard implements PrettyCardOrError, Validable
{
    @SerializedName("button")
    private ButtonOneOf button;
    @SerializedName("button_text")
    private String buttonText;
    @SerializedName("card_id")
    @Required
    private String cardId;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("inner_type")
    @Required
    private PrettyCardInnerType innerType;
    @SerializedName("link_url")
    @Required
    private String linkUrl;
    @SerializedName("photo")
    @Required
    private String photo;
    @SerializedName("price")
    private String price;
    @SerializedName("price_old")
    private String priceOld;
    @SerializedName("title")
    @Required
    private String title;
    
    public ButtonOneOf getButton() {
        return this.button;
    }
    
    public PrettyCard setButton(final ButtonOneOf button) {
        this.button = button;
        return this;
    }
    
    public String getButtonText() {
        return this.buttonText;
    }
    
    public PrettyCard setButtonText(final String buttonText) {
        this.buttonText = buttonText;
        return this;
    }
    
    public String getCardId() {
        return this.cardId;
    }
    
    public PrettyCard setCardId(final String cardId) {
        this.cardId = cardId;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public PrettyCard setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public PrettyCardInnerType getInnerType() {
        return this.innerType;
    }
    
    public PrettyCard setInnerType(final PrettyCardInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public String getLinkUrl() {
        return this.linkUrl;
    }
    
    public PrettyCard setLinkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public PrettyCard setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public String getPrice() {
        return this.price;
    }
    
    public PrettyCard setPrice(final String price) {
        this.price = price;
        return this;
    }
    
    public String getPriceOld() {
        return this.priceOld;
    }
    
    public PrettyCard setPriceOld(final String priceOld) {
        this.priceOld = priceOld;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public PrettyCard setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.button, this.buttonText, this.images, this.price, this.priceOld, this.cardId, this.innerType, this.linkUrl, this.photo, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PrettyCard prettyCard = (PrettyCard)o;
        return Objects.equals(this.button, prettyCard.button) && Objects.equals(this.priceOld, prettyCard.priceOld) && Objects.equals(this.images, prettyCard.images) && Objects.equals(this.innerType, prettyCard.innerType) && Objects.equals(this.price, prettyCard.price) && Objects.equals(this.linkUrl, prettyCard.linkUrl) && Objects.equals(this.photo, prettyCard.photo) && Objects.equals(this.buttonText, prettyCard.buttonText) && Objects.equals(this.title, prettyCard.title) && Objects.equals(this.cardId, prettyCard.cardId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PrettyCard{");
        sb.append("button=").append(this.button);
        sb.append(", priceOld='").append(this.priceOld).append("'");
        sb.append(", images=").append(this.images);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", price='").append(this.price).append("'");
        sb.append(", linkUrl='").append(this.linkUrl).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", buttonText='").append(this.buttonText).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", cardId='").append(this.cardId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
