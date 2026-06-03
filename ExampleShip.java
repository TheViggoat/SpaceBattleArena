import java.awt.Color;

import ihs.apcs.spacebattle.*;
import ihs.apcs.spacebattle.commands.*;

public class ExampleShip extends BasicSpaceship {
    private int worldWidth;
    private int worldHeight;
    private Point midpoint;
    
    public static void main(String[] args)
    {
        TextClient.run("10.56.98.121", new ExampleShip());
    }

    @Override
    public RegistrationData registerShip(int numImages, int worldWidth, int worldHeight)
    {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.midpoint = new Point(this.worldWidth/2, this.worldHeight/2);
        return new RegistrationData("other chud ship", new Color(0, 200, 120), 1);
    }
    public int angleToMidpoint(BasicEnvironment env) {
      ObjectStatus ship = env.getShipStatus();
      return ship.getPosition().getAngleTo(this.midpoint) - ship.getOrientation();
    
    }
    
    @Override
    public ShipCommand getNextCommand(BasicEnvironment env)
    {
        
        
        ObjectStatus shipStatus = env.getShipStatus();
       

        int angle =  angleToMidpoint(env);     
         if(Math.abs(angle) > 10) {
                       System.out.println(angle);
            
            return new RotateCommand(angleToMidpoint(env));
           

         } 
         if (shipStatus.getPosition().getDistanceTo(midpoint)>300) {
            System.out.println("Thrusting");
            return new ThrustCommand('B', 3, .8);
            
         } 
         if ((shipStatus.getPosition().getDistanceTo(midpoint)<300) && shipStatus.getSpeed() > 2) {
                       System.out.println("bRAKING");

            return new BrakeCommand(0.0);
         }
         else if((shipStatus.getSpeed() < 2) && (shipStatus.getPosition().getDistanceTo(midpoint)>200)) {
            System.out.println("shooting");
            return new FireTorpedoCommand('F');
         }
         
         
        
        else if (shipStatus.getPosition().getDistanceTo(midpoint)<100) {
        System.out.println("radar scanning...");
        return new RadarCommand(4);
        }
        else if ((shipStatus.getSpeed() < 2) && (shipStatus.getPosition().getDistanceTo(midpoint)<200)) {
        System.out.println("Results: ");
         System.out.println(env.getRadar());
        }
        return new FireTorpedoCommand('F');
    }
}