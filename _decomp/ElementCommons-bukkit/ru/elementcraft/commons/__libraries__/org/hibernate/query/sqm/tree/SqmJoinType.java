// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;

public enum SqmJoinType
{
    INNER("inner", SqlAstJoinType.INNER, JoinType.INNER), 
    LEFT("left outer", SqlAstJoinType.LEFT, JoinType.LEFT), 
    RIGHT("right outer", SqlAstJoinType.RIGHT, JoinType.RIGHT), 
    CROSS("cross", SqlAstJoinType.CROSS, (JoinType)null), 
    FULL("full", SqlAstJoinType.FULL, (JoinType)null);
    
    private final String text;
    private final SqlAstJoinType correspondingSqlAstJoinType;
    private final JoinType correspondingJpaJoinType;
    
    private SqmJoinType(final String text, final SqlAstJoinType correspondingSqlAstJoinType, final JoinType correspondingJpaJoinType) {
        this.text = text;
        this.correspondingSqlAstJoinType = correspondingSqlAstJoinType;
        this.correspondingJpaJoinType = correspondingJpaJoinType;
    }
    
    @Override
    public String toString() {
        return this.text;
    }
    
    public String getText() {
        return this.text;
    }
    
    public SqlAstJoinType getCorrespondingSqlJoinType() {
        return this.correspondingSqlAstJoinType;
    }
    
    public JoinType getCorrespondingJpaJoinType() {
        return this.correspondingJpaJoinType;
    }
    
    public static SqmJoinType from(final JoinType jpaJoinType) {
        switch (jpaJoinType) {
            case INNER: {
                return SqmJoinType.INNER;
            }
            case LEFT: {
                return SqmJoinType.LEFT;
            }
            case RIGHT: {
                return SqmJoinType.RIGHT;
            }
            default: {
                return SqmJoinType.INNER;
            }
        }
    }
}
