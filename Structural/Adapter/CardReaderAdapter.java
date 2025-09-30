
package Structural.Adapter;

import Shared.Logger.Logger;



public class CardReaderAdapter implements USB {
    private SDCard sdCard;
    private static Logger logger = Logger.getInstance();

    
    public CardReaderAdapter(SDCard sdCard) throws Exception {
        if (sdCard == null) {
            logger.error("SD Card cannot be null!");
            throw new Exception("SD Card cannot be null!");
        }
        this.sdCard = sdCard;
        logger.info("CardReaderAdapter created successfully");
    }

    @Override
    public void connectWithLaptop() throws Exception {
        if (sdCard == null) {
            logger.error("No SD Card found to connect!");
            throw new Exception("No SD Card found to connect!");
        }
        logger.info("Adapter: Connecting SD card to laptop...");
        
        
        sdCard.readSDCard();
        
        logger.info("SD card connected successfully via adapter");
    }
}