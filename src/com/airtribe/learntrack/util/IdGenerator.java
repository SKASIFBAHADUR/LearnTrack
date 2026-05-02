package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int COURSE_ID=100;
     private static int COUNT=100;
        private static int ENROLLMENT_ID=100;
     public static int idGenerator(){
        return COUNT++;
    }

    public static int courseIdGenerator(){
         return COURSE_ID++;
    }

    public static int enrollmentIdGenerator(){
        return ENROLLMENT_ID++;
    }
}
