
package Structural.Adapter;

import Shared.Logger.Logger;


// Implements the Target interface (USB) and holds the Adaptee (SDCard)
public class CardReaderAdapter implements USB {
    private SDCard sdCard;
    private static Logger logger = Logger.getInstance();

    // Defensive Programming: Ensures SDCard is not null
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
        
        // This is the Adapter's core job: translating the USB call to the SDCard call
        sdCard.readSDCard();
        
        logger.info("SD card connected successfully via adapter");
    }
}