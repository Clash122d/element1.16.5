// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.translation;

import lombok.Generated;
import lombok.NonNull;
import splug.slib.utils.strings.StringsSimilarity;
import org.bukkit.entity.EntityType;

public enum EntityTypeRussianName
{
    DROPPED_ITEM(EntityType.DROPPED_ITEM, "\u0412\u044b\u0431\u0440\u043e\u0448\u0435\u043d\u043d\u044b\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442"), 
    EXPERIENCE_ORB(EntityType.EXPERIENCE_ORB, "\u041e\u043f\u044b\u0442"), 
    AREA_EFFECT_CLOUD(EntityType.AREA_EFFECT_CLOUD, "\u041e\u0431\u043b\u0430\u043a\u043e \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u0432"), 
    ELDER_GUARDIAN(EntityType.ELDER_GUARDIAN, "\u0414\u0440\u0435\u0432\u043d\u0438\u0439 \u0441\u0442\u0440\u0430\u0436"), 
    WITHER_SKELETON(EntityType.WITHER_SKELETON, "\u0412\u0438\u0437\u0435\u0440-\u0441\u043a\u0435\u043b\u0435\u0442"), 
    STRAY(EntityType.STRAY, "\u0417\u0438\u043c\u043e\u0433\u043e\u0440"), 
    EGG(EntityType.EGG, "\u0411\u0440\u043e\u0448\u0435\u043d\u043d\u043e\u0435 \u044f\u0439\u0446\u043e"), 
    LEASH_HITCH(EntityType.LEASH_HITCH, "\u0423\u0437\u0435\u043b \u043f\u043e\u0432\u043e\u0434\u043a\u0430"), 
    PAINTING(EntityType.PAINTING, "\u041a\u0430\u0440\u0442\u0438\u043d\u0430"), 
    ARROW(EntityType.ARROW, "\u0421\u0442\u0440\u0435\u043b\u0430"), 
    SNOWBALL(EntityType.SNOWBALL, "\u0421\u043d\u0435\u0436\u043e\u043a"), 
    FIREBALL(EntityType.FIREBALL, "\u0424\u0430\u0439\u0435\u0440\u0431\u043e\u043b"), 
    SMALL_FIREBALL(EntityType.SMALL_FIREBALL, "\u041c\u0430\u043b\u044b\u0439 \u0444\u0430\u0439\u0435\u0440\u0431\u043e\u043b"), 
    ENDER_PEARL(EntityType.ENDER_PEARL, "\u0411\u0440\u043e\u0448\u0435\u043d\u043d\u044b\u0439 \u044d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u0443\u0433"), 
    ENDER_SIGNAL(EntityType.ENDER_SIGNAL, "\u041e\u043a\u043e \u042d\u043d\u0434\u0435\u0440\u0430"), 
    SPLASH_POTION(EntityType.SPLASH_POTION, "\u0417\u0435\u043b\u044c\u0435"), 
    THROWN_EXP_BOTTLE(EntityType.THROWN_EXP_BOTTLE, "\u0411\u0440\u043e\u0448\u0435\u043d\u043d\u044b\u0439 \u043f\u0443\u0437\u044b\u0440\u0451\u043a \u043e\u043f\u044b\u0442\u0430"), 
    ITEM_FRAME(EntityType.ITEM_FRAME, "\u0420\u0430\u043c\u043a\u0430"), 
    WITHER_SKULL(EntityType.WITHER_SKULL, "\u0427\u0435\u0440\u0435\u043f \u0432\u0438\u0437\u0435\u0440\u0430"), 
    PRIMED_TNT(EntityType.PRIMED_TNT, "\u0410\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u044b\u0439 \u0434\u0438\u043d\u0430\u043c\u0438\u0442"), 
    FALLING_BLOCK(EntityType.FALLING_BLOCK, "\u041f\u0430\u0434\u0430\u044e\u0449\u0438\u0439 \u0431\u043b\u043e\u043a"), 
    FIREWORK(EntityType.FIREWORK, "\u0424\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a"), 
    HUSK(EntityType.HUSK, "\u041a\u0430\u0434\u0430\u0432\u0440"), 
    SPECTRAL_ARROW(EntityType.SPECTRAL_ARROW, "\u0421\u043f\u0435\u043a\u0442\u0440\u0430\u043b\u044c\u043d\u0430\u044f \u0441\u0442\u0440\u0435\u043b\u0430"), 
    SHULKER_BULLET(EntityType.SHULKER_BULLET, "\u0421\u043d\u0430\u0440\u044f\u0434 \u0448\u0430\u043b\u043a\u0435\u0440\u0430"), 
    DRAGON_FIREBALL(EntityType.DRAGON_FIREBALL, "\u0424\u0430\u0439\u0435\u0440\u0431\u043e\u043b \u0434\u0440\u0430\u043a\u043e\u043d\u0430"), 
    ZOMBIE_VILLAGER(EntityType.ZOMBIE_VILLAGER, "\u041a\u0440\u0435\u0441\u0442\u044c\u044f\u043d\u0438\u043d-\u0437\u043e\u043c\u0431\u0438"), 
    SKELETON_HORSE(EntityType.SKELETON_HORSE, "\u041b\u043e\u0448\u0430\u0434\u044c-\u0441\u043a\u0435\u043b\u0435\u0442"), 
    ZOMBIE_HORSE(EntityType.ZOMBIE_HORSE, "\u041b\u043e\u0448\u0430\u0434\u044c-\u0437\u043e\u043c\u0431\u0438"), 
    ARMOR_STAND(EntityType.ARMOR_STAND, "\u0421\u0442\u043e\u0439\u043a\u0430 \u0434\u043b\u044f \u0431\u0440\u043e\u043d\u0438"), 
    DONKEY(EntityType.DONKEY, "\u041e\u0441\u0451\u043b"), 
    MULE(EntityType.MULE, "\u041c\u0443\u043b"), 
    EVOKER_FANGS(EntityType.EVOKER_FANGS, "\u041a\u043b\u044b\u043a\u0438 \u0437\u0430\u043a\u043b\u0438\u043d\u0430\u0442\u0435\u043b\u044f"), 
    EVOKER(EntityType.EVOKER, "\u0417\u0430\u043a\u043b\u0438\u043d\u0430\u0442\u0435\u043b\u044c"), 
    VEX(EntityType.VEX, "\u0412\u0440\u0435\u0434\u0438\u043d\u0430"), 
    VINDICATOR(EntityType.VINDICATOR, "\u041f\u043e\u0431\u043e\u0440\u043d\u0438\u043a"), 
    ILLUSIONER(EntityType.ILLUSIONER, "\u0418\u043b\u043b\u044e\u0437\u043e\u0440"), 
    MINECART_COMMAND(EntityType.MINECART_COMMAND, "\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430 \u0441 \u043a\u043e\u043c\u0430\u043d\u0434\u043d\u044b\u043c \u0431\u043b\u043e\u043a\u043e\u043c"), 
    BOAT(EntityType.BOAT, "\u041b\u043e\u0434\u043a\u0430"), 
    MINECART(EntityType.MINECART, "\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430"), 
    MINECART_CHEST(EntityType.MINECART_CHEST, "\u0413\u0440\u0443\u0437\u043e\u0432\u0430\u044f \u0432\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430"), 
    MINECART_FURNACE(EntityType.MINECART_FURNACE, "\u0421\u0430\u043c\u043e\u0445\u043e\u0434\u043d\u0430\u044f \u0432\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430"), 
    MINECART_TNT(EntityType.MINECART_TNT, "\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430 \u0441 \u0434\u0438\u043d\u0430\u043c\u0438\u0442\u043e\u043c"), 
    MINECART_HOPPER(EntityType.MINECART_HOPPER, "\u0417\u0430\u0433\u0440\u0443\u0437\u043e\u0447\u043d\u0430\u044f \u0432\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430"), 
    MINECART_MOB_SPAWNER(EntityType.MINECART_MOB_SPAWNER, "\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430 \u0441 \u0440\u0430\u0441\u0441\u0430\u0434\u043d\u0438\u043a\u043e\u043c"), 
    CREEPER(EntityType.CREEPER, "\u041a\u0440\u0438\u043f\u0435\u0440"), 
    SKELETON(EntityType.SKELETON, "\u0421\u043a\u0435\u043b\u0435\u0442"), 
    SPIDER(EntityType.SPIDER, "\u041f\u0430\u0443\u043a"), 
    GIANT(EntityType.GIANT, "\u0413\u0438\u0433\u0430\u043d\u0442"), 
    ZOMBIE(EntityType.ZOMBIE, "\u0417\u043e\u043c\u0431\u0438"), 
    SLIME(EntityType.SLIME, "\u0421\u043b\u0438\u0437\u0435\u043d\u044c"), 
    GHAST(EntityType.GHAST, "\u0413\u0430\u0441\u0442"), 
    ZOMBIFIED_PIGLIN(EntityType.ZOMBIFIED_PIGLIN, "\u0417\u043e\u043c\u0431\u0438\u0444\u0438\u0446\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u044b\u0439 \u043f\u0438\u0433\u043b\u0438\u043d"), 
    ENDERMAN(EntityType.ENDERMAN, "\u042d\u043d\u0434\u0435\u0440\u043c\u0435\u043d"), 
    CAVE_SPIDER(EntityType.CAVE_SPIDER, "\u041f\u0435\u0449\u0435\u0440\u043d\u044b\u0439 \u043f\u0430\u0443\u043a"), 
    SILVERFISH(EntityType.SILVERFISH, "\u0427\u0435\u0448\u0443\u0439\u043d\u0438\u0446\u0430"), 
    BLAZE(EntityType.BLAZE, "\u0412\u0441\u043f\u043e\u043b\u043e\u0445"), 
    MAGMA_CUBE(EntityType.MAGMA_CUBE, "\u041c\u0430\u0433\u043c\u043e\u0432\u044b\u0439 \u043a\u0443\u0431"), 
    ENDER_DRAGON(EntityType.ENDER_DRAGON, "\u042d\u043d\u0434\u0435\u0440-\u0434\u0440\u0430\u043a\u043e\u043d"), 
    WITHER(EntityType.WITHER, "\u0412\u0438\u0437\u0435\u0440"), 
    BAT(EntityType.BAT, "\u041b\u0435\u0442\u0443\u0447\u0430\u044f \u043c\u044b\u0448\u044c"), 
    WITCH(EntityType.WITCH, "\u0412\u0435\u0434\u044c\u043c\u0430"), 
    ENDERMITE(EntityType.ENDERMITE, "\u042d\u043d\u0434\u0435\u0440\u043c\u0438\u0442"), 
    GUARDIAN(EntityType.GUARDIAN, "\u0421\u0442\u0440\u0430\u0436"), 
    SHULKER(EntityType.SHULKER, "\u0428\u0430\u043b\u043a\u0435\u0440"), 
    PIG(EntityType.PIG, "\u0421\u0432\u0438\u043d\u044c\u044f"), 
    SHEEP(EntityType.SHEEP, "\u041e\u0432\u0446\u0430"), 
    COW(EntityType.COW, "\u041a\u043e\u0440\u043e\u0432\u0430"), 
    CHICKEN(EntityType.CHICKEN, "\u041a\u0443\u0440\u0438\u0446\u0430"), 
    SQUID(EntityType.SQUID, "\u0421\u043f\u0440\u0443\u0442"), 
    WOLF(EntityType.WOLF, "\u0412\u043e\u043b\u043a"), 
    MUSHROOM_COW(EntityType.MUSHROOM_COW, "\u0413\u0440\u0438\u0431\u043d\u0430\u044f-\u043a\u043e\u0440\u043e\u0432\u0430"), 
    SNOWMAN(EntityType.SNOWMAN, "\u0421\u043d\u0435\u0433\u043e\u0432\u0438\u043a"), 
    OCELOT(EntityType.OCELOT, "\u041e\u0446\u0435\u043b\u043e\u0442"), 
    IRON_GOLEM(EntityType.IRON_GOLEM, "\u0416\u0435\u043b\u0435\u0437\u043d\u044b\u0439 \u0433\u043e\u043b\u0435\u043c"), 
    HORSE(EntityType.HORSE, "\u041b\u043e\u0448\u0430\u0434\u044c"), 
    RABBIT(EntityType.RABBIT, "\u041a\u0440\u043e\u043b\u0438\u043a"), 
    POLAR_BEAR(EntityType.POLAR_BEAR, "\u0411\u0435\u043b\u044b\u0439 \u043c\u0435\u0434\u0432\u0435\u0434\u044c"), 
    LLAMA(EntityType.LLAMA, "\u041b\u0430\u043c\u0430"), 
    LLAMA_SPIT(EntityType.LLAMA_SPIT, "\u041f\u043b\u0435\u0432\u043e\u043a \u043b\u0430\u043c\u044b"), 
    PARROT(EntityType.PARROT, "\u041f\u043e\u043f\u0443\u0433\u0430\u0439"), 
    VILLAGER(EntityType.VILLAGER, "\u041a\u0440\u0435\u0441\u044c\u044f\u043d\u0438\u043d"), 
    ENDER_CRYSTAL(EntityType.ENDER_CRYSTAL, "\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u042d\u043d\u0434\u0430"), 
    TURTLE(EntityType.TURTLE, "\u0427\u0435\u0440\u0435\u043f\u0430\u0445\u0430"), 
    PHANTOM(EntityType.PHANTOM, "\u0424\u0430\u043d\u0442\u043e\u043c"), 
    TRIDENT(EntityType.TRIDENT, "\u0422\u0440\u0435\u0437\u0443\u0431\u0435\u0446"), 
    COD(EntityType.COD, "\u0422\u0440\u0435\u0441\u043a\u0430"), 
    SALMON(EntityType.SALMON, "\u041b\u043e\u0441\u043e\u0441\u044c"), 
    PUFFERFISH(EntityType.PUFFERFISH, "\u0418\u0433\u043b\u043e\u0431\u0440\u044e\u0445"), 
    TROPICAL_FISH(EntityType.TROPICAL_FISH, "\u0422\u0440\u043e\u043f\u0438\u0447\u0435\u0441\u043a\u0430\u044f \u0440\u044b\u0431\u0430"), 
    DROWNED(EntityType.DROWNED, "\u0423\u0442\u043e\u043f\u043b\u0435\u043d\u043d\u0438\u043a"), 
    DOLPHIN(EntityType.DOLPHIN, "\u0414\u0435\u043b\u044c\u0444\u0438\u043d"), 
    CAT(EntityType.CAT, "\u041a\u043e\u0448\u043a\u0430"), 
    PANDA(EntityType.PANDA, "\u041f\u0430\u043d\u0434\u0430"), 
    PILLAGER(EntityType.PILLAGER, "\u0420\u0430\u0437\u0431\u043e\u0439\u043d\u0438\u043a"), 
    RAVAGER(EntityType.RAVAGER, "\u0420\u0430\u0437\u043e\u0440\u0438\u0442\u0435\u043b\u044c"), 
    TRADER_LLAMA(EntityType.TRADER_LLAMA, "\u041b\u0430\u043c\u0430 \u0442\u043e\u0440\u0433\u043e\u0432\u0446\u0430"), 
    WANDERING_TRADER(EntityType.WANDERING_TRADER, "\u0421\u0442\u0440\u0430\u043d\u0441\u0442\u0432\u0443\u044e\u0449\u0438\u0439 \u0442\u043e\u0440\u0433\u043e\u0432\u0435\u0446"), 
    FOX(EntityType.FOX, "\u041b\u0438\u0441\u0438\u0446\u0430"), 
    BEE(EntityType.BEE, "\u041f\u0447\u0435\u043b\u0430"), 
    HOGLIN(EntityType.HOGLIN, "\u0425\u043e\u0433\u043b\u0438\u043d"), 
    PIGLIN(EntityType.PIGLIN, "\u041f\u0438\u0433\u043b\u0438\u043d"), 
    STRIDER(EntityType.SPIDER, "\u041f\u0430\u0443\u043a"), 
    ZOGLIN(EntityType.ZOGLIN, "\u0417\u043e\u0433\u043b\u0438\u043d"), 
    PIGLIN_BRUTE(EntityType.PIGLIN_BRUTE, "\u0411\u0440\u0443\u0442\u0430\u043b\u044c\u043d\u044b\u0439 \u043f\u0438\u0433\u043b\u0438\u043d"), 
    FISHING_HOOK(EntityType.FISHING_HOOK, "\u041f\u043e\u043f\u043b\u0430\u0432\u043e\u043a"), 
    LIGHTNING(EntityType.LIGHTNING, "\u041c\u043e\u043b\u043d\u0438\u044f"), 
    PLAYER(EntityType.PLAYER, "\u0418\u0433\u0440\u043e\u043a"), 
    UNKNOWN(EntityType.UNKNOWN, "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u0442\u0438\u043f");
    
    private final EntityType entityType;
    private final String russianName;
    
    private EntityTypeRussianName(final EntityType entityType, final String russianName) {
        this.entityType = entityType;
        this.russianName = russianName;
    }
    
    @NonNull
    public static EntityTypeRussianName mostSimilar(final String similar) {
        final char[] charsToCheck = similar.toCharArray();
        double similarPercent = 0.0;
        EntityTypeRussianName target = EntityTypeRussianName.UNKNOWN;
        for (final EntityTypeRussianName value : values()) {
            final double percent = StringsSimilarity.calculate(charsToCheck, value.russianName.toCharArray());
            if (percent > similarPercent) {
                target = value;
                similarPercent = percent;
            }
        }
        return target;
    }
    
    @NonNull
    public static String getByEntityType(@NonNull final EntityType type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        for (final EntityTypeRussianName value : values()) {
            if (value.getEntityType().equals((Object)type)) {
                return value.getRussianName();
            }
        }
        return "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u0430\u044f \u0441\u0443\u0449\u043d\u043e\u0441\u0442\u044c";
    }
    
    @Generated
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    @Generated
    public String getRussianName() {
        return this.russianName;
    }
}
