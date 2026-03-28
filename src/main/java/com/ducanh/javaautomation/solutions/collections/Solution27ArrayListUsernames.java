package com.ducanh.javaautomation.solutions.collections;

import java.util.ArrayList;

/**
 * Solution 27: Dùng ArrayList lưu danh sách username.
 */
public class Solution27ArrayListUsernames {
    public static void main(String[] args) {
        ArrayList<String> usernames = new ArrayList<>();
        usernames.add("admin");
        usernames.add("tester");
        usernames.add("guest");

        System.out.println("Danh sach: " + usernames);
        System.out.println("Phan tu dau tien: " + usernames.get(0));

        usernames.remove("guest");
        System.out.println("Sau khi xoa guest: " + usernames);
    }
}
