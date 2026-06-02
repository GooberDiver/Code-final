/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codefinal;

/**
 *
 * @author 343084331
 */

// Importing
import processing.core.PApplet;
import processing.core.PImage;

public class Turtle extends Character {
    //Attribute
    private boolean flying; // Determines if turtle is in flying state
    
    // Constructor
    public Turtle(PApplet p, int x, int y, int speed, String name, String imagePath) {
        super(p, x, y, speed, name, imagePath); // Calls superclass
        flying = false;
    }
}
