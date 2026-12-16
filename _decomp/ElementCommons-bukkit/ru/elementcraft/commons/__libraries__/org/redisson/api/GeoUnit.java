// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public enum GeoUnit
{
    METERS {
        @Override
        public String toString() {
            return "m";
        }
    }, 
    KILOMETERS {
        @Override
        public String toString() {
            return "km";
        }
    }, 
    MILES {
        @Override
        public String toString() {
            return "mi";
        }
    }, 
    FEET {
        @Override
        public String toString() {
            return "ft";
        }
    };
}
