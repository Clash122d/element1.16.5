// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

public enum FetchMode
{
    SELECT, 
    JOIN, 
    SUBSELECT;
    
    public ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode getHibernateFetchMode() {
        return (this == FetchMode.JOIN) ? ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.JOIN : ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode.SELECT;
    }
}
