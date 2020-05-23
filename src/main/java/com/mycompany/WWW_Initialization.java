/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany;

import java.io.*;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author xavier
 */
//@WebServlet(name = "WWW_Initialization", urlPatterns = {"/testing"})
public class WWW_Initialization extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet NewServlet?????</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet NewServlet atnnnn " + request.getContextPath() + "</h1>");
         
            
            Recognizer rec = new Recognizer();
            
            try {
                rec.recognizer(666);
            } catch (TimeoutException ex) {
                Logger.getLogger(WWW_Initialization.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            
    ParkingList hm = new ParkingList();
    //hm.parkingList(50, 10, "15-20", "25,26", "30-33", "1-2,49-50");

    InsertSQL insert = new InsertSQL();
            try {
               //insert.INITIALIZE(hm.parkingList(20, 10, "15-20", "3-4", "5-8,9", "1,2,12-14"));

//insert.SWAP("abcde", "ghijk");
//insert.ENTER(long n1, String str2, Timestamp time3, String type);
//insert.ENTER(144, "TESTING", Timestamp.valueOf("2029-09-09 00:00:00"), "N");
//insert.EXIT("TESTING", Timestamp.valueOf("2029-09-10 00:00:00"));


            } catch (Exception exception) {
                System.out.println("************************** Initialize Not working @ InsertSQL Initialize");
            }

         out.println("<h1>Hello, world!!!!!???</h1>");  // says Hello
         // Echo client's request information
                  out.println("</body>");  // says Hello
                           out.println("</html>");
        }
    }
/*
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold> 

}
