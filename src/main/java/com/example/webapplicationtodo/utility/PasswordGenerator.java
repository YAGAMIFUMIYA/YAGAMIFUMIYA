package com.example.webapplicationtodo.utility;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.io.FileDescriptor;
//ハッシュ化した文字列を返すクラス
public class PasswordGenerator {
    public static void main(String [] args){
//        [BCrypt]のインスタンス化
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//        入力値
        String rawPassword = "userpass";
//        ハッシュ化
        String encodedPassword = encoder.encode(rawPassword);
//        表示
        System.setOut(
                new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.out.println("ハッシュ化されたパスワード:" + encodedPassword);
    }
}
