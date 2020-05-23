/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
//import java.util.List;

/**
 *
 * @author xavier
 */
public class ParkingList {
       
    HashMap<Integer,ArrayList<Object>> parking = new HashMap<>();
    ArrayList<ArrayList<Object>> AL = new ArrayList<>();
    Range range = new Range();
    
    ArrayList<ArrayList<Object>> parkingList(int total,int eachFloor, String carpoolRange, String disabledRange, String evRange, String reservedRange) {              //////// Change this line later
    
        int[] carpool = range.Range(carpoolRange);
        int[] disabled = range.Range(disabledRange);           
        int[] ev = range.Range(evRange);
        int[] reserved = range.Range(reservedRange);
        
        int[][] priority= {carpool,disabled,ev,reserved};
        String[] type = {"C","D","E","P"};
        
//        System.out.println("**************priority.length = "+ priority.length);
//                        System.out.println("**************priority = "+ priority);
//
//                    System.out.println("**************type.length = "+ type.length);
//                    System.out.println("**************type = "+ type);

        for (int i = 0; i < total ; i++) {          
            ArrayList<Object> subAL = new ArrayList<>();
            //for (int j = 0; j<3; j++) {
            //}
            int temp1 = i % eachFloor + 1;
            int temp2 = (i / eachFloor + 1) * 100;
                        
            subAL.add(i+1);             // 0 number
            subAL.add(temp2 + temp1);   // 1 number w/ floor
            subAL.add("N");             // 2 parking type
            AL.add(subAL);         
            
        }
// <editor-fold defaultstate="collapsed">
//        System.out.println(carpool[0]);
//        int a = 0;
//        while (a < carpool.length) {
//            AL.get(carpool[a]-1).set(2,"C");
//            a++;
//        }
////                System.out.println(disabled[0]);
//        a = 0;
//        while (a < disabled.length) {
//            AL.get(disabled[a]-1).set(2,"D");
//            a++;
//        }        
//        
//        a = 0;
//        while (a < ev.length) {
//            AL.get(ev[a]-1).set(2,"D");
//            a++;
//        }
//        a = 0;
//        while (a < ev.length) {
//        AL.get(ev[a]-1).set(2,"E");
//        a++;
//        }
//        a = 0;
//        while (a < reserved.length) {
//        AL.get(reserved[a]-1).set(2,"R");
//        a++;
//        }
//                System.out.println(ev[0]);
// </editor-fold> 


        for (int i = 0; i < priority.length; i++) {
            for (int j = 0; j < priority[i].length; j++) {
                AL.get(priority[i][j]-1).set(2, type[i]);
            }
        }
        return AL;
        
       
    }
    
}
