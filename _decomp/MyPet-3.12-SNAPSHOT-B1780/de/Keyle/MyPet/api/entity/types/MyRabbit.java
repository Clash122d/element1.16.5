// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import org.bukkit.entity.Rabbit;
import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "carrot" })
public interface MyRabbit extends MyPet, MyPetBaby
{
    RabbitType getVariant();
    
    void setVariant(final RabbitType p0);
    
    public enum RabbitType
    {
        BROWN(Rabbit.Type.BROWN, (byte)0), 
        WHITE(Rabbit.Type.WHITE, (byte)1), 
        BLACK(Rabbit.Type.BLACK, (byte)2), 
        BLACK_AND_WHITE(Rabbit.Type.BLACK_AND_WHITE, (byte)3), 
        GOLD(Rabbit.Type.GOLD, (byte)4), 
        SALT_AND_PEPPER(Rabbit.Type.SALT_AND_PEPPER, (byte)5), 
        THE_KILLER_BUNNY(Rabbit.Type.THE_KILLER_BUNNY, (byte)99);
        
        Rabbit.Type type;
        byte id;
        
        private RabbitType(final Rabbit.Type type, final byte id) {
            this.type = type;
            this.id = id;
        }
        
        public static RabbitType getTypeByID(final byte id) {
            for (final RabbitType type : values()) {
                if (type.id == id) {
                    return type;
                }
            }
            return RabbitType.BROWN;
        }
        
        public static RabbitType getTypeByBukkitEnum(final Rabbit.Type bukkitType) {
            for (final RabbitType type : values()) {
                if (type.type == bukkitType) {
                    return type;
                }
            }
            return RabbitType.BROWN;
        }
        
        public Rabbit.Type getBukkitType() {
            return this.type;
        }
        
        public byte getId() {
            return this.id;
        }
    }
}
