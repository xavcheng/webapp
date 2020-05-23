/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany;

import com.github.sarxos.webcam.Webcam;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeoutException;
import javax.imageio.ImageIO;
import kong.unirest.Unirest;
import kong.unirest.HttpResponse;
/**
 *
 * @author
 */
public class Recognizer {
    public String recognizer(long uid) throws TimeoutException, IOException {
        
                Webcam webcam = Webcam.getDefault(1000);
                String token = "58fef076cacb0fce0af01e924cc90b0541d1172d";
                String plate = uid +".png";
                
        		if (webcam != null) {
//			System.out.println("Webcam: " + webcam.getName());

                    webcam.open();
                    ImageIO.write(webcam.getImage(), "PNG", new File(plate));
                    webcam.close();
		} 
                        else {
			System.out.println("No webcam detected");
		}

        // Get api key from https://app.platerecognizer.com/start/ and replace MY_API_KEY

        try{
            HttpResponse<String> response = Unirest.post("https://api.platerecognizer.com/v1/plate-reader/")
            .header("Authorization", "Token "+token)
            .field("upload", new File(plate))
            .asString();
            System.out.println("Recognize:");
            System.out.println(response.getBody().toString());
            return response.getBody().toString();
            
        }
        catch(Exception e){
//            System.out.println(e);
            return ("*" + uid);
//            return "error";
            //////need to rint specific code for identification////
        }
    }
}