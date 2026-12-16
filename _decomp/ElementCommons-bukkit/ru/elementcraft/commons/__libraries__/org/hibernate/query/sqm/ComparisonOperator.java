// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public enum ComparisonOperator
{
    EQUAL {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$1.NOT_EQUAL;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$1.EQUAL;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$1.EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$1.EQUAL;
        }
        
        @Override
        public String sqlText() {
            return "=";
        }
    }, 
    NOT_EQUAL {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$2.EQUAL;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$2.NOT_EQUAL;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$2.NOT_EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$2.NOT_EQUAL;
        }
        
        @Override
        public String sqlText() {
            return "<>";
        }
    }, 
    NOT_DISTINCT_FROM {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$3.DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$3.NOT_DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$3.NOT_DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$3.NOT_DISTINCT_FROM;
        }
        
        @Override
        public String sqlText() {
            return " is not distinct from ";
        }
    }, 
    DISTINCT_FROM {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$4.NOT_DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$4.DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$4.DISTINCT_FROM;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$4.DISTINCT_FROM;
        }
        
        @Override
        public String sqlText() {
            return " is distinct from ";
        }
    }, 
    LESS_THAN {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$5.GREATER_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$5.GREATER_THAN;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$5.LESS_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$5.LESS_THAN;
        }
        
        @Override
        public String sqlText() {
            return "<";
        }
    }, 
    LESS_THAN_OR_EQUAL {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$6.GREATER_THAN;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$6.GREATER_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$6.LESS_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$6.LESS_THAN;
        }
        
        @Override
        public String sqlText() {
            return "<=";
        }
    }, 
    GREATER_THAN {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$7.LESS_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$7.LESS_THAN;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$7.GREATER_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$7.GREATER_THAN;
        }
        
        @Override
        public String sqlText() {
            return ">";
        }
    }, 
    GREATER_THAN_OR_EQUAL {
        @Override
        public ComparisonOperator negated() {
            return ComparisonOperator$8.LESS_THAN;
        }
        
        @Override
        public ComparisonOperator invert() {
            return ComparisonOperator$8.LESS_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator broader() {
            return ComparisonOperator$8.GREATER_THAN_OR_EQUAL;
        }
        
        @Override
        public ComparisonOperator sharper() {
            return ComparisonOperator$8.GREATER_THAN;
        }
        
        @Override
        public String sqlText() {
            return ">=";
        }
    };
    
    public abstract ComparisonOperator negated();
    
    public abstract ComparisonOperator invert();
    
    public abstract ComparisonOperator broader();
    
    public abstract ComparisonOperator sharper();
    
    public abstract String sqlText();
}
