// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.entity;

import java.util.HashMap;
import net.minecraft.world.entity.monster.EntityPigZombie;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import net.minecraft.world.entity.animal.horse.EntityHorseZombie;
import net.minecraft.world.entity.monster.EntityZombie;
import net.minecraft.world.entity.monster.EntityZoglin;
import net.minecraft.world.entity.animal.EntityWolf;
import net.minecraft.world.entity.monster.EntitySkeletonWither;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.monster.EntityWitch;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.monster.EntityStrider;
import net.minecraft.world.entity.monster.EntitySkeletonStray;
import net.minecraft.world.entity.animal.EntitySquid;
import net.minecraft.world.entity.monster.EntitySpider;
import net.minecraft.world.entity.animal.EntitySnowman;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.animal.horse.EntityHorseSkeleton;
import net.minecraft.world.entity.monster.EntitySkeleton;
import net.minecraft.world.entity.monster.EntitySilverfish;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntitySheep;
import net.minecraft.world.entity.animal.EntitySalmon;
import net.minecraft.world.entity.monster.EntityRavager;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.monster.EntityPillager;
import net.minecraft.world.entity.monster.piglin.EntityPiglinBrute;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.animal.EntityPig;
import net.minecraft.world.entity.monster.EntityPhantom;
import net.minecraft.world.entity.animal.EntityParrot;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.animal.EntityOcelot;
import net.minecraft.world.entity.animal.horse.EntityHorseMule;
import net.minecraft.world.entity.animal.EntityMushroomCow;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import net.minecraft.world.entity.animal.horse.EntityLlama;
import net.minecraft.world.entity.animal.EntityIronGolem;
import net.minecraft.world.entity.monster.EntityIllagerIllusioner;
import net.minecraft.world.entity.monster.EntityZombieHusk;
import net.minecraft.world.entity.animal.horse.EntityHorse;
import net.minecraft.world.entity.monster.hoglin.EntityHoglin;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.monster.EntityGuardian;
import net.minecraft.world.entity.monster.EntityGiantZombie;
import net.minecraft.world.entity.monster.EntityGhast;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.EntityFox;
import net.minecraft.world.entity.monster.EntityEvoker;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.monster.EntityEndermite;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.monster.EntityGuardianElder;
import net.minecraft.world.entity.monster.EntityDrowned;
import net.minecraft.world.entity.animal.horse.EntityHorseDonkey;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.monster.EntityCreeper;
import net.minecraft.world.entity.animal.EntityCow;
import net.minecraft.world.entity.animal.EntityCod;
import net.minecraft.world.entity.animal.EntityChicken;
import net.minecraft.world.entity.monster.EntityCaveSpider;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;

public class MyAttributeDefaults
{
    private static final FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider> defaultAttribute;
    
    public static AttributeProvider getAttribute(final EntityTypes<?> types) {
        return MyAttributeDefaults.defaultAttribute.get(types);
    }
    
    public static void registerCustomEntityType(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        MyAttributeDefaults.defaultAttribute.put(customType, getAttribute(rootType));
    }
    
    static {
        defaultAttribute = new FastMap<EntityTypes<? extends EntityLiving>, AttributeProvider>();
        MyAttributeDefaults.defaultAttribute.putFast((EntityTypes<? extends EntityLiving>)EntityTypes.d, EntityArmorStand.dF().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.b, Allay.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.f, Axolotl.fU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.g, EntityBat.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.h, EntityBee.fZ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.i, EntityBlaze.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.l, EntityCat.ga().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.n, EntityCaveSpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.o, EntityChicken.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.p, EntityCod.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.q, EntityCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.r, EntityCreeper.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.s, EntityDolphin.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.t, EntityHorseDonkey.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.v, EntityDrowned.fS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.w, EntityGuardianElder.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.z, EntityEnderman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.A, EntityEndermite.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.y, EntityEnderDragon.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.B, EntityEvoker.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.H, EntityFox.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.I, Frog.fN().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.J, EntityGhast.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.K, EntityGiantZombie.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.O, EntityGuardian.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.N, Goat.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.M, GlowSquid.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.P, EntityHoglin.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Q, EntityHorse.go().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.R, EntityZombieHusk.fS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.S, EntityIllagerIllusioner.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.T, EntityIronGolem.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.Z, EntityLlama.fZ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ab, EntityMagmaCube.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.al, EntityMushroomCow.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ak, EntityHorseMule.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.am, EntityOcelot.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ao, EntityPanda.fY().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ap, EntityParrot.fU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aq, EntityPhantom.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ar, EntityPig.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.as, EntityPiglin.fT().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.at, EntityPiglinBrute.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.au, EntityPillager.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bo, EntityHuman.ft().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.av, EntityPolarBear.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ax, EntityPufferFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ay, EntityRabbit.t().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.az, EntityRavager.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aA, EntitySalmon.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aB, EntitySheep.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aC, EntityShulker.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aE, EntitySilverfish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aF, EntitySkeleton.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aG, EntityHorseSkeleton.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aH, EntitySlime.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aJ, EntitySnowman.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aM, EntitySpider.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aN, EntitySquid.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aO, EntitySkeletonStray.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aP, EntityStrider.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aQ, Tadpole.fO().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aW, EntityLlamaTrader.fZ().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aX, EntityTropicalFish.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aY, EntityTurtle.fM().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.aZ, EntityVex.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.ba, EntityVillager.fW().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bb, EntityVindicator.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bc, EntityVillagerTrader.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bd, Warden.x().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.be, EntityWitch.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bf, EntityWither.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bg, EntitySkeletonWither.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bi, EntityWolf.fU().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bj, EntityZoglin.m().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bk, EntityZombie.fS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bl, EntityHorseZombie.p().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bm, EntityZombieVillager.fS().a()).putFast((EntityTypes<? extends EntityLiving>)EntityTypes.bn, EntityPigZombie.fW().a());
    }
    
    static class FastMap<K, V> extends HashMap<K, V>
    {
        public FastMap<K, V> putFast(final K key, final V value) {
            this.put(key, value);
            return this;
        }
    }
}
