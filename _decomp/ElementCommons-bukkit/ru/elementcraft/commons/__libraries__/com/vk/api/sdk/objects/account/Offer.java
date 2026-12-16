// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Offer implements Validable
{
    @SerializedName("currency_amount")
    private Number currencyAmount;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    private Integer id;
    @SerializedName("img")
    private URI img;
    @SerializedName("instruction")
    private String instruction;
    @SerializedName("instruction_html")
    private String instructionHtml;
    @SerializedName("link_id")
    private Integer linkId;
    @SerializedName("link_type")
    private OfferLinkType linkType;
    @SerializedName("price")
    private Integer price;
    @SerializedName("short_description")
    private String shortDescription;
    @SerializedName("tag")
    private String tag;
    @SerializedName("title")
    private String title;
    
    public Number getCurrencyAmount() {
        return this.currencyAmount;
    }
    
    public Offer setCurrencyAmount(final Number currencyAmount) {
        this.currencyAmount = currencyAmount;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Offer setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Offer setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public URI getImg() {
        return this.img;
    }
    
    public Offer setImg(final URI img) {
        this.img = img;
        return this;
    }
    
    public String getInstruction() {
        return this.instruction;
    }
    
    public Offer setInstruction(final String instruction) {
        this.instruction = instruction;
        return this;
    }
    
    public String getInstructionHtml() {
        return this.instructionHtml;
    }
    
    public Offer setInstructionHtml(final String instructionHtml) {
        this.instructionHtml = instructionHtml;
        return this;
    }
    
    public Integer getLinkId() {
        return this.linkId;
    }
    
    public Offer setLinkId(final Integer linkId) {
        this.linkId = linkId;
        return this;
    }
    
    public OfferLinkType getLinkType() {
        return this.linkType;
    }
    
    public Offer setLinkType(final OfferLinkType linkType) {
        this.linkType = linkType;
        return this;
    }
    
    public Integer getPrice() {
        return this.price;
    }
    
    public Offer setPrice(final Integer price) {
        this.price = price;
        return this;
    }
    
    public String getShortDescription() {
        return this.shortDescription;
    }
    
    public Offer setShortDescription(final String shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }
    
    public String getTag() {
        return this.tag;
    }
    
    public Offer setTag(final String tag) {
        this.tag = tag;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Offer setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.img, this.linkId, this.instruction, this.price, this.currencyAmount, this.description, this.linkType, this.shortDescription, this.id, this.tag, this.title, this.instructionHtml);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Offer offer = (Offer)o;
        return Objects.equals(this.linkType, offer.linkType) && Objects.equals(this.shortDescription, offer.shortDescription) && Objects.equals(this.currencyAmount, offer.currencyAmount) && Objects.equals(this.img, offer.img) && Objects.equals(this.instruction, offer.instruction) && Objects.equals(this.price, offer.price) && Objects.equals(this.description, offer.description) && Objects.equals(this.instructionHtml, offer.instructionHtml) && Objects.equals(this.id, offer.id) && Objects.equals(this.tag, offer.tag) && Objects.equals(this.title, offer.title) && Objects.equals(this.linkId, offer.linkId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Offer{");
        sb.append("linkType='").append(this.linkType).append("'");
        sb.append(", shortDescription='").append(this.shortDescription).append("'");
        sb.append(", currencyAmount=").append(this.currencyAmount);
        sb.append(", img=").append(this.img);
        sb.append(", instruction='").append(this.instruction).append("'");
        sb.append(", price=").append(this.price);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", instructionHtml='").append(this.instructionHtml).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", tag='").append(this.tag).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", linkId=").append(this.linkId);
        sb.append('}');
        return sb.toString();
    }
}
