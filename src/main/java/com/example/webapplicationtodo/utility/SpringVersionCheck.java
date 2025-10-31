package com.example.webapplicationtodo.utility;

import org.springframework.boot.SpringBootVersion;
import org.springframework.core.SpringVersion;
import org.springframework.security.core.SpringSecurityCoreVersion;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class SpringVersionCheck {
    public static void main(String[] args){
//        Spring Frameworkのバージョン
        String springVersion = SpringVersion.getVersion();
        System.setOut(
                new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));

        System.out.println("Spring Frameworkのバージョン:" + springVersion);
//        Spring Bootのバージョン
        String bootVersion = SpringBootVersion.getVersion();
        System.out.println("Spring bootのバージョン:" + bootVersion);
//        spring securityのバージョン
        String securityVersion = SpringSecurityCoreVersion.getVersion();
        System.out.println("Spring Securityのバージョン:" + securityVersion);
    }

}
