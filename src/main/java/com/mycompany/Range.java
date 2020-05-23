/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany;

import java.util.ArrayList;

/**
 *
 * @author xavier
 */
public class Range {
    
    //String str = " 11-20 ,25, 30- 40,50";

    int[] Range(String str) {
    
        String[] str2 = str.split(",");
        
        //System.out.println(Arrays.toString(str2));
        
        ArrayList<Integer> arr = new ArrayList<>();
        
        //int[] arr = new int[100];
        //int counter = 0;
        for (String str1 : str2) {
            String[] str3 = str1.split("-");
            //System.out.println((str3[0]));
            if (str3.length == 1) {
                arr.add(Integer.parseInt(str3[0].trim()));  
            }
            else {
                int strInit = Integer.parseInt(str3[0].trim());
                int strEnd = Integer.parseInt(str3[1].trim());
                for (int j = strInit; j <= strEnd ; j++) {
                    arr.add(j);  
                }
            }
        }
        int[] array = new int[arr.size()];

        for(int i = 0; i < arr.size(); i++) {
            if (arr.get(i) != null) {
                array[i] = arr.get(i);
            }
        }
        //System.out.println(Arrays.toString(array));
        return array;

    }
    
}
