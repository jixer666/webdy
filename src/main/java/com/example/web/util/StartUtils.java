package com.example.web.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class StartUtils {


    public static void startFront(String frontUrl) throws IOException, InterruptedException {
        String destFolder = System.getProperty("user.dir") + "\\front\\project-ui";
        File jsFile = new File(destFolder);
        List<String> updateCommand = new ArrayList<String>();
        updateCommand.add("cmd");
        updateCommand.add("/c");
        updateCommand.add("start");
        updateCommand.add("start-front.bat");
        ProcessBuilder executeProcess = new ProcessBuilder(updateCommand);
        executeProcess.directory(jsFile);
        Process resultExecution = executeProcess.start();
        Thread.sleep(2000);
        Runtime.getRuntime().exec("cmd /c start " + frontUrl);
        BufferedReader br = new BufferedReader(new InputStreamReader(resultExecution.getInputStream()));
        StringBuffer sb = new StringBuffer();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line + System.getProperty("line.separator"));
        }
        br.close();
    }

    public static void startMysql() throws IOException, InterruptedException {
        String destFolder = System.getProperty("user.dir") + "\\data";
        File jsFile = new File(destFolder);
        List<String> updateCommand = new ArrayList<String>();
        updateCommand.add("cmd");
        updateCommand.add("/c");
        updateCommand.add("start");
        updateCommand.add("start-mysql.bat");
        ProcessBuilder executeProcess = new ProcessBuilder(updateCommand);
        executeProcess.directory(jsFile);
        Process resultExecution = executeProcess.start();
        BufferedReader br = new BufferedReader(new InputStreamReader(resultExecution.getInputStream()));
        StringBuffer sb = new StringBuffer();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line + System.getProperty("line.separator"));
        }
        br.close();
    }

    public static void startNginx(String frontUrl) throws IOException, InterruptedException {
        String destFolder = System.getProperty("user.dir") + "\\data\\nginx";
        File jsFile = new File(destFolder);
        List<String> updateCommand = new ArrayList<String>();
        updateCommand.add("cmd");
        updateCommand.add("/c");
        updateCommand.add("start");
        updateCommand.add("start-nginx.bat");
        ProcessBuilder executeProcess = new ProcessBuilder(updateCommand);
        executeProcess.directory(jsFile);
        Process resultExecution = executeProcess.start();
        Thread.sleep(2000);
        Runtime.getRuntime().exec("cmd /c start " + frontUrl);
        BufferedReader br = new BufferedReader(new InputStreamReader(resultExecution.getInputStream()));
        StringBuffer sb = new StringBuffer();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line + System.getProperty("line.separator"));
        }
        br.close();
    }


}
