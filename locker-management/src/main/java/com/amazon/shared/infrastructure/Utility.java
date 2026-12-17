package com.amazon.shared.infrastructure;

import java.util.Date;
import java.util.UUID;

public final  class Utility {

    private Utility(){}
    
    public static UUID generateUuid(){
        return UUID.randomUUID();
    }

    public static Date getCurrentTimestamp() {
        return new Date();
    }

    public static String generateRandomPasscode() {
        // TODO Auto-generated method stub
        return String.valueOf((int)(Math.random() * 9000) + 1000);
    }
}
