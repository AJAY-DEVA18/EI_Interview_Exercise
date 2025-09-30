package Structural.Adapter;

import Shared.Logger.Logger;


public class SDCard {
    private static Logger logger = Logger.getInstance();
    
    public void readSDCard() throws Exception {
        logger.info("SD Card: Reading data...");
        System.out.println("Reading data from SD Card");
    }
}