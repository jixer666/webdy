package com.example.web.constant;

public class Constants {
    public static String PROJECT_NAME = "webdy";
    public static String PROJECT_ROOT_DIRECTORY = "D:\\project\\oss\\"+PROJECT_NAME+"\\";
    static {
        if (System.getProperty("os.name").toUpperCase().contains("WINDOWS")) {
            PROJECT_ROOT_DIRECTORY = "D:\\project\\oss\\"+PROJECT_NAME+"\\";
        } else {
            PROJECT_ROOT_DIRECTORY = "/data/"+PROJECT_NAME+"/";
        }
    }


}
