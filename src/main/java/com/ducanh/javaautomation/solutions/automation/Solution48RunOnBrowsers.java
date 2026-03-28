package com.ducanh.javaautomation.solutions.automation;

import java.util.ArrayList;

/**
 * Solution 48: Loop qua danh sách browser.
 */
public class Solution48RunOnBrowsers {
    public static void main(String[] args) {
        ArrayList<String> browsers = new ArrayList<>();
        browsers.add("Chrome");
        browsers.add("Firefox");
        browsers.add("Edge");

        for (String browser : browsers) {
            System.out.println("Run test on " + browser);
        }
    }
}
