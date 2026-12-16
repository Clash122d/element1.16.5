// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.StickerNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Product implements Validable
{
    @SerializedName("active")
    private BoolInt active;
    @SerializedName("base_id")
    private Integer baseId;
    @SerializedName("copyright")
    private String copyright;
    @SerializedName("description_lang_key")
    private String descriptionLangKey;
    @SerializedName("has_animation")
    private Boolean hasAnimation;
    @SerializedName("icon")
    private ProductIcon icon;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_new")
    private Boolean isNew;
    @SerializedName("is_popup")
    private Boolean isPopup;
    @SerializedName("is_vmoji")
    private Boolean isVmoji;
    @SerializedName("payment_region")
    private String paymentRegion;
    @SerializedName("previews")
    private List<Image> previews;
    @SerializedName("promoted")
    private BoolInt promoted;
    @SerializedName("purchase_date")
    private Integer purchaseDate;
    @SerializedName("purchased")
    private BoolInt purchased;
    @SerializedName("stickers")
    private List<StickerNew> stickers;
    @SerializedName("style_ids")
    private List<Integer> styleIds;
    @SerializedName("style_sticker_ids")
    private List<Integer> styleStickerIds;
    @SerializedName("subtitle")
    private String subtitle;
    @SerializedName("title")
    private String title;
    @SerializedName("title_lang_key")
    private String titleLangKey;
    @SerializedName("type")
    @Required
    private ProductType type;
    @SerializedName("url")
    private URI url;
    
    public boolean isActive() {
        return this.active == BoolInt.YES;
    }
    
    public BoolInt getActive() {
        return this.active;
    }
    
    public Integer getBaseId() {
        return this.baseId;
    }
    
    public Product setBaseId(final Integer baseId) {
        this.baseId = baseId;
        return this;
    }
    
    public String getCopyright() {
        return this.copyright;
    }
    
    public Product setCopyright(final String copyright) {
        this.copyright = copyright;
        return this;
    }
    
    public String getDescriptionLangKey() {
        return this.descriptionLangKey;
    }
    
    public Product setDescriptionLangKey(final String descriptionLangKey) {
        this.descriptionLangKey = descriptionLangKey;
        return this;
    }
    
    public Boolean getHasAnimation() {
        return this.hasAnimation;
    }
    
    public Product setHasAnimation(final Boolean hasAnimation) {
        this.hasAnimation = hasAnimation;
        return this;
    }
    
    public ProductIcon getIcon() {
        return this.icon;
    }
    
    public Product setIcon(final ProductIcon icon) {
        this.icon = icon;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Product setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsNew() {
        return this.isNew;
    }
    
    public Product setIsNew(final Boolean isNew) {
        this.isNew = isNew;
        return this;
    }
    
    public Boolean getIsPopup() {
        return this.isPopup;
    }
    
    public Product setIsPopup(final Boolean isPopup) {
        this.isPopup = isPopup;
        return this;
    }
    
    public Boolean getIsVmoji() {
        return this.isVmoji;
    }
    
    public Product setIsVmoji(final Boolean isVmoji) {
        this.isVmoji = isVmoji;
        return this;
    }
    
    public String getPaymentRegion() {
        return this.paymentRegion;
    }
    
    public Product setPaymentRegion(final String paymentRegion) {
        this.paymentRegion = paymentRegion;
        return this;
    }
    
    public List<Image> getPreviews() {
        return this.previews;
    }
    
    public Product setPreviews(final List<Image> previews) {
        this.previews = previews;
        return this;
    }
    
    public boolean isPromoted() {
        return this.promoted == BoolInt.YES;
    }
    
    public BoolInt getPromoted() {
        return this.promoted;
    }
    
    public Integer getPurchaseDate() {
        return this.purchaseDate;
    }
    
    public Product setPurchaseDate(final Integer purchaseDate) {
        this.purchaseDate = purchaseDate;
        return this;
    }
    
    public boolean isPurchased() {
        return this.purchased == BoolInt.YES;
    }
    
    public BoolInt getPurchased() {
        return this.purchased;
    }
    
    public List<StickerNew> getStickers() {
        return this.stickers;
    }
    
    public Product setStickers(final List<StickerNew> stickers) {
        this.stickers = stickers;
        return this;
    }
    
    public List<Integer> getStyleIds() {
        return this.styleIds;
    }
    
    public Product setStyleIds(final List<Integer> styleIds) {
        this.styleIds = styleIds;
        return this;
    }
    
    public List<Integer> getStyleStickerIds() {
        return this.styleStickerIds;
    }
    
    public Product setStyleStickerIds(final List<Integer> styleStickerIds) {
        this.styleStickerIds = styleStickerIds;
        return this;
    }
    
    public String getSubtitle() {
        return this.subtitle;
    }
    
    public Product setSubtitle(final String subtitle) {
        this.subtitle = subtitle;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Product setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getTitleLangKey() {
        return this.titleLangKey;
    }
    
    public Product setTitleLangKey(final String titleLangKey) {
        this.titleLangKey = titleLangKey;
        return this;
    }
    
    public ProductType getType() {
        return this.type;
    }
    
    public Product setType(final ProductType type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Product setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.copyright, this.purchaseDate, this.isPopup, this.hasAnimation, this.icon, this.active, this.baseId, this.isNew, this.promoted, this.title, this.type, this.url, this.styleIds, this.descriptionLangKey, this.purchased, this.isVmoji, this.styleStickerIds, this.subtitle, this.previews, this.stickers, this.paymentRegion, this.id, this.titleLangKey);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Product product = (Product)o;
        return Objects.equals(this.copyright, product.copyright) && Objects.equals(this.baseId, product.baseId) && Objects.equals(this.isNew, product.isNew) && Objects.equals(this.icon, product.icon) && Objects.equals(this.active, product.active) && Objects.equals(this.paymentRegion, product.paymentRegion) && Objects.equals(this.titleLangKey, product.titleLangKey) && Objects.equals(this.promoted, product.promoted) && Objects.equals(this.title, product.title) && Objects.equals(this.type, product.type) && Objects.equals(this.hasAnimation, product.hasAnimation) && Objects.equals(this.url, product.url) && Objects.equals(this.isVmoji, product.isVmoji) && Objects.equals(this.purchased, product.purchased) && Objects.equals(this.styleStickerIds, product.styleStickerIds) && Objects.equals(this.isPopup, product.isPopup) && Objects.equals(this.styleIds, product.styleIds) && Objects.equals(this.descriptionLangKey, product.descriptionLangKey) && Objects.equals(this.subtitle, product.subtitle) && Objects.equals(this.previews, product.previews) && Objects.equals(this.stickers, product.stickers) && Objects.equals(this.id, product.id) && Objects.equals(this.purchaseDate, product.purchaseDate);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Product{");
        sb.append("copyright='").append(this.copyright).append("'");
        sb.append(", baseId=").append(this.baseId);
        sb.append(", isNew=").append(this.isNew);
        sb.append(", icon=").append(this.icon);
        sb.append(", active=").append(this.active);
        sb.append(", paymentRegion='").append(this.paymentRegion).append("'");
        sb.append(", titleLangKey='").append(this.titleLangKey).append("'");
        sb.append(", promoted=").append(this.promoted);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", hasAnimation=").append(this.hasAnimation);
        sb.append(", url=").append(this.url);
        sb.append(", isVmoji=").append(this.isVmoji);
        sb.append(", purchased=").append(this.purchased);
        sb.append(", styleStickerIds=").append(this.styleStickerIds);
        sb.append(", isPopup=").append(this.isPopup);
        sb.append(", styleIds=").append(this.styleIds);
        sb.append(", descriptionLangKey='").append(this.descriptionLangKey).append("'");
        sb.append(", subtitle='").append(this.subtitle).append("'");
        sb.append(", previews=").append(this.previews);
        sb.append(", stickers=").append(this.stickers);
        sb.append(", id=").append(this.id);
        sb.append(", purchaseDate=").append(this.purchaseDate);
        sb.append('}');
        return sb.toString();
    }
}
