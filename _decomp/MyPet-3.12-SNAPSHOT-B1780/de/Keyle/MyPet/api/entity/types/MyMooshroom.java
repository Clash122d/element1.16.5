// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.types;

import de.Keyle.MyPet.api.entity.DefaultInfo;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import de.Keyle.MyPet.api.entity.MyPet;

@DefaultInfo(food = { "wheat" })
public interface MyMooshroom extends MyPet, MyPetBaby
{
    Type getType();
    
    void setType(final Type p0);
    
    public enum Type
    {
        Red("red"), 
        Brown("brown");
        
        private String type;
        
        private Type(final String type) {
            this.type = type;
        }
        
        public String getType() {
            return this.type;
        }
    }
}
